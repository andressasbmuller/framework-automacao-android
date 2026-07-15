package org.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PermissionHandler {

    public static void aceitarPermissaoSeVisivel(WebDriver driver) {
        By botaoPermissao = By.id("com.android.permissioncontroller:id/permission_allow_button");

        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(botaoPermissao))
                    .click();
            System.out.println("[INFO] Permissão do sistema aceita com sucesso.");
        } catch (TimeoutException | NoSuchElementException e) {
            System.out.println("[INFO] Pop-up de permissão não apareceu ou já havia sido aceito anteriormente.");
        }
    }
}