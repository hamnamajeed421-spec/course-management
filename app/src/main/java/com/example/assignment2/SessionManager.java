package com.example.assignment2;

import android.content.Context;
import android.content.SharedPreferences;

/** Simulated local "database" using SharedPreferences. */
public class SessionManager {
    private static final String PREF = "assignment2_prefs";
    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_LOGGED_IN = "logged_in";

    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public void saveUser(String name, String email, String password) {
        prefs.edit()
                .putString(KEY_NAME, name)
                .putString(KEY_EMAIL, email.toLowerCase())
                .putString(KEY_PASSWORD, password)
                .apply();
    }

    public boolean userExists(String email) {
        String saved = prefs.getString(KEY_EMAIL, null);
        return saved != null && saved.equalsIgnoreCase(email);
    }

    public boolean checkLogin(String email, String password) {
        return userExists(email) && password.equals(prefs.getString(KEY_PASSWORD, null));
    }

    public void updatePassword(String password) {
        prefs.edit().putString(KEY_PASSWORD, password).apply();
    }

    public void setLoggedIn(boolean value) {
        prefs.edit().putBoolean(KEY_LOGGED_IN, value).apply();
    }

    public String getName() { return prefs.getString(KEY_NAME, "User"); }
    public String getEmail() { return prefs.getString(KEY_EMAIL, ""); }
}
