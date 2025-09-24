package events.driver;

import io.appium.java_client.AppiumDriver;
import objects.driver.DriverHomeElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.GesturesLibrary;

import java.time.Duration;

public class DriverHomeEvent extends DriverHomeElements {

    private final WebDriverWait wait;
    private final GesturesLibrary gestures;

    public DriverHomeEvent(AppiumDriver driver) {
        super(driver); // call parent POM elements class constructor
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        this.gestures = new GesturesLibrary(); // assume your GesturesLibrary needs driver
    }

    public WebElement waitForElement(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void acceptRide() {
        try {
            WebElement rideBtn = waitForElement(AcceptRide);
            rideBtn.click();
        } catch (Exception e) {
            Assert.fail("Accept Ride failed: " + e.getMessage());
        }
    }

    public void swipeToConfirmRide() {
        try {
            WebElement confirm = waitForElement(SwipeToConfirm);
            gestures.swipeRightOnElement(confirm);
        } catch (Exception e) {
            Assert.fail("Swipe to Confirm failed: " + e.getMessage());
        }
    }

    public void swipeToStartRide() {
        try {
            WebElement start = waitForElement(SwipeToStart);
            gestures.swipeRightOnElement(start);
        } catch (Exception e) {
            Assert.fail("Swipe to Start failed: " + e.getMessage());
        }
    }

    public void swipeToEndRide() {
        try {
            WebElement end = waitForElement(SwipeToEnd);
            gestures.swipeRightOnElement(end);
        } catch (Exception e) {
            Assert.fail("Swipe to End failed: " + e.getMessage());
        }
    }
}
