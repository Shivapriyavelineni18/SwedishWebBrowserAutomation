package genericMethods;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


import java.io.File;
import java.util.List;

public class CommonMethods {
    protected WebDriver driver;
    private static Logger logger = LogManager.getLogger(CommonMethods.class
            .getName());

    public CommonMethods(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
    }

    public WebDriverWait webDriverWait() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        return wait;
    }

    public boolean checkElementVisibility(WebElement element) {
        boolean result = false;

        try {

            if ((webDriverWait().until(ExpectedConditions.visibilityOf(element))) != null) {
                result = true;
            }

            logger.debug("Element " + element.getText() + " Exist");
            return result;
        } catch (Exception e) {
            logger.debug("Element does not exist ");
            return result;

        }

    }

    public boolean checkElementClickability(WebElement element) {
        boolean result = false;

        try {

            if ((webDriverWait().until(ExpectedConditions.elementToBeClickable(element))) != null) {
                result = true;
            }

            logger.debug("Element Exist: " + element);
            return result;
        } catch (Exception e) {
            logger.debug("Element doesnot exist " + element);
            return result;

        }

    }

    public boolean checkElementVisibilityWithText(String txtToLook) {
        boolean result = false;
        WebElement element = driver.findElement(By.xpath("//*[contains(text(),'"+txtToLook+"')]"));
        try {

            if (webDriverWait().until(ExpectedConditions.textToBePresentInElement(element, txtToLook)) != null) {
                result = true;
            }

            logger.debug("Element Visible " + element);
            return result;
        } catch (Exception e) {
            logger.debug("Element is not Visible: " + element);
            return result;

        }
    }




        public void elementClick (WebElement element){
            try {

                if (checkElementVisibility(element)) {
                    if (checkElementClickability(element)) {

                        JavascriptExecutor js = (JavascriptExecutor) driver;
                        js.executeScript(
                                "arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');",
                                element);

                        String elementName = element.getText();
                        element.click();
                        logger.debug(elementName + " was clicked");
                    }
                }
            } catch (Exception e) {
                logger.debug(e);
                Assert.fail("Element was not found");
            }
        }

        public void elementClickWithText (String text){
            try {
                WebElement element = driver.findElement(By.xpath("//*[contains(text(),'"+text+"')]"));
                if (checkElementVisibilityWithText(text)) {

                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript(
                            "arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');",
                            element);

                    String elementName = element.getText();
                    element.click();
                    logger.debug(elementName + " was clicked");
                }

            } catch (Exception e) {
                logger.debug(e);
                Assert.fail("Element was not found");
            }
        }

    public void selectRadioButtonByValue(String value, String name) {
        try {
            List<WebElement> browserRadio = driver.findElements(By.name(name));
            WebElement butterRadioButton;

            for (int i = 0; i < browserRadio.size(); i++) {

                if (browserRadio.get(i).getAttribute("value").equalsIgnoreCase(value)) {
                    butterRadioButton = browserRadio.get(i);

                    elementClick(butterRadioButton);

                    logger.debug(browserRadio.get(i).getAttribute("value") + "radio button is checked: "
                            + browserRadio.get(i).isSelected());

                    break;
                }

            }

        }

        catch (Exception e) {
            Assert.fail("Radio Button was not Found");
        }

    }

    public void selectValuefromdrpdwn(WebElement element, String Value) {
        try {
            webDriverWait().until(ExpectedConditions.elementToBeClickable(element));
            Select drpdown = new Select(element);
            drpdown.selectByVisibleText(Value);
            logger.debug("" + Value + "Drop down selected");
        } catch (Exception e) {
            Assert.fail("Drop down " + Value + " value not selected");
        }
    }


    public boolean isFileDownloaded(String downloadPath, String fileName) {
        File dir = new File(downloadPath);
        File[] dirContents = dir.listFiles();

        for (int i = 0; i < dirContents.length; i++) {
            if (dirContents[i].getName().equals(fileName)) {
                // File has been found, it can now be deleted:
                dirContents[i].delete();
                return true;
            }
        }
        return false;
    }

    public boolean validateAlertMesssage(String txt){
        boolean result = false;
        try {
          String message = driver.switchTo().alert().getText();
            if (message.equalsIgnoreCase(txt))
                result = true;
        }
        catch(Exception e)
        {
            Assert.fail("Alert has some issues");
        }
        return result;
    }
    
    
    
    public void verifyDrpDownValues(int expectedSize,String firstValue,String lastValue,WebElement element)
    {
        Select select = new Select(element);
        List<WebElement> elements = select.getOptions();
            int size =  elements.size();
            Assert.assertTrue(size==expectedSize,"Count of Dropdown Values matched");
        String firstElementValue = elements.get(0).getText();
        Assert.assertTrue(firstElementValue==firstValue,"First dropdown value"+firstElementValue+ "matched with expected value"+firstValue);
        String lastElementValue = elements.get(size-1).getText();
        Assert.assertTrue(lastElementValue ==lastValue,"First dropdown value"+ lastElementValue + "matched with expected value"+lastValue);
    }
}