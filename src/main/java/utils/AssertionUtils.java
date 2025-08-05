// AssertionUtils.java
package utils;

import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;

public class AssertionUtils {
    public static void assertTrueWithLog(boolean condition, String message, ExtentTest logger) {
        if (condition) {
            logger.pass(message);
        } else {
            logger.fail(message);
        }
        Assert.assertTrue(condition, message);
    }
}