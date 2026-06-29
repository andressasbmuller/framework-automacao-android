package org.framework.app;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;

public final class App {

    private static final String APPIUM_SERVER = "http://127.0.0.1:4723";

    private App() {
    }

    /**
     * Inicializa o driver Android utilizando um APK.
     */
    public static AndroidDriver startAndroid(String deviceName, String apkFile) {

        try {

            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setDeviceName(deviceName);
            options.setNoReset(true);
            options.setApp(getApkPath(apkFile).toString());

            AndroidDriver driver =
                    new AndroidDriver(new URL(APPIUM_SERVER), options);

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            return driver;

        } catch (MalformedURLException e) {
            throw new RuntimeException("URL do Appium inválida.", e);
        }
    }

    /**
     * Inicializa utilizando appPackage/appActivity.
     */
    public static AndroidDriver startAndroid(
            String deviceName,
            String appPackage,
            String appActivity) {

        try {

            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setDeviceName(deviceName);
            options.setNoReset(true);
            options.setAppPackage(appPackage);
            options.setAppActivity(appActivity);

            AndroidDriver driver =
                    new AndroidDriver(new URL(APPIUM_SERVER), options);

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            return driver;

        } catch (MalformedURLException e) {
            throw new RuntimeException("URL do Appium inválida.", e);
        }
    }

    /**
     * Aguarda alguns segundos.
     */
    public static void waitForLoading() {

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }

    /**
     * Finaliza o driver.
     */
    public static void stop(AndroidDriver driver) {

        if (driver != null) {
            driver.quit();
        }

    }

    /**
     * Retorna o caminho absoluto do APK.
     */
    private static Path getApkPath(String apkFile) {

        return Path.of(
                System.getProperty("user.dir"),
                "apps",
                apkFile
        );

    }

}