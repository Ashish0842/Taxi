package events;

import com.aventstack.extentreports.ExtentTest;

import io.appium.java_client.AppiumDriver;
import objects.LoginScreenElements;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.ExceptionHandler;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginScreenEvents extends LoginScreenElements {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public LoginScreenEvents(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void screenTest(String email, String password, ExtentTest logger) {
        try {
            logger.info("Entering email: " + email);
            emailField.click();
            emailField.clear();
            emailField.sendKeys(email);

            logger.info("Entering password: ********");
            passwordField.click();
            passwordField.clear();
            passwordField.sendKeys(password);

            logger.info("Clicking Login button");
            loginButton.click();

            // Wait for either error popup or security warning or landing success
            Thread.sleep(2000); // Optional: Replace with smart wait if preferred

            if (isElementVisible(errorPopupContainer)) {
                String errorText = errorMessage.getAttribute("content-desc");
                logger.fail("Login failed with error: " + errorText);
                errorOkButton.click();
                Assert.fail("Login failed with error popup: " + errorText);
            } else if (isElementVisible(warningHeading)) {
                logger.pass("Security warning screen appeared");
                continueButton.click();
            } else {
                logger.pass("Login successful, no error popup or warning screen");
            }

        } catch (Exception e) {
            logger.fail("Exception during login flow: " + e.getMessage());
            ExceptionHandler.handleException("Login flow failed", e);
            Assert.fail("Login test failed due to exception: " + e.getMessage());
        }
    }

    private boolean isElementVisible(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
