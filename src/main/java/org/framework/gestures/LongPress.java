package org.framework.gestures;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class LongPress extends Gesture {

    /**
     * Tempo padrão do Long Press.
     */
    private static final Duration DEFAULT_DURATION =
            Duration.ofSeconds(2);

    public LongPress(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Long press em um elemento utilizando o tempo padrão.
     */
    public void on(WebElement element) {

        longPress(
                element,
                DEFAULT_DURATION);

    }

    /**
     * Long press em um elemento utilizando um tempo informado.
     */
    public void on(
            WebElement element,
            Duration duration) {

        longPress(
                element,
                duration);

    }

    /**
     * Long press utilizando um locator.
     */
    public void on(By locator) {

        on(driver.findElement(locator));

    }

    /**
     * Long press utilizando um locator e duração personalizada.
     */
    public void on(
            By locator,
            Duration duration) {

        on(
                driver.findElement(locator),
                duration);

    }

}