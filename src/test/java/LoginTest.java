import events.LoginScreenEvents;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        LoginScreenEvents loginScreen = new LoginScreenEvents(BaseTest.getDriver());

        // Provide the Test data to the Event Section


        // Replace 'null' with the appropriate object if needed
        loginScreen.performLogin("500000003", logger);
    }
}
