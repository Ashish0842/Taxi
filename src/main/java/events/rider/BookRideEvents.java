package events.rider;

import com.aventstack.extentreports.ExtentTest;
import io.appium.java_client.AppiumDriver;
import objects.rider.BookRideElements;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class BookRideEvents extends BookRideElements {
    private final WebDriverWait wait;

    public BookRideEvents(AppiumDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void BookRideFlow(ExtentTest logger,String PaymentType){

        try{

            logger.info("Clicked on Where to");
            wait.until(ExpectedConditions.elementToBeClickable(WhereTo)).click();

            Thread.sleep(2000);

            logger.info("Clicked to enter Destination Location");
            wait.until(ExpectedConditions.elementToBeClickable(DestinationLocation)).click();

            logger.info("Entered the Destination Location");
            DestinationLocation.sendKeys("Bangali");

            logger.info("Selected from search dropdown");
            wait.until(ExpectedConditions.elementToBeClickable(SelectLocation)).click();

            Thread.sleep(5000);

//            logger.info("Clicked on Search Ride");
//            wait.until(ExpectedConditions.elementToBeClickable(SearchRide)).click();

            logger.info("Clicked on Book Now button");
            wait.until(ExpectedConditions.elementToBeClickable(BookNow)).click();


            if (PaymentType.equals("card")) {
                logger.info("Selecting Card Payment Method");
                wait.until(ExpectedConditions.elementToBeClickable(SelectCard)).click();
            } else if (PaymentType.equals("cash")) {
                logger.info("Selecting Cash Payment Method");
                wait.until(ExpectedConditions.elementToBeClickable(SelectCash)).click();
            }

            logger.info("Clicked on Confirm Ride");
            wait.until(ExpectedConditions.elementToBeClickable(ConfirmRide)).click();

            logger.info("Book Ride Process Initiated from Rider");

        } catch (Exception e) {
            logger.fail("Login flow failed: " + e.getMessage());
            Assert.fail("Login test failed: " + e.getMessage());
        }
    }
}
