package stepDefinitions;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import pages.Base;
import pages.HomePage;
import pages.RegisterPage;
import utility.Configurations;

public class RegisterStepDefs extends Base  {



RegisterPage register = new RegisterPage(driver);


HomePage home = new HomePage(driver);



    @Given("User is on  vardenisiffror home  page in {string} browser")
    public void userIsOnVardenisiffrorHomePageInBrowser(String arg0) {
       intialize(arg0);
    }

    @When("User clicks on Meny Button")
    public void userClicksOnMenyButton() {
        home.clickOkButton();

    }


    @And("User Clicks on Register option from the Indikatorer")
    public void userClicksOnRegisterOptionFromTheIndikatorer() {
        register.elementClick(home.getRegisterMenuItem());
    }



    @Then("User lands on Register och källsystem page")
    public void userLandsOnRegisterOchKällsystemPage() {
        Assert.assertEquals(register.checkElementVisibility(register.getRegisterPageTitle()),true);
    }

    @When("User Enters {string} in the Search bar")
    public void userEntersInTheSearchBar(String arg0) {
        register.getSearchField().sendKeys(arg0);
    }

    @Then("Verify if the value {string} is displayed")
    public void verifyIfTheValueIsDisplayed(String arg0) {
        register.checkElementVisibilityWithText(arg0);
        
    }

    @When("User clicks on  option {string}")
    public void userClicksOnOption(String arg0) {
        register.elementClickWithText(arg0);
    }

    @Then("User lands on {string} page")
    public void userLandsOnPage(String arg0) {
        register.checkElementVisibilityWithText(arg0);
    }

    @When("User selects the Kön as {string}  and Period as {string} and clicks on {string}")
    public void userSelectsTheKönAsAndPeriodAsAndClicksOn(String arg0, String arg1, String arg2) {
        register.selectValuefromdrpdwn(register.getGenderDrpdwn(),arg0);
        register.selectValuefromdrpdwn(register.getPeriodDrpdwn(),arg1);
        register.elementClick(register.getExportExcelButton());
    }


    @Then("Verify if the excel sheet gets downloaded")
    public void verifyIfTheExcelSheetGetsDownloaded() {

    register.isFileDownloaded(Configurations.Url.downloadPath,Configurations.Url.fileName);

    }

}
