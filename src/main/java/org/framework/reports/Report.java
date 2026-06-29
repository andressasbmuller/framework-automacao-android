package org.framework.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Report {

    private static ExtentReports extent;
    private static ExtentTest test;

    // Inicializa o gerenciador de relatórios (chame no início da execução dos testes)
    public static void initReport(String reportName) {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/reports/" + reportName + ".html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
    }

    // Cria um nó para o teste atual (chame no @Before de cada teste)
    public static void startTest(String testName) {
        if (extent != null) {
            test = extent.createTest(testName);
        }
    }

    /**
     * Registra um log de sucesso/informação SEM screenshot.
     */
    public static void log(String message) {
        System.out.println("[INFO] " + message);
        if (test != null) {
            test.log(Status.PASS, message);
        }
    }

    /**
     * Registra um log de sucesso/informação COM screenshot (padrão que você usou no click/sendKeys).
     * @param message Mensagem do log.
     * @param screenshotBase64 String em Base64 da captura de tela vinda da ScreenShot.capture().
     */
    public static void log(String message, String screenshotBase64) {
        System.out.println("[INFO] " + message);
        if (test != null) {
            test.log(Status.PASS, message,
                    MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
        }
    }

    /**
     * Registra uma falha no relatório e exibe no console.
     * @param message Mensagem de erro capturada no catch.
     */
    public static void logFail(String message) {
        System.err.println("[FAIL] " + message);
        if (test != null) {
            test.log(Status.FAIL, message);
        }
    }

    /**
     * Registra uma falha no relatório incluindo o screenshot do momento do erro.
     */
    public static void logFail(String message, String screenshotBase64) {
        System.err.println("[FAIL] " + message);
        if (test != null) {
            test.log(Status.FAIL, message,
                    MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
        }
    }

    // Salva o relatório finalizado (chame no @AfterClass ou após toda a suite de testes)
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}