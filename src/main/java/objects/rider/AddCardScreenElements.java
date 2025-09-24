package objects.rider;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AddCardScreenElements{

    public AddCardScreenElements(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // Click to Menu bar
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(2)")
     public WebElement menuBar;

    // Click on Card Menu
    @AndroidFindBy(accessibility = "Card")
    public WebElement cardMenu;



    // Click on Add to Card Button
    @AndroidFindBy(accessibility = "Add")
    public WebElement addButton;

    // Card Number field
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
    public WebElement CardNumberField;


    // Expiry date field
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    public WebElement expiryDateField;


    // cardholder field
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(2)")
    public WebElement cardHolderField;


    // Cvv field
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(3)")
    public WebElement cvvField;


    // Click on pay now button
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Pay now\")")
    public WebElement paynowButton;

    // Valid toaster to submit
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Submit\")")
    public WebElement submitButton;


    // Valid toaster to submit
    @AndroidFindBy(accessibility = "Back")
    public WebElement backbutton;

}
