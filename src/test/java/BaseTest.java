import com.aventstack.extentreports.*;
import com.aventstack.extentreports.markuputils.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Protocol;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.By;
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


import static utils.WaitUtils.waitForElementClickable;


public class BaseTest {

    public static AppiumDriver driver;
    public static AppiumDriverLocalService service;

    public ExtentSparkReporter sparkReporter;
    public static ExtentReports extent;
    public static ExtentTest logger;
    private static String reportPath;

    // ThreadLocal driver for parallel execution support
    // private static ThreadLocal<AppiumDriver> threadDriver = new ThreadLocal<>();

    @BeforeTest
    public void beforeTestMethod() {
        // Setup report file with timestamp
        String timeStamp = new SimpleDateFormat("dd-M-yyyy_hh-mm-ss").format(new Date());
        reportPath = System.getProperty("user.dir") + File.separator + "reports" + File.separator + "AutomationReport_" + timeStamp + ".html";

        // Configure ExtentSparkReporter
        sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setEncoding("utf-8");
        sparkReporter.config().setDocumentTitle("Taxi App Report");
        sparkReporter.config().setTimelineEnabled(true);
        sparkReporter.config().setProtocol(Protocol.HTTPS);
        sparkReporter.config().setReportName("Build 1.0.0");
        sparkReporter.config().setTheme(Theme.DARK);

        // Initialize ExtentReports and attach the reporter
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Host name", "localhost");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", "Gourav Sharma");

        // Start local Appium service
        service = new AppiumServiceBuilder()
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        service.start();
    }

    @BeforeMethod
    public void beforeMethodMethod(Method testMethod) throws Exception {
        // Create a test entry in the report
        logger = extent.createTest(testMethod.getName());

        // Launch driver
        setDriver();

        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Start screen recording
        VideoRecorder.startRecording(testMethod.getName());

        // Set thread-local driver (for future parallel support)
        // threadDriver.set(driver);
    }

    @AfterMethod
    public void afterMethodMethod(ITestResult result) throws IOException, InterruptedException {
        String methodName = result.getMethod().getMethodName();

        // Capture screenshot and stop video recording
        String screenshotPath = ScreenShots.takeScreenshot((AppiumDriver) driver, methodName);
        String videoPath = VideoRecorder.stopRecording(methodName);

        // Log test result in report
        switch (result.getStatus()) {
            case ITestResult.SUCCESS:
                logger.pass(MarkupHelper.createLabel("Test Case: " + methodName + " Passed", ExtentColor.GREEN));
                break;
            case ITestResult.FAILURE:
                logger.fail(MarkupHelper.createLabel("Test Case: " + methodName + " Failed", ExtentColor.RED));
                break;
            case ITestResult.SKIP:
                logger.skip(MarkupHelper.createLabel("Test Case: " + methodName + " Skipped", ExtentColor.ORANGE));
                break;
        }

        // Embed screenshot and video side by side in report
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

        // Upload assets to S3
//        try {
//            S3Uploader.uploadToS3(System.getProperty("user.dir") + "/reports/" + screenshotPath, "reports/" + screenshotPath);
//            S3Uploader.uploadToS3(System.getProperty("user.dir") + "/reports/" + videoPath, "reports/" + videoPath);
//
//        } catch (Exception e) {
//            ExceptionHandler.handleException("Error uploading media to S3", e);
//        }

        // Quit driver
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterTest
    public void afterTestMethod() {
        if (service != null && service.isRunning()) {
            service.stop();
        }

        extent.flush();

//        try {
//            // Build the S3 key from local report file
//            String s3Key = "reports/" + new File(reportPath).getName();
//
//            // Upload report to S3
//            S3Uploader.uploadToS3(reportPath, s3Key);
//
//            // Print final report S3 URL for easy access
//            String finalReportUrl = S3Uploader.getS3Url(s3Key);
//            System.out.println("✅ Final Report Uploaded Successfully");
//            System.out.println("📎 URL: " + finalReportUrl);
//
//        } catch (IOException e) {
//            ExceptionHandler.handleException("Error uploading final report", e);
//        }
    }


    public void setDriver() throws URISyntaxException, MalformedURLException {
        // Setup desired capabilities from config
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigLoader.get("platformName"))
                .setPlatformVersion(ConfigLoader.get("platformVersion"))
                .setDeviceName(ConfigLoader.get("deviceName"))
                .setApp(ConfigLoader.get("appPath"))
                .setAppPackage(ConfigLoader.get("appPackage"))
                .setAppActivity(ConfigLoader.get("appActivity"))
                .setAutomationName("UiAutomator2")
                .setNoReset(false)
                .setFullReset(true)
                .amend("unicodeKeyboard", true)
                .amend("resetKeyboard", true);

        // Initialize driver with started Appium service
        driver = new AppiumDriver(service.getUrl(), options);

        // Handle permission dialog if present
        try {
            driver.findElement(By.id("com.android.permissioncontroller:id/permission_allow_button")).click();
            Thread.sleep(5000);
            driver.findElement(By.id("Continue")).click();
            waitForElementClickable((AppiumDriver) driver, By.id("Continue"), 10).click();

        } catch (Exception e) {
            logger.info("Permission dialog not found: " + e.getMessage());
        }

        // threadDriver.set(driver); // For future parallel execution
    }

    // Getter for parallel execution (if needed later)
    // public static AppiumDriver getDriver() {
    //     return threadDriver.get();
    // }
}
