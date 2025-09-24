package rider;

import com.aventstack.extentreports.ExtentTest;
import events.rider.HomeScreenEvents;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    @Test
    public void riderHome(ExtentTest logger) {

        HomeScreenEvents Home =new HomeScreenEvents(BaseTest.getDriver());

        Home.performHome(BaseTest.logger);
    }
    }