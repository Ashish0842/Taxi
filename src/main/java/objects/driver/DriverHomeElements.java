package objects.driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.PageFactory;

public class DriverHomeElements {

    public DriverHomeElements(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.driver.taxi:id/signin\")")
    @CacheLookup
    public WebElement clickMenu;


    @AndroidFindBy(id = ("com.driver.taxi:id/linearTimer"))
    public WebElement AcceptRide;


    @AndroidFindBy(id = ("com.driver.taxi:id/relativeLayout_swipeBtn_contentContainer"))
    public  WebElement SwipeToConfirm;


    @AndroidFindBy(id = ("com.driver.taxi:id/relativeLayout_swipeBtn_contentContainer"))
    public  WebElement SwipeToStart;

    @AndroidFindBy(id = ("com.driver.taxi:id/relativeLayout_swipeBtn_contentContainer"))
    public  WebElement SwipeToEnd;

}