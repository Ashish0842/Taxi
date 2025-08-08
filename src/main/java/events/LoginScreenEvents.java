package events;

import com.aventstack.extentreports.ExtentTest;
import io.appium.java_client.AppiumDriver;

import objects.LoginScreenElements;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.time.Duration;

public class LoginScreenEvents extends LoginScreenElements {
 //   public void clickSignInButton() {
 //       wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
 //   }

//    public void enterUserNumb(String contactNumber) {
//        wait.until(ExpectedConditions.visibilityOf(userNumb)).click();
//        userNumb.clear();
//        userNumb.sendKeys(contactNumber);
//        signInButton.click();
//    }

    private final WebDriverWait wait;

    public LoginScreenEvents(AppiumDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void performLogin(String userNumbValue, ExtentTest logger) {
        try {
            logger.info("Entering contactNumber: " + userNumb);
            wait.until(ExpectedConditions.visibilityOf(userNumb)).click();
            userNumb.sendKeys(userNumbValue);

            logger.info("Clicking Sign In button");
            wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();

            logger.info("Entering PIN for OTP verification on first place");
            wait.until(ExpectedConditions.visibilityOf(otpField1)).click();           
            otpField1.sendKeys("8");

            logger.info("Entering PIN for OTP verification on second place");
            wait.until(ExpectedConditions.visibilityOf(otpField2)).click(); 
            otpField2.sendKeys("8");

            logger.info("Entering PIN for OTP verification on third place");
            wait.until(ExpectedConditions.visibilityOf(otpField3)).click();
            otpField3.sendKeys("9");

            logger.info("Entering PIN for OTP verification on fourth place");
            wait.until(ExpectedConditions.visibilityOf(otpField4)).click();
            otpField4.sendKeys("9");

            Thread.sleep(2000); // Wait for OTP fields to be filled

            logger.info("Clicking Continue button");
            wait.until(ExpectedConditions.elementToBeClickable(VerifyButton)).click();

            Thread.sleep(3000); // Wait for the login process to complete

            logger.pass("Login flow completed successfully.");

        } catch (Exception e) {
            logger.fail("Login flow failed: " + e.getMessage());
            Assert.fail("Login test failed: " + e.getMessage());
        }
    }
}
