package utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Arrays;

public class GesturesLibrary {

    private AppiumDriver driver;

    public GesturesLibrary() {
        this.driver = this.driver;
    }

    // 👉 Generic swipe
    public void swipe(int startX, int startY, int endX, int endY) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(swipe));
    }

    // 👉 Swipe left on element
    public void swipeLeftOnElement(WebElement element) {
        int startX = element.getLocation().getX() + element.getSize().getWidth() - 5;
        int endX = element.getLocation().getX() + 5;
        int y = element.getLocation().getY() + (element.getSize().getHeight() / 2);

        swipe(startX, y, endX, y);
    }

    // 👉 Swipe right on element
    public void swipeRightOnElement(WebElement element) {
        int startX = element.getLocation().getX() + 5;
        int endX = element.getLocation().getX() + element.getSize().getWidth() - 5;
        int y = element.getLocation().getY() + (element.getSize().getHeight() / 2);

        swipe(startX, y, endX, y);
    }

    // 👉 Scroll down on screen
    public void scrollDownScreen() {
        int height = driver.manage().window().getSize().getHeight();
        int width = driver.manage().window().getSize().getWidth();

        int startX = width / 2;
        int startY = (int) (height * 0.7);
        int endY = (int) (height * 0.3);

        swipe(startX, startY, startX, endY);
    }

    // 👉 Scroll up on screen
    public void scrollUpScreen() {
        int height = driver.manage().window().getSize().getHeight();
        int width = driver.manage().window().getSize().getWidth();

        int startX = width / 2;
        int startY = (int) (height * 0.3);
        int endY = (int) (height * 0.7);

        swipe(startX, startY, startX, endY);
    }

    // 👉 Tap on element
    public void tapElement(WebElement element) {
        int x = element.getLocation().getX() + (element.getSize().getWidth() / 2);
        int y = element.getLocation().getY() + (element.getSize().getHeight() / 2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(tap));
    }

    // 👉 Long press on element
    public void longPressElement(WebElement element, int holdTimeMs) {
        int x = element.getLocation().getX() + (element.getSize().getWidth() / 2);
        int y = element.getLocation().getY() + (element.getSize().getHeight() / 2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence longPress = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new org.openqa.selenium.interactions.Pause(finger, Duration.ofMillis(holdTimeMs)))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(longPress));
    }
}
