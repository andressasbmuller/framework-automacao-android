package org.framework.buttons;

import io.appium.java_client.android.AndroidDriver;
import org.framework.interfaces.IButton;
import org.framework.reports.Report;
import org.framework.reports.ScreenShot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Button implements IButton {

    private final AndroidDriver driver;
    private final By locator;

    public Button(AndroidDriver driver, By locator) {
        this.driver = driver;
        this.locator = locator;
    }

    private WebElement getElement() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    @Override
    public IButton click() {

        try {

            getElement().click();

            Report.log(
                    "Botão clicado com sucesso.",
                    ScreenShot.capture(driver)
            );

        } catch (Exception e) {

            Report.logFail(
                    "Erro ao clicar no botão: " + e.getMessage()
            );

            throw e;
        }

        return this;
    }

    @Override
    public IButton exists() {

        try {

            boolean displayed = getElement().isDisplayed();

            if (displayed) {
                Report.log("Botão encontrado.");
            }

        } catch (Exception e) {

            Report.logFail("Botão não encontrado.");

            throw e;
        }

        return this;
    }

    @Override
    public boolean isEnabled() {

        return getElement().isEnabled();

    }

    @Override
    public String getText() {

        return getElement().getText();

    }

}