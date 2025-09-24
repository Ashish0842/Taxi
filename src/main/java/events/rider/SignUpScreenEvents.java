package events.rider;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import objects.rider.SignUpScreenElements;

public class SignUpScreenEvents extends SignUpScreenElements {
    
    private final WebDriverWait wait;
    

    public SignUpScreenEvents(AppiumDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void fillSignUpForm(String firstName, String lastName, String email, String phone, String refCode) {
        try {
            firstname.sendKeys(firstName);
            lastname.sendKeys(lastName);
            mail.sendKeys(email);
            contact.sendKeys(phone);
            RefCode.sendKeys(refCode);
        } catch (Exception e) {
            System.out.println("Error filling sign-up form: " + e.getMessage());
        }
    }

    // Additional methods for handling sign-up events can be added here
    
}
