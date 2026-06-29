package org.framework.reports;

import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class ScreenShot {

	// Construtor privado para evitar instanciação, já que a classe possui apenas métodos utilitários estáticos
	private ScreenShot() {
	}

	/**
	 * Captura a tela do dispositivo utilizando o WebDriver/AppiumDriver padrão.
	 * Atende tanto WebDrivers puros quanto AppiumDriver (Appium 9).
	 * * @param driver Instância do driver atual
	 * @return Caminho relativo da imagem salva para o Extent Reports
	 */
	public static String capture(WebDriver driver) {
		if (driver == null) {
			Report.log(String.valueOf(Status.WARNING), "Não foi possível capturar screenshot: WebDriver está nulo.");
			return "";
		}

		File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		// Gerando um nome único baseado em UUID para evitar sobrescrita de imagens
		String fileName = UUID.randomUUID() + ".png";
		String path = "./reports/imgs/" + fileName;

		return saveImageFile(source, path);
	}

	/**
	 * Sobrecarga do método para aceitar explicitamente o AppiumDriver (caso prefira legibilidade no código).
	 * Como o AppiumDriver estende WebDriver, ele delega diretamente para o método principal.
	 * * @param driver Instância do AppiumDriver
	 * @return Caminho relativo da imagem salva
	 */
	public static String capture(AppiumDriver driver) {
		return capture((WebDriver) driver);
	}

	/**
	 * Copia o arquivo temporário de screenshot para a pasta de relatórios do projeto.
	 */
	private static String saveImageFile(File source, String path) {
		try {
			FileUtils.copyFile(source, new File(path));
		} catch (IOException e) {
			Report.log(String.valueOf(Status.FAIL), "Erro ao salvar o arquivo de ScreenShot: " + e.getMessage());
		}

		// Retorna o caminho limpo, sem o prefixo './reports/' para que o Extent Reports consiga linkar a imagem de forma relativa
		return path.replace("./reports/", "");
	}
}