package pages;


import genericMethods.CommonMethods;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends CommonMethods  {

    private static Logger logger = LogManager.getLogger(HomePage.class
            .getName());

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//button[contains(text(),'Ok')]")
    private WebElement okButton;

    @FindBy(xpath = "//button[contains(text(),'Meny')]")
    private WebElement menuButton;

    @FindBy(xpath = "//a[contains(text(),'Register')]")
    private WebElement registerMenuItem;

    @FindBy(xpath = "//a[contains(text(),'Sjukhus')]")
    private WebElement sjukhusMenuItem;

    @FindBy(xpath = "//a[contains(text(),'Sjukdomstillstånd')]")
    private WebElement sjukdomstillståndMenuItem;

    @FindBy(xpath = "//a[contains(text(),'Områdesrapporter')]")
    private WebElement områdesrapporterMenuItem;




    public WebElement getMenuButton() {
        return menuButton;
    }

    public WebElement getRegisterMenuItem() {
        return registerMenuItem;
    }
    public WebElement getSjukhusMenuItem() {
        return sjukhusMenuItem;
    }
    public WebElement getSjukdomstillståndMenuItem() {
        return sjukdomstillståndMenuItem;
    }
    public WebElement getOmrådesrapporterMenuItem() {
        return områdesrapporterMenuItem;
    }
    public WebElement getOkButton() {
        return okButton;
    }

public void clickOkButton()
{
    getOkButton().click();
}

}
