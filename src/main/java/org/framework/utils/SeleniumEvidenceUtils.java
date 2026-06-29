package org.framework.utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.framework.reports.ScreenShot;
import org.openqa.selenium.WebDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Class with shared methods and action to Selenium Evidence
 * @author Elias Nogueira <elias.nogueira@gmail.com>
 */
public class SeleniumEvidenceUtils {

    private static Properties properties;
    private static final String CONFIG_FILE = "init.properties";
    private static final String SCREENSHOT_ON_PASS = "evidence.screenshot.on.pass";

    /**
     * Load Selenium Evidence property file using try-with-resources
     * @return loaded Properties object
     * @throws IOException if file does not exist
     */
    public static Properties loadProperties() throws IOException {
        if (properties == null) {
            properties = new Properties();
            try (FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE)) {
                properties.load(fileInputStream);
            }
        }
        return properties;
    }

    /**
     * Logs a test step with optional screenshot based on configuration
     */
    public static void log(WebDriver driver, ExtentTest test, Status status, String message) {
        try {
            Properties props = loadProperties();
            boolean screenshotOnPass = Boolean.parseBoolean(props.getProperty(SCREENSHOT_ON_PASS, "true"));

            // If it's a PASS step and screenshot on pass is disabled, just log text
            if (status == Status.PASS && !screenshotOnPass) {
                test.log(status, message);
                return;
            }

            // Capture screenshot and embed inline into the Extent Report
            String screenshotPath = ScreenShot.capture(driver);
            test.log(status, message, MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

        } catch (IOException e) {
            // Fallback: log text if screenshot or properties fail
            test.log(status, message + " (Falha ao anexar evidência visual: " + e.getMessage() + ")");
        }
    }

    public static void logPass(WebDriver driver, ExtentTest test, String message) {
        log(driver, test, Status.PASS, message);
    }

    public static void logFail(WebDriver driver, ExtentTest test, String message) {
        log(driver, test, Status.FAIL, message);
    }

    public static void logInfo(WebDriver driver, ExtentTest test, String message) {
        log(driver, test, Status.INFO, message);
    }
}