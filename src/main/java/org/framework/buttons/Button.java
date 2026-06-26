package org.framework.buttons;

import org.framework.interfaces.IButton;
import org.framework.reports.Report;
import org.framework.reports.ScreenShot;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.SwipeElementDirection;
import io.appium.java_client.android.AndroidElement;


public class Button implements IButton {
	private AppiumDriver<AndroidElement> driver;
    private AndroidElement element;
    /**
     * Classe de implementa��o da interface IButton
     * */
    public Button(AppiumDriver<AndroidElement> driver, By by){
        try {
            this.driver = driver;
            this.element = (AndroidElement)this.driver.findElement(by);
        } catch (TimeoutException var4) {
        	Report.logFail("Elemento n�o encontrado");
        }
    }

    public IButton click(){
        try{
            if(this.element.isDisplayed()){
                this.element.click();
                Report.log("Elemento Clicado", ScreenShot.capture(this.driver));
            }
        }catch (Exception e){
        	Report.logFail("Falha ao clicar no bot�o");
        }
        return this;
    }

    public IButton swipe(SwipeElementDirection var1, int var2){
        try{
            if(this.element.isDisplayed()){
                this.element.swipe(var1, var2);
                Report.log("Elemento movido com sucesso", ScreenShot.capture(this.driver));
            }
        }catch (Exception e){
        	Report.logFail("Elemento n�o foi movido.");
        }
        return this;
    }

    public IButton exists(){
    	try {
			if(this.element.isDisplayed()) {
				Report.log("Elemento existente na tela.");
			}
		} catch (Exception e) {
			Report.logFail("Elemento inexistente.");
		}
        return this;
    }
}
