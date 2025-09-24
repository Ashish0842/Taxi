package objects.rider;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class BookRideElements {

    public BookRideElements(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(10)")
    public WebElement WhereTo;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(1)")
    public WebElement PickupLocation;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(2)")
    public WebElement DestinationLocation;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Select Location']//android.view.View[@scrollable='true']/android.view.View[1]")
    public WebElement SelectLocation;

    @AndroidFindBy(accessibility = "Search Ride")
    public WebElement SearchRide;

    @AndroidFindBy(accessibility = "Book Now")
    public WebElement BookNow;

    @AndroidFindBy(accessibility = "Cash")
    public WebElement PaymentMethod;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@content-desc, '******')]")
    public WebElement SelectCard;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Cash']")
    public WebElement SelectCash;

    @AndroidFindBy(accessibility = "Confirm Ride")
    public WebElement ConfirmRide;

    @AndroidFindBy(accessibility = "Cancel Trip")
    public WebElement CancelTrip;

}
