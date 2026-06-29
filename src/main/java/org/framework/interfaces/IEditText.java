package org.framework.interfaces;

public interface IEditText {

	IEditText sendKeys(String text);

	IEditText clear();

	String getText();

	boolean isDisplayed();

	boolean isEnabled();

}