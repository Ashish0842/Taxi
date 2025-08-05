package utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Objects;

public class WaitUtils {

    private static final Duration DEFAULT_POLLING_INTERVAL = Duration.ofMillis(500);

    public static WebElement waitForElementVisible(AppiumDriver driver, By locator, int timeoutInSeconds) {
        validateParameters(driver, locator, timeoutInSeconds);
        
        Wait<AppiumDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                .pollingEvery(DEFAULT_POLLING_INTERVAL)
                .ignoring(NoSuchElementException.class)
                .withMessage("Element not visible within " + timeoutInSeconds + " seconds: " + locator);

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForElementClickable(AppiumDriver driver, By locator, int timeoutInSeconds) {
        validateParameters(driver, locator, timeoutInSeconds);
        
        Wait<AppiumDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                .pollingEvery(DEFAULT_POLLING_INTERVAL)
                .ignoring(NoSuchElementException.class)
                .withMessage("Element not clickable within " + timeoutInSeconds + " seconds: " + locator);

        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    private static void validateParameters(AppiumDriver driver, By locator, int timeoutInSeconds) {
        Objects.requireNonNull(driver, "Driver cannot be null");
        Objects.requireNonNull(locator, "Locator cannot be null");
        if (timeoutInSeconds <= 0) {
            throw new IllegalArgumentException("Timeout must be greater than 0");
        }
    }
}