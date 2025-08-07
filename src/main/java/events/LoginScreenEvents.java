package events;

import com.aventstack.extentreports.ExtentTest;
import io.appium.java_client.AppiumDriver;

import objects.LoginScreenElements;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.time.Duration;

public class LoginScreenEvents extends LoginScreenElements {
    public void clickSignInButton() {
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(usernameField)).click();
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    private final WebDriverWait wait;

    public LoginScreenEvents(AppiumDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void performLogin(String username, String pin, ExtentTest logger) {
        try {
            logger.info("Entering username: " + username);
            wait.until(ExpectedConditions.visibilityOf(usernameField)).click();
            usernameField.sendKeys(username);

            logger.info("Clicking Sign In button");
            wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();

            logger.info("Entering PIN");
            wait.until(ExpectedConditions.visibilityOf(pinField)).click();
            pinField.clear();
            pinField.sendKeys(pin);

            logger.info("Clicking Continue button");
            wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();

            logger.pass("Login flow completed successfully.");

        } catch (Exception e) {
            logger.fail("Login flow failed: " + e.getMessage());
            Assert.fail("Login test failed: " + e.getMessage());
        }
    }
}
