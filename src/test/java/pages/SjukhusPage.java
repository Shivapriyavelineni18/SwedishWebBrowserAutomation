package pages;

import genericMethods.CommonMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SjukhusPage extends CommonMethods {

    public SjukhusPage(WebDriver driver) {
        super(driver);
    }



    @FindBy(xpath = "//h1[contains(text(),'Sjukhus fördelat per region')]")
    private WebElement sjukhusPageTitle;

    @FindBy(xpath = "//a[contains(text(),'Ersta sjukhus')]")
    private WebElement erstaSjukhus;

    @FindBy(xpath = "//h1[contains(text(),'Ersta sjukhus')]")
    private WebElement erstaSjukhusPageTitle;

    @FindBy(id="select-keyword-filter-checkbox-hjart-och-karlsjukdomar")
    private WebElement filterHjartOchKarlsjukdomar;

    @FindBy(xpath = "//label[contains(text(),'Hjärt- och kärlsjukdomar')]")
    private WebElement labelHjartOchKarlsjukdomar;

    @FindBy(xpath = "//*[@id=\"main-scroll-el\"]/main/div/div[2]/div[1]/div[1]/button")
    private WebElement cameraButton;

    @FindBy(id="select-multiple-units-checkbox-all-regions")
    private WebElement allRegionsAndKingdomCheckBox;

    @FindBy(xpath = "//*[@id=\"main-scroll-el\"]/main/div/div[2]/div[2]/div[2]/div[1]/table/tbody/tr[11]/td[1]/button")
    private WebElement uppsalaDeleteButton;









    public WebElement getErstaSjukhusPageTitle() {
        return erstaSjukhusPageTitle;
    }

    public WebElement getSjukhusPageTitle() {
        return sjukhusPageTitle;
    }
    public WebElement getErstaSjukhus() {
        return erstaSjukhus;
    }

    public WebElement getFilterHjartOchKarlsjukdomar() {
        return filterHjartOchKarlsjukdomar;
    }

    public WebElement getLabelHjartOchKarlsjukdomar() {
        return labelHjartOchKarlsjukdomar;
    }

    public WebElement getCameraButton() {
        return cameraButton;
    }

    public WebElement getAllRegionsAndKingdomCheckBox() {
        return allRegionsAndKingdomCheckBox;
    }

    public WebElement getUppsalaDeleteButton() {
        return uppsalaDeleteButton;
    }
}
