package rider;

import events.rider.LoginScreenEvents;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        LoginScreenEvents loginScreen = new LoginScreenEvents(BaseTest.getDriver());

        loginScreen.performLogin("123456789", logger);
    }
}
