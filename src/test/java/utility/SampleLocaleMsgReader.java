package utility;

import java.util.Locale;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;

public class SampleLocaleMsgReader {
private static String language = PropertiesReader.getInstance().getProperty("locale.language");
private static String country = PropertiesReader.getInstance().getProperty("locale.country");

private static ResourceBundle resourceBundle = null;
private static Locale locale = null;

public static String getString(String code){
 //get locale object
    locale = new Locale(language,country);

    //get resource bundle
    resourceBundle = PropertyResourceBundle.getBundle("LocaleTest",locale);

    //get the message
    String message = resourceBundle.getString(code).trim();
    return message;


}


}
