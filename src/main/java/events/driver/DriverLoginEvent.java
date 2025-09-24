package events.driver;

import com.aventstack.extentreports.ExtentTest;
import io.appium.java_client.AppiumDriver;
import objects.driver.DriverLoginElements;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class DriverLoginEvent extends DriverLoginElements {

    public final WebDriverWait wait;
    public final WebDriverWait longWait;

    public DriverLoginEvent(AppiumDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.longWait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void driverLogin(String userNumbValue, ExtentTest logger) {
        try {
            logger.info("Clicking Sign In button");
            wait.until(ExpectedConditions.elementToBeClickable(clickSignIn)).click();

            logger.info("Entering phone number: " + userNumbValue);
            wait.until(ExpectedConditions.visibilityOf(phoneNumber)).sendKeys(userNumbValue);

            logger.info("Clicking Sign In button");
            wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();

            logger.info("Entering OTP");
            wait.until(ExpectedConditions.visibilityOf(enterOTP)).sendKeys("8899");

            logger.info("Clicking Sign In for OTP verification");
            wait.until(ExpectedConditions.elementToBeClickable(signIn)).click();

            // Handle permissions once during login
            handlePermissions(logger);

        } catch (Exception e) {
            logger.fail("Login flow failed: " + e.getMessage());
            Assert.fail("Login test failed: " + e.getMessage());
        }
    }
    public void handlePermissions(ExtentTest logger) {
       try {
           // Disclaimer
            clickIfVisible(disclaimerAccept, "Accepted disclaimer", logger);

           clickIfVisible(allowRun,"Allow app backround",logger);

//           // Location Permission
//          if (clickIfVisible(locationPermission, "Location permission requested", logger)) {
//              clickIfVisible(open,"open diaolog box",logger);
//                clickIfVisible(allowAll, "Allowed location permission", logger);
//              clickIfVisible(Navigateback,"back click",logger);
//           }
//
//           // Popup window
//           if (clickIfVisible(popupWindow, "Popup window displayed", logger)) {
//               clickIfVisible(OpensSetting, "Allowed popup display", logger);
//
//              clickIfVisible(BackClick, "Returned from popup settings", logger);
//                clickIfVisible(OPenPermissions, "Returned from popup settings", logger);
//
//          }
//
//
//            if (clickIfVisible(otherPermissions, "Other permissions requested", logger)) {
//                try {
//                    camera.click();
//                    alwaysAllowCamera.click();
//                    CameraBack.click();
//
//                    Microphone.click();
//                    alwaysAllowMicrophone.click();
//                    MicrophoneBack.click();
//
//                    Phone.click();
//                    alwaysAllowPhone.click();
//                    PhoneBack.click();
//
//                    Photos.click();
//                    alwaysAllowPhotos.click();
//                    PhotosBack.click();
//
//
//                    AppPermissionBack.click();
//                    OverBack.click();


                logger.info("All additional permissions granted");
                } catch (Exception e) {
                    logger.warning("Some additional permissions were not handled: " + e.getMessage());
                }
            }

//     } catch (Exception e) {
//           logger.warning("Error while handling permissions: " + e.getMessage());
//      }
//   }

    /**
     * Reusable helper → clicks element if visible
     */
    public boolean clickIfVisible(Object element, String logMessage, ExtentTest logger) {
        try {
            wait.until(ExpectedConditions.visibilityOf((org.openqa.selenium.WebElement) element)).click();
            logger.info(logMessage);
            return true;
        } catch (Exception ignored) {
            logger.info(logMessage + " not displayed");
            return false;
        }
    }


    public void switchDriverOnline(ExtentTest logger) {
        try {

            logger.info("Switching Driver to Online mode");
            onlineSwitch.click();

        } catch (Exception e) {
            logger.fail("Online switch not found or failed: " + e.getMessage());
            Assert.fail("Could not set driver to Online mode: " + e.getMessage());
        }
    }
}
