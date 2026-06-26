package org.framework.utils;
import org.json.JSONObject;

public class VaultUtils {
	private static JSONObject mapResponse = new JSONObject();
	
	public void setData(String key, String value) {
		mapResponse.put(key, value);
	}
	
	public String getData(String key) {
		return mapResponse.getString(key);
	}
}
