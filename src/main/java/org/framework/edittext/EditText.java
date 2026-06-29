package org.framework.edittext;

import io.appium.java_client.android.AndroidDriver;
import org.framework.interfaces.IEditText;
import org.framework.reports.Report;
import org.framework.reports.ScreenShot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EditText implements IEditText {

	private final AndroidDriver driver;
	private final By locator;

	public EditText(AndroidDriver driver, By locator) {
		this.driver = driver;
		this.locator = locator;
	}

	private WebElement getElement() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	@Override
	public String getText() {

		try {

			String text = getElement().getText();

			Report.log(
					"Texto obtido com sucesso: " + text,
					ScreenShot.capture(driver)
			);

			return text;

		} catch (Exception e) {

			Report.logFail(
					"Erro ao obter o texto: " + e.getMessage()
			);

			throw e;
		}
	}

	@Override
	public IEditText sendKeys(String text) {

		try {

			WebElement element = getElement();

			element.clear();
			element.sendKeys(text);

			Report.log(
					"Texto informado: " + text,
					ScreenShot.capture(driver)
			);

		} catch (Exception e) {

			Report.logFail(
					"Erro ao preencher o campo: " + e.getMessage()
			);

			throw e;
		}

		return this;
	}

	@Override
	public IEditText clear() {

		try {

			getElement().clear();

			Report.log(
					"Campo limpo com sucesso.",
					ScreenShot.capture(driver)
			);

		} catch (Exception e) {

			Report.logFail(
					"Erro ao limpar o campo: " + e.getMessage()
			);

			throw e;
		}

		return this;
	}

	@Override
	public boolean isDisplayed() {

		try {
			return getElement().isDisplayed();
		} catch (Exception e) {
			return false;
		}

	}

	@Override
	public boolean isEnabled() {

		return getElement().isEnabled();

	}

}