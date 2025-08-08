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
    @CacheLookup
    protected WebElement userNumb;

    @AndroidFindBy(accessibility = "Sign In")
    public WebElement signInButton;

    // ****//****//******* */ */

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"otpDigit0\")")
    @CacheLookup
    public WebElement otpField1;
   
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"otpDigit1\")")
    @CacheLookup
    public WebElement otpField2;
   
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"otpDigit2\")")
    @CacheLookup
    public WebElement otpField3;
   
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"otpDigit3\")")
    @CacheLookup
    public WebElement otpField4;
   

    @AndroidFindBy(accessibility = "Verify")
    public WebElement VerifyButton;
}
