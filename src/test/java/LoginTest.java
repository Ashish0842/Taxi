import events.LoginScreenEvents;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        try {
            // Create LoginScreenEvents instance using the AndroidDriver from BaseTest
            LoginScreenEvents loginScreen = new LoginScreenEvents(BaseTest.getDriver());

            // Uncomment when ready to run the real test logic
            // loginScreen.screenTest("testuser@example.com", "Test@111", logger);

            // Sample log or debug output
            BaseTest.logger.info("Debug: Starting blank test log statements");
            BaseTest.logger.info("Blank Text");
            BaseTest.logger.info("New Test Test");
            BaseTest.logger.info("New Test Test");

        } catch (Exception e) {
            // Report the failure in ExtentReport
            if (BaseTest.logger != null) {
                BaseTest.logger.fail("❌ Test failed due to unexpected exception: " + e.getMessage());
                BaseTest.logger.fail(e); // Full stack trace
            } else {
                System.err.println("Extent logger not initialized: " + e.getMessage());
                e.printStackTrace();
            }

            // Re-throw as RuntimeException so TestNG marks this test as failed
            throw new RuntimeException("LoginTest failed", e);
        }
    }
}
