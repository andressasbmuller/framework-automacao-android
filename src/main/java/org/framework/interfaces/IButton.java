package org.framework.interfaces;

import io.appium.java_client.SwipeElementDirection;
/**
 * Interface implementada pela classe Button.
 * */
public interface IButton {
	/**
	 * Verifica se o elemento est� aparecendo na tela, e ap�s isso, se ele estiver aparecendo, o pressiona. Caso o contr�rio, apresenta uma exce��o.
	 * */
	IButton click();
	
	/**
	 * Verifica se o elemento est� aparecendo na tela, e ap�s isso, se ele estiver aparecendo, o move para a dire��o passada pelo usu�rio. Caso o contr�rio, apresenta uma exce��o.
	 * */
    IButton swipe(SwipeElementDirection var1, int var2);
    
    /**
     * Verifica se o elemento existe e � disposto na tela.
     * */
    IButton exists();
}
