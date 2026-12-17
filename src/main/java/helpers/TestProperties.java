package helpers;

import java.util.ResourceBundle;

public class TestProperties {

    private static final ResourceBundle PROPERTIES =
            ResourceBundle.getBundle("config");

    public static String getProperty(String key) {
        return PROPERTIES.getString(key);
    }
}