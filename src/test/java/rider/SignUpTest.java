package rider;

import events.rider.LoginScreenEvents;
import events.rider.SignUpScreenEvents;
import org.testng.annotations.Test;


public class SignUpTest extends BaseTest {

    @Test
    public void SignUp() {
        SignUpScreenEvents Sign =new SignUpScreenEvents(BaseTest.getDriver());
        LoginTest loginScreen = new LoginTest();


         // sign process
        Sign.fillSignUpForm("Ashish","Yadav","Ashish@mailinator.com","5000000098"," ");



        // Replace 'null' with the appropriate object if needed
        loginScreen.validLogin();
    }
}

