package driver;

import events.driver.DriverLoginEvent;
import org.testng.annotations.Test;

public class DriverLoginTest extends DriverBaseTest {

    public DriverLoginEvent loginScreen;

    @Test
    public void setupLoginFlow() {
        // Initialize once per test class
        loginScreen = new DriverLoginEvent(getDriver());

        // Perform login + permissions once
        loginScreen.driverLogin("500000006", logger);
        loginScreen.switchDriverOnline(logger);
    }
}