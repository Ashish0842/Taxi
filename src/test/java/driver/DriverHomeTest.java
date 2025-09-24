package driver;

import events.driver.DriverHomeEvent;
import events.driver.DriverLoginEvent;
import org.testng.annotations.Test;

public class DriverHomeTest extends DriverBaseTest {

    @Test
    public void DriverHome() {
        DriverLoginTest loginScreen = new DriverLoginTest();

        loginScreen.setupLoginFlow();


        DriverHomeEvent homeScreen = new DriverHomeEvent(DriverBaseTest.getDriver());

        homeScreen.acceptRide();
        homeScreen.swipeToConfirmRide();
        homeScreen.swipeToStartRide();
        homeScreen.swipeToEndRide();

    }}
