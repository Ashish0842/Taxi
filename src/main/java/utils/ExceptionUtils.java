// ExceptionUtils.java
package utils;

import com.aventstack.extentreports.ExtentTest;

public class ExceptionUtils {
    public static void logException(Exception e, ExtentTest logger, String customMessage) {
        logger.fail(customMessage + ": " + e.getMessage());
        e.printStackTrace();
    }
}