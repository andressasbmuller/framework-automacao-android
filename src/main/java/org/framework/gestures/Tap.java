package org.framework.gestures;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;

public class Tap extends Gesture {

    public Tap(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Tap em um WebElement.
     */
    public void on(WebElement element) {

        Point point = centerOf(element);

        on(point.getX(), point.getY());

    }

    /**
     * Tap utilizando um locator.
     */
    public void on(By locator) {

        on(driver.findElement(locator));

    }

    /**
     * Tap utilizando coordenadas.
     */
    public void on(int x, int y) {

        PointerInput finger = createFinger();

        Sequence tap = new Sequence(finger, 1);

        tap.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        x,
                        y));

        tap.addAction(
                finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()));

        tap.addAction(
                finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()));

        perform(tap);

    }

}