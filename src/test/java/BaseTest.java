
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.markuputils.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Protocol;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.*;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import static utils.WaitUtils.waitForElementClickable;

public class BaseTest {

    public static AppiumDriverLocalService service;

    public ExtentSparkReporter sparkReporter;
    public static ExtentReports extent;
    public static ExtentTest logger;
    private static String reportPath;

    // Updated ThreadLocal to AndroidDriver
    private static ThreadLocal<AndroidDriver> threadDriver = new ThreadLocal<>();

    @BeforeTest
    public void beforeTestMethod() {
        String timeStamp = new SimpleDateFormat("dd-M-yyyy_hh-mm-ss").format(new Date());
        reportPath = System.getProperty("user.dir") + File.separator + "reports" + File.separator + "AutomationReport_" + timeStamp + ".html";

        sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setEncoding("utf-8");
        sparkReporter.config().setDocumentTitle("Taxi App Report");
        sparkReporter.config().setTimelineEnabled(true);
        sparkReporter.config().setProtocol(Protocol.HTTPS);
        sparkReporter.config().setReportName("Build 1.0.0");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Host name", "localhost");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", "Gourav Sharma");

        service = new AppiumServiceBuilder()
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        service.start();
    }

    @BeforeMethod
    public void beforeMethodMethod(Method testMethod) throws URISyntaxException, MalformedURLException {
        logger = extent.createTest(testMethod.getName());

        setDriver();
        AndroidDriver driver = getDriver();

        if (driver != null) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }

        try {
            VideoRecorder.startRecording(driver);
        } catch (Exception e) {
            logger.warning("Error starting screen recording for test " + testMethod.getName() + ": " + e.getMessage());
        }

        try {
            if (driver != null) {
                WebElement notification_popup = driver.findElement(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button"));
                notification_popup.click();
                
                WebElement desclamier_button = driver.findElement(AppiumBy.accessibilityId("Continue"));
                desclamier_button.click();

                WebElement location_permission = driver.findElement(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button"));
                location_permission.click();
                // Handle the initial "Continue" button if it exists
                // This is to ensure that the app is ready for interaction
                WebElement continueButton = driver.findElement(By.xpath("//*[@contentDescription='Continue']"));
                continueButton.click();
            } else {
                logger.warning("AndroidDriver is null. Skipping permission dialogs and initial 'Continue' button handling.");
            }
        } catch (Exception e) {
            logger.info("Permission dialog or initial 'Continue' button not found or handled: " + e.getMessage());
        }
    }

    @AfterMethod
    public void afterMethodMethod(ITestResult result) throws IOException, InterruptedException {
        String methodName = result.getMethod().getMethodName();
        AndroidDriver driver = getDriver();

        String screenshotPath = ScreenShots.takeScreenshot(driver, methodName);
        String videoPath = VideoRecorder.stopRecording(driver, methodName);

        switch (result.getStatus()) {
            case ITestResult.SUCCESS:
                logger.pass(MarkupHelper.createLabel("Test Case: " + methodName + " Passed", ExtentColor.GREEN));
                break;
            case ITestResult.FAILURE:
                logger.fail(MarkupHelper.createLabel("Test Case: " + methodName + " Failed", ExtentColor.RED));
                if (result.getThrowable() != null) {
                    logger.fail(result.getThrowable());
                }
                break;
            case ITestResult.SKIP:
                logger.skip(MarkupHelper.createLabel("Test Case: " + methodName + " Skipped", ExtentColor.ORANGE));
                break;
        }

        String sideBySideHtml = "" +
                "<div style='display: flex; gap: 20px;'>" +
                "  <div style='flex: 1;'>" +
                "    <h4>Screenshot</h4>" +
                "    <img src='" + screenshotPath + "' style='max-width: 100%; border: 1px solid #ccc; border-radius: 8px;' />" +
                "  </div>" +
                "  <div style='flex: 1;'>" +
                "    <h4>Video Recording</h4>" +
                "    <video width='100%' height='443' controls>" +
                "      <source src='" + videoPath + "' type='video/mp4'>" +
                "      Your browser does not support the video tag." +
                "    </video>" +
                "  </div>" +
                "</div>";
        logger.info(sideBySideHtml);

        if (driver != null) {
            driver.quit();
            threadDriver.remove();
        }
    }

    @AfterTest
    public void afterTestMethod() {
        if (service != null && service.isRunning()) {
            service.stop();
        }
        extent.flush();
    }

    public void setDriver() throws URISyntaxException, MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigLoader.get("platformName"))
                .setPlatformVersion(ConfigLoader.get("platformVersion"))
                .setDeviceName(ConfigLoader.get("device"))
                .setApp(ConfigLoader.get("appPath"))
                .setAppPackage(ConfigLoader.get("appPackage"))
                .setAppActivity(ConfigLoader.get("appActivity"))
                .setAutomationName("UiAutomator2")
               // .setNoReset(true)   // noReset: true → Don’t reset app state between sessions.
                .setFullReset(true)  //  FullReset: true → Reset full app uninstall reinstall.
                .amend("unicodeKeyboard", true)
                .amend("resetKeyboard", true);

        AndroidDriver driver = new AndroidDriver(service.getUrl(), options);
        threadDriver.set(driver);
    }

    public static AndroidDriver getDriver() {
        return threadDriver.get();
    }
}
