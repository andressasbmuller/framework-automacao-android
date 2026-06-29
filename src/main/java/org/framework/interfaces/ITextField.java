package org.framework.interfaces;

/**
 * Interface que define as operações permitidas para componentes de campo de texto (TextField).
 */
public interface ITextField {

	/**
	 * Captura o texto visível dentro do campo de texto.
	 * @return O texto contido no elemento.
	 */
	String getText();

	/**
	 * Limpa o campo de texto e digita o valor informado.
	 * @param text O texto que será inserido no campo.
	 * @return A própria instância do ITextField para permitir o encadeamento de métodos.
	 */
	ITextField sendKeys(String text);

	/**
	 * Limpa o conteúdo atual do campo de texto.
	 * @return A própria instância do ITextField para permitir o encadeamento de métodos.
	 */
	ITextField clear();

	/**
	 * Verifica se o campo de texto está visível na tela.
	 * @return true se estiver visível, false caso contrário.
	 */
	boolean isDisplayed();

	/**
	 * Verifica se o campo de texto está habilitado para interação.
	 * @return true se estiver habilitado, false caso contrário.
	 */
	boolean isEnabled();
}