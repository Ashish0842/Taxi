package rider;

import events.rider.BookRideEvents;

import org.testng.annotations.Test;


public class BookRideTest extends BaseTest{


    @Test
    public void BookRide() {
        LoginTest loginTest = new LoginTest();
        loginTest.validLogin();


        rider.HomeTest Home = new rider.HomeTest();
        Home.riderHome(logger);



        BookRideEvents bookRideEvents = new BookRideEvents(BaseTest.getDriver());
        bookRideEvents.BookRideFlow(logger,"Card");
    }

}
