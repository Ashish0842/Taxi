import io.appium.java_client.AppiumDriver;
import objects.LoginScreenElements;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.TestDataUtils;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.time.Duration;

public class LoginTestNegative extends BaseTest {

    @DataProvider(name = "invalidLoginData")
    public Object[][] getInvalidLoginData() throws IOException {
        JSONArray testDataArray = TestDataUtils.loadTestDataFromJson("src/test/resources/testdata/loginTestData_negative.json");
        Object[][] data = new Object[testDataArray.length()][3];

        for (int i = 0; i < testDataArray.length(); i++) {
            JSONObject entry = testDataArray.getJSONObject(i);
            data[i][0] = entry.getString("email");
            data[i][1] = entry.getString("password");
            data[i][2] = entry.getString("expectedError");
        }
        return data;
    }

    @Test(dataProvider = "invalidLoginData")
    public void testInvalidLoginShowsError(String email, String password, String expectedError) {
        LoginScreenElements loginPage = new LoginScreenElements((AppiumDriver) driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(loginPage.emailField));

        loginPage.emailField.click();
        loginPage.emailField.clear();
        loginPage.emailField.sendKeys(email);

        loginPage.passwordField.click();
        loginPage.passwordField.clear();
        loginPage.passwordField.sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginPage.loginButton)).click();

        wait.until(ExpectedConditions.visibilityOf(loginPage.errorPopupContainer));
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));

        String actualError = loginPage.errorMessage.getAttribute("content-desc");
        Assert.assertEquals(actualError, expectedError, "Error message text mismatch");

        wait.until(ExpectedConditions.elementToBeClickable(loginPage.errorOkButton)).click();
        wait.until(ExpectedConditions.invisibilityOf(loginPage.errorMessage));
    }
}
