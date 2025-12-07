package utils;

import org.json.JSONArray;
import org.json.JSONObject;

public class PayloadBuilder {

    public static String createUserPayload(String userName, String password) {
        JSONObject body = new JSONObject();
        body.put("userName", userName);
        body.put("password", password);
        return body.toString();
    }

    public static String generateTokenPayload(String userName, String password) {
        // same payload structure
        return createUserPayload(userName, password);
    }

    public static String addBookPayload(String userId, String isbn) {
        JSONObject root = new JSONObject();
        root.put("userId", userId);

        JSONArray isbns = new JSONArray();
        JSONObject isbnObj = new JSONObject();
        isbnObj.put("isbn", isbn);
        isbns.put(isbnObj);

        root.put("collectionOfIsbns", isbns);

        return root.toString();
    }

    public static String replaceBookPayload(String userId, String newIsbn) {
        JSONObject body = new JSONObject();
        body.put("userId", userId);
        body.put("isbn", newIsbn);
        return body.toString();
    }

    public static String deleteBookPayload(String userId, String isbn) {
        JSONObject body = new JSONObject();
        body.put("userId", userId);
        body.put("isbn", isbn);
        return body.toString();
    }
}
