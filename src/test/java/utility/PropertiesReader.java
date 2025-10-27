package utility;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesReader {

    private static final String PROPERTIES_FILE = "/LocaleTest.properties";
    private static Properties properties = new Properties();

    /***
     * static method to get Instance of class AuthProperties
     * @return
     */
    public static PropertiesReader getInstance() {
        final PropertiesReader auth = new PropertiesReader();
        auth.loadProperties(auth.getPropertiesFile());
        return auth;
    }




/****
 * get the property file as input stream
 * @return
 *
 */
private InputStream getPropertiesFile(){
    return this.getClass().getResourceAsStream(PROPERTIES_FILE);
}

/***
 * Load properties
 * @param propertiesStream
 *
 */

public void loadProperties(InputStream propertiesStream)
{
    try{
        properties.load(propertiesStream);
    }
    catch(IOException e)
    {
        e.printStackTrace();
    }
}

public void setProperty(String key,String value){
     properties.setProperty(key,value);
        }

        public String getProperty(String key){
        return properties.getProperty(key);
        }

}
