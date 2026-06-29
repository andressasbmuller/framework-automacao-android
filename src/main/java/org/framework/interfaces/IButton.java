package org.framework.interfaces;

public interface IButton {

	/**
	 * Realiza o clique no botão e gera o log com screenshot.
	 * @return A própria instância do IButton para encadeamento de métodos.
	 */
	IButton click();

	/**
	 * Valida se o botão está visível na tela e gera o log correspondente.
	 * @return A própria instância do IButton para encadeamento de métodos.
	 */
	IButton exists();

	/**
	 * Verifica se o botão está habilitado para interação.
	 * @return true se estiver habilitado, false caso contrário.
	 */
	boolean isEnabled();

	/**
	 * Captura o texto visível do botão.
	 * @return Texto contido no elemento.
	 */
	String getText();
}