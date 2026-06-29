import io.appium.java_client.android.AndroidDriver;
import org.framework.gestures.Gesture;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;

public class Swipe extends Gesture {

    public Swipe(AndroidDriver driver) {
        super(driver);
    }

    public void up() {

        Dimension size = screenSize();

        performGesture(
                size.width / 2,
                (int)(size.height * 0.80),
                size.width / 2,
                (int)(size.height * 0.20));

    }

    public void down() {

        Dimension size = screenSize();

        performGesture(
                size.width / 2,
                (int)(size.height * 0.20),
                size.width / 2,
                (int)(size.height * 0.80));

    }

    public void left(WebElement element) {

        horizontalGesture(element,0.90,0.10);

    }

    public void right(WebElement element) {

        horizontalGesture(element,0.10,0.90);

    }

}