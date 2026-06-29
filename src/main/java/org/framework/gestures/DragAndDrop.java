package org.framework.gestures;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;

public class DragAndDrop extends Gesture {

    public DragAndDrop(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Arrasta um elemento para outro.
     */
    public void from(WebElement source, WebElement target) {

        Point start = centerOf(source);
        Point end = centerOf(target);

        performGesture(
                start.getX(),
                start.getY(),
                end.getX(),
                end.getY()
        );

    }

    /**
     * Arrasta utilizando locators.
     */
    public void from(By sourceLocator, By targetLocator) {

        WebElement source = driver.findElement(sourceLocator);
        WebElement target = driver.findElement(targetLocator);

        from(source, target);

    }

    /**
     * Arrasta utilizando coordenadas.
     */
    public void from(
            int startX,
            int startY,
            int endX,
            int endY) {

        performGesture(
                startX,
                startY,
                endX,
                endY
        );

    }

}