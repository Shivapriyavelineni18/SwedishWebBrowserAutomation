package pages;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import utility.Configurations;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

public class Base {
    public static WebDriver driver;
    private static final Logger logger = LogManager.getLogger(Base.class
            .getName());

    public WebDriver intialize(String browser)
    {
        /*********************************************************************
         * To Open the individual active browser
         *********************************************************************/

        switch(browser) {
            case "chrome":
                HashMap<String, Object> prefsMap = new HashMap<>();
                prefsMap.put("download.default_directory", ".//test//downloads");
                ChromeOptions options = new ChromeOptions();
                System.setProperty("webdriver.chrome.driver", "C:\\Users\\dchintap\\IdeaProjects\\Cepheid\\src\\test\\resources\\webDrivers\\chromedriver.exe");
                options.setBinary("C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe");
                options.setExperimentalOption("prefs", prefsMap);
                driver = new ChromeDriver(options);
                driver.manage().deleteAllCookies();
                driver.get(Configurations.Url.app_url);
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
                break;
            case "firefox":
                System.setProperty("webdriver.gecko.driver", ".//test//downloads");
                driver = new FirefoxDriver();
                driver.manage().deleteAllCookies();
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
                break;
            case "ie":
                System.setProperty("webdriver.ie.driver", ".//test//downloads");
                driver = new InternetExplorerDriver();
                driver.manage().deleteAllCookies();
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
                break;
        }

       return driver;

    }

    public static void closeBrowser() {
        /*********************************************************************
         * To close the individual active browser
         *********************************************************************/

        try {
            driver.close();
            logger.debug("Closing the browser");
            driver = null;
        } catch (Exception e) {
            logger.error(e);
        }
    }



    public static void quitBrowser() {
        /*********************************************************************
         * To check if multiple driver is active then quit all the driver.
         *********************************************************************/
        try {
            if (driver != null) {
                driver.quit();
                logger.debug("chrome driver quit");
            }
        } catch (Exception e) {
            logger.error(e);
        }

    }
}
