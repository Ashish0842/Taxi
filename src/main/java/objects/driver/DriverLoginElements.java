package objects.driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.PageFactory;

public class DriverLoginElements {

    public final AppiumDriver driver;

    public DriverLoginElements(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }


    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.driver.taxi:id/signin\")")
    @CacheLookup
    public WebElement clickSignIn;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.driver.taxi:id/phone\")")
    public WebElement phoneNumber;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.driver.taxi:id/button\"]")
    public WebElement signInButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.driver.taxi:id/password_edit\")")
    public WebElement enterOTP;

    @AndroidFindBy(id = "com.driver.taxi:id/button")
    public WebElement signIn;

    @AndroidFindBy(id = "com.driver.taxi:id/tvAccept")
    public WebElement disclaimerAccept;

    @AndroidFindBy(id = "android:id/button1")
    public WebElement allowRun;

    @AndroidFindBy(id = "com.driver.taxi:id/btnAllowBGLPermission")
    public WebElement locationPermission;

    @AndroidFindBy(id = "com.driver.taxi:id/snackbar_action")
    public WebElement open;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/allow_always_radio_button")
    public WebElement allowAll;

    @AndroidFindBy(accessibility = "Navigate up")
    public WebElement Navigateback;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
    public WebElement popupWindow;

    @AndroidFindBy(id = "com.driver.taxi:id/btnOpenSetting")
    public WebElement OpensSetting;

   @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.Button\").instance(0)")
   public WebElement BackClick;

    @AndroidFindBy(id = "com.driver.taxi:id/btnOpenSetting")
    public WebElement OPenPermissions;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(7)")
    public WebElement otherPermissions;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.LinearLayout\").instance(13)")
   public WebElement camera;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/allow_foreground_only_radio_button")
    public WebElement alwaysAllowCamera;

    @AndroidFindBy(accessibility = "Navigate up")
    public WebElement CameraBack;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.LinearLayout\").instance(15)")
    public WebElement Microphone;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/allow_foreground_only_radio_button")
    public WebElement alwaysAllowMicrophone;

    @AndroidFindBy(id = "Navigate up")
    public WebElement MicrophoneBack;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.LinearLayout\").instance(17)")
    public WebElement Phone;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/allow_radio_button")
    public WebElement alwaysAllowPhone;

    @AndroidFindBy(id = "Navigate up")
    public WebElement PhoneBack;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.LinearLayout\").instance(19)")
    public WebElement Photos;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/allow_radio_button")
    public WebElement alwaysAllowPhotos;

    @AndroidFindBy(id = "Navigate up")
    public WebElement PhotosBack;

    @AndroidFindBy(id = "Navigate up")
    public WebElement AppPermissionBack;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.Button\").instance(3)")
    public WebElement OverBack;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.driver.taxi:id/labledSwitch\")")
    public WebElement onlineSwitch;

    }

