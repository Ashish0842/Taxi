import events.LoginScreenEvents;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        try {
            LoginScreenEvents loginScreen = new LoginScreenEvents((io.appium.java_client.AppiumDriver) driver);
//            loginScreen.screenTest("testuser@example.com", "Test@111", logger);
            System.out.println("Blanck Text");
            System.out.println("New Test Test");
            System.out.println("New Test Test");
        } catch (Exception e) {
//            logger.fail("Test failed due to unexpected exception: " + e.getMessage());
            throw e;
        }
    }
}
