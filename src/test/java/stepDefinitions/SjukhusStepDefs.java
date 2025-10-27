package stepDefinitions;

import org.springframework.beans.factory.annotation.Autowired;
import pages.Base;
import utility.Configurations;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.HomePage;
import pages.RegisterPage;
import pages.SjukhusPage;

public class SjukhusStepDefs extends Base {

    @Autowired
    RegisterPage register;

    @Autowired
    HomePage home;

    @Autowired
    SjukhusPage sjukhus;

    @And("User Clicks on Sjukhus option from the Indikatorer")
    public void userClicksOnSjukhusOptionFromTheIndikatorer() {
        home.elementClick(home.getMenuButton());
        home.elementClick(home.getSjukhusMenuItem());
    }

    @And("User lands on Sjukhus fördelat per region page")
    public void userLandsOnSjukhusFördelatPerRegionPage() {
        Assert.assertEquals(sjukhus.checkElementVisibility(sjukhus.getSjukhusPageTitle()), true);
    }

    @And("Verify if the notification {string} is displayed")
    public void verifyIfTheNotificationIsDisplayed(String arg0) {
        Assert.assertEquals(sjukhus.validateAlertMesssage(arg0), true);
    }

    @When("User clicks on {string} from Stockholm  Hospitals")
    public void userClicksOnFromStockholmHospitals(String arg0) {
        sjukhus.elementClick(sjukhus.getErstaSjukhus());
    }


    @Then("User lands on Ersta sjukhus page")
    public void userLandsOnErstaSjukhusPage() {
        sjukhus.checkElementVisibility(sjukhus.getErstaSjukhusPageTitle());
    }


    @When("User selects the Kön as {string} and Period as {string} and selects {string} option from Filtrera data på nyckelord")
    public void userSelectsTheKönAsAndPeriodAsAndSelectsOptionFromFiltreraDataPåNyckelord(String arg0, String arg1, String arg2) {
        register.selectValuefromdrpdwn(register.getGenderDrpdwn(),arg0);
        register.selectValuefromdrpdwn(register.getPeriodDrpdwn(),arg1);
        sjukhus.elementClick(sjukhus.getFilterHjartOchKarlsjukdomar());

    }

    @Then("Verify if the {string} filter is applied")
    public void verifyIfTheFilterIsApplied(String arg0) {
        sjukhus.checkElementVisibility(sjukhus.getLabelHjartOchKarlsjukdomar());
    }

    @When("User clicks on {string} value")
    public void userClicksOnValue(String arg0) {
        sjukhus.elementClickWithText(arg0);
    }


    @Then("Verify if User lands on {string} page")
    public void verifyIfUserLandsOnPage(String arg0) {
        sjukhus.checkElementVisibilityWithText(arg0);
    }

    @When("user clicks on Camera icon in the hospital page")
    public void userClicksOnCameraIconInTheHospitalPage() {
        sjukhus.elementClick(sjukhus.getCameraButton());
    }

    @Then("Verify if the screenshot gets downloaded")
    public void verifyIfTheScreenshotGetsDownloaded() {
        sjukhus.isFileDownloaded(Configurations.Url.downloadPath,Configurations.Url.fileName);
    }


    @When("User selects the checkbox  Alla regioner + Riket  and removes Uppsala from Enheter")
    public void userSelectsTheCheckboxAllaRegionerRiketAndRemovesUppsalaFromEnheter() {
        sjukhus.elementClick(sjukhus.getAllRegionsAndKingdomCheckBox());
        sjukhus.elementClick(sjukhus.getUppsalaDeleteButton());
    }

    @Then("verify if Uppsala is removed from the page")
    public void verifyIfUppsalaIsRemovedFromThePage() {
        sjukhus.checkElementVisibility(sjukhus.getUppsalaDeleteButton());
    }
}


