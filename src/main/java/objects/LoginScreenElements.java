package objects;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.PageFactory;

public class LoginScreenElements {

    public LoginScreenElements(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
    @CacheLookup
    public WebElement emailField;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    @CacheLookup
    public WebElement passwordField;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.Button\").description(\"Login\")")
    public WebElement loginButton;

    @AndroidFindBy(xpath = "//*[@content-desc='Incorrect password!']/ancestor::android.view.View[1]")
    public WebElement errorPopupContainer;

    @AndroidFindBy(accessibility = "Incorrect password!")
    public WebElement errorMessage;

    @AndroidFindBy(accessibility = "Ok")
    public WebElement errorOkButton;

    @AndroidFindBy(accessibility = "Important Security Warning")
    public WebElement warningHeading;

    @AndroidFindBy(uiAutomator = "new UiSelector().descriptionContains(\"Stepmint/Mrmint will never ask\")")
    public WebElement warningMessage;

    @AndroidFindBy(accessibility = "Continue")
    public WebElement continueButton;


}
