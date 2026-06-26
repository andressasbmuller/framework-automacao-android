package org.framework.textfield;

import org.framework.interfaces.ITextField;
import org.framework.reports.Report;
import org.openqa.selenium.By;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidElement;


public class TextField implements ITextField {
	 private AppiumDriver<AndroidElement> driver;
	    private AndroidElement element;
	    /**
	     * Classe de implementa��o da interface ITextField
	     * */
	    public TextField(AppiumDriver<AndroidElement> driver, By by){
	        try{
	            this.driver = driver;
	            this.element = (AndroidElement)this.driver.findElement(by);
	        }catch(Exception e){
	            System.out.print(e.getMessage());
	        }
	    }

	    public ITextField setText(String text){
	        try{
	            if(this.element.isDisplayed()){
	                element.sendKeys(text);
	                Report.log("Inserido o texto: " + text);
	            }else{
	            	Report.logFail("Elemento N�o encontrado");
	            }
	        }catch (Exception e){
	            System.out.print(e.getMessage());
	        }
	        return this;
	    }
}
