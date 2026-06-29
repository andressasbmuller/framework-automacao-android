package org.framework.gestures;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public abstract class Gesture {

    protected final AndroidDriver driver;

    protected Gesture(AndroidDriver driver) {
        this.driver = driver;
    }

    /**
     * Executa um gesto utilizando os tempos padrões.
     */
    protected void performGesture(
            int startX,
            int startY,
            int endX,
            int endY) {

        performGesture(
                startX,
                startY,
                endX,
                endY,
                Duration.ZERO,
                Duration.ofMillis(500)
        );
    }

    /**
     * Executa um gesto permitindo configurar o tempo de pressão
     * e o tempo de movimentação.
     */
    protected void performGesture(
            int startX,
            int startY,
            int endX,
            int endY,
            Duration holdDuration,
            Duration moveDuration) {

        PointerInput finger = createFinger();

        Sequence sequence = createSequence(finger);

        sequence.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        startX,
                        startY));

        sequence.addAction(
                finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()));

        if (!holdDuration.isZero()) {
            sequence.addAction(new Pause(finger, holdDuration));
        }

        sequence.addAction(
                finger.createPointerMove(
                        moveDuration,
                        PointerInput.Origin.viewport(),
                        endX,
                        endY));

        sequence.addAction(
                finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()));

        perform(sequence);
    }

    /**
     * Executa uma sequência W3C.
     */
    protected void perform(Sequence sequence) {

        driver.perform(Collections.singletonList(sequence));

    }

    /**
     * Cria um ponteiro de toque.
     */
    protected PointerInput createFinger() {

        return new PointerInput(
                PointerInput.Kind.TOUCH,
                "finger");

    }

    /**
     * Cria uma sequência.
     */
    protected Sequence createSequence(PointerInput finger) {

        return new Sequence(finger, 1);

    }

    /**
     * Retorna o tamanho da tela.
     */
    protected Dimension screenSize() {

        return driver.manage().window().getSize();

    }

    /**
     * Retorna o centro da tela.
     */
    protected Point centerOfScreen() {

        Dimension size = screenSize();

        return new Point(
                size.width / 2,
                size.height / 2);

    }

    /**
     * Retorna o centro de um elemento.
     */
    protected Point centerOf(WebElement element) {

        Point location = element.getLocation();
        Dimension size = element.getSize();

        return new Point(
                location.getX() + (size.width / 2),
                location.getY() + (size.height / 2));

    }

    /**
     * Executa um gesto horizontal em um elemento.
     */
    protected void horizontalGesture(
            WebElement element,
            double startPercent,
            double endPercent) {

        Point point = element.getLocation();
        Dimension size = element.getSize();

        int centerY = point.getY() + size.height / 2;

        int startX = point.getX() + (int) (size.width * startPercent);
        int endX = point.getX() + (int) (size.width * endPercent);

        performGesture(
                startX,
                centerY,
                endX,
                centerY);

    }

    /**
     * Executa um gesto vertical em um elemento.
     */
    protected void verticalGesture(
            WebElement element,
            double startPercent,
            double endPercent) {

        Point point = element.getLocation();
        Dimension size = element.getSize();

        int centerX = point.getX() + size.width / 2;

        int startY = point.getY() + (int) (size.height * startPercent);
        int endY = point.getY() + (int) (size.height * endPercent);

        performGesture(
                centerX,
                startY,
                centerX,
                endY);

    }

    /**
     * Long press em um elemento.
     */
    protected void longPress(
            WebElement element,
            Duration holdDuration) {

        Point center = centerOf(element);

        performGesture(
                center.getX(),
                center.getY(),
                center.getX(),
                center.getY(),
                holdDuration,
                Duration.ZERO);

    }

    /**
     * Tap em coordenadas.
     */
    protected void tap(
            int x,
            int y) {

        performGesture(
                x,
                y,
                x,
                y,
                Duration.ofMillis(100),
                Duration.ZERO);

    }

}