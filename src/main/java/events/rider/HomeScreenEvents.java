package events.rider;

import com.aventstack.extentreports.ExtentTest;
import io.appium.java_client.AppiumDriver;
import objects.rider.HomeScreenElements;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class HomeScreenEvents extends HomeScreenElements {

    public final WebDriverWait wait;

    public HomeScreenEvents(AppiumDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void performHome(ExtentTest logger) {
        try {
            logger.info("Clicking 'Later' button");
            wait.until(ExpectedConditions.elementToBeClickable(LaterButton)).click();
            logger.pass("'Later' button clicked successfully");
        } catch (Exception e) {
            String errorMsg = "Failed to click 'Later' button: " + e.getMessage();
            logger.fail(errorMsg);
            Assert.fail(errorMsg);
        }
    }
}
