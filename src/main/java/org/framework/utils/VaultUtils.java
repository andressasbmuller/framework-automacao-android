package org.framework.utils;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * Utility class to securely manage and store runtime test data/secrets (Vault).
 * Thread-safe implementation designed for parallel test execution.
 */
public class VaultUtils {

	// ThreadLocal garante que cada Thread (teste em paralelo) tenha seu próprio mapa isolado
	private static final ThreadLocal<JSONObject> vaultStorage = ThreadLocal.withInitial(JSONObject::new);

	/**
	 * Gets the JSONObject instance unique to the current thread.
	 */
	private static JSONObject getStorage() {
		return vaultStorage.get();
	}

	/**
	 * Stores a key-value pair in the thread's local vault.
	 * @param key unique identifier
	 * @param value data value
	 */
	public static void setData(String key, String value) throws JSONException {
		getStorage().put(key, value);
	}

	/**
	 * Retrieves data from the thread's local vault.
	 * @param key unique identifier
	 * @return the associated String value, or null if key doesn't exist
	 */
	public static String getData(String key) {
		return getStorage().optString(key, null);
	}

	/**
	 * Clears the current thread's storage.
	 * Essential to call this at the end of the test execution (BaseTest @AfterMethod) to prevent memory leaks.
	 */
	public static void clear() {
		vaultStorage.remove();
	}
}