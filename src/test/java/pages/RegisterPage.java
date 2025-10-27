package pages;

import genericMethods.CommonMethods;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends CommonMethods {

    private static Logger logger = LogManager.getLogger(RegisterPage.class
            .getName());
    public RegisterPage(WebDriver driver )
    {
        super(driver);
    }





    @FindBy(id="search-informationSources")
    private WebElement searchField;

    @FindBy(xpath = "//h1[contains(text(),'Register och källsystem')]")
    private WebElement registerPageTitle;

    @FindBy(xpath = "//h1[contains(text(),'Nationella kvalitetsregistret för systembehandling av psoriasis, PsoReg')]")
    private WebElement psoriasisPageTitle;

    @FindBy(id="select-gender")
    private WebElement genderDrpdwn;

    @FindBy(id="select-periodtype-")
    private WebElement periodDrpdwn;

    @FindBy(xpath = "//button[contains(text(),'Exportera excel')]")
    private WebElement exportExcelButton;


    public WebElement getSearchField() {
        return searchField;
    }



    public WebElement getRegisterPageTitle() {
        return registerPageTitle;
    }



    public WebElement getPsoriasisPageTitle() {
        return psoriasisPageTitle;
    }



    public WebElement getGenderDrpdwn() {
        return genderDrpdwn;
    }



    public WebElement getPeriodDrpdwn() {
        return periodDrpdwn;
    }



    public WebElement getExportExcelButton() {
        return exportExcelButton;
    }






















}
