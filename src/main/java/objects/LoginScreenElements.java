// Removed misplaced field declaration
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

    @AndroidFindBy(xpath = "//*[@class='android.widget.EditText']")
    public WebElement usernameField;

    @AndroidFindBy(accessibility = "Sign In")
    public WebElement signInButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    @CacheLookup
    public WebElement pinField;

    @AndroidFindBy(accessibility = "Continue")
    public WebElement continueButton;
}
