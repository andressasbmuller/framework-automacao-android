import io.appium.java_client.android.AndroidDriver;
import org.framework.gestures.Gesture;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;

public class Scroll extends Gesture {

    public Scroll(AndroidDriver driver) {
        super(driver);
    }

    public void down() {

        Dimension size = screenSize();

        performGesture(
                size.width / 2,
                (int)(size.height * 0.80),
                size.width / 2,
                (int)(size.height * 0.20));

    }

    public void up() {

        Dimension size = screenSize();

        performGesture(
                size.width / 2,
                (int)(size.height * 0.20),
                size.width / 2,
                (int)(size.height * 0.80));

    }

    public void inside(WebElement element) {

        verticalGesture(
                element,
                0.80,
                0.20);

    }

}