package utility;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;
import pages.HomePage;

public class LocaleTest {
    private static Logger logger = LogManager.getLogger(LocaleTest.class
            .getName());
    @Test
   public void testLocalMessage()
    {
        String message = SampleLocaleMsgReader.getString("home.menuitems.name");
        logger.debug(message);
    }

}
