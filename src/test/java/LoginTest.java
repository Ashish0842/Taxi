import events.LoginScreenEvents;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        LoginScreenEvents loginScreen = new LoginScreenEvents(BaseTest.getDriver());
        // Example: perform only username entry (customize as needed)
        loginScreen.enterUsername("500000003");
    }
}
