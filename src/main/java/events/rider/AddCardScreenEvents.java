package events.rider;

import com.aventstack.extentreports.ExtentTest;
import io.appium.java_client.AppiumDriver;
import objects.rider.AddCardScreenElements;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class AddCardScreenEvents extends AddCardScreenElements {

    public WebDriverWait wait;

    public AddCardScreenEvents(AppiumDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void addNewCard(String cardNumber, String expiryDate, String cardHolder, String cvv, ExtentTest logger) {
        try {
            logger.info("Starting Add Card process");

            logger.info("Clicking Menu Bar");
            wait.until(ExpectedConditions.visibilityOf(menuBar)).click();

            Thread.sleep(2000);

            logger.info("Clicking Card Menu");
            wait.until(ExpectedConditions.elementToBeClickable(cardMenu)).click();
            Thread.sleep(2000);

            logger.info("Clicking Add Card button");
            wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
            Thread.sleep(5000);

            logger.info("Entering Card Number");
            wait.until(ExpectedConditions.elementToBeClickable(CardNumberField)).click();
            CardNumberField.sendKeys(cardNumber);
            Thread.sleep(2000);

            logger.info("Entering Expiry Date");
            wait.until(ExpectedConditions.elementToBeClickable(expiryDateField)).click();
            expiryDateField.sendKeys(expiryDate);
            Thread.sleep(2000);

            logger.info("Entering Card Holder Name");
            wait.until(ExpectedConditions.elementToBeClickable(cardHolderField)).click();
            cardHolderField.sendKeys(cardHolder);
            Thread.sleep(2000);

            logger.info("Entering CVV");
            wait.until(ExpectedConditions.elementToBeClickable(cvvField)).click();
            cvvField.sendKeys(cvv);
            Thread.sleep(2000);

            logger.info("Clicking Pay Now button");
            wait.until(ExpectedConditions.elementToBeClickable(paynowButton)).click();
            Thread.sleep(6000);

            logger.info("Clicking to submit button");
            wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
            Thread.sleep(8000); // Wait for OTP fields to be filled

            logger.info("Back clicked");
            wait.until(ExpectedConditions.elementToBeClickable(backbutton)).click();

            logger.pass("Card added successfully");

        } catch (Exception e) {
            logger.fail("Add Card process failed: " + e.getMessage());
            Assert.fail("Add Card process failed: " + e.getMessage());
        }
    }
}
