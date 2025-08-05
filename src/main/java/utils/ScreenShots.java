package utils;

import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenShots {

    public static String takeScreenshot(AppiumDriver driver, String testName) {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filename = testName + "_" + timeStamp + ".png";
        String destDir = System.getProperty("user.dir") + "/reports/screenshots"; // <-- updated here
        new File(destDir).mkdirs(); // ensure directory exists
        String fullPath = destDir + "/" + filename;

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(srcFile, new File(fullPath));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return "screenshots/" + filename;  // return relative path for HTML to load
    }

}
