/**
 * RGMT steps to use in feature files. Created by Aydin Mustafayev - 22th August 2022
 */
package com.quantum.steps.ui.rgmt.landingPage;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

@QAFTestStepProvider
public class RGMTLandingSteps extends PageObject_Base {

    /**
     * Wait for Global Money Transfer page to load
     * throws Exception
     */
    @QAFTestStep
    @And("Wait for Global Money Transfer page to load")
    public void waitForRGMTLandingScreenToLoad() throws Exception {
        rgmtLandingPage.waitForRGMTLandingScreenToLoad();
    }

    /**
     * Verify All Tabs on RGMT Screen are loaded
     * throws Exception
     */
    @QAFTestStep
    @Given("Verify Tabs on RGMT screen")
    public void verifyTabsOnRGMT() throws Exception {
        rgmtLandingPage.verifyRGMTTabsLoaded();
    }

    /**
     * Click on Overview Tab on RGMT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Click on Overview Tab on RGMT")
    public void clickOnOverviewTabOnRGMT() throws Exception {
        rgmtLandingPage.clickOnOverviewTabRGMT();
    }

    /**
     * Click on Global transfer history Tab on RGMT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Click on Global transfer history Tab on RGMT")
    public void clickOnGlobalTransferHistoryTabOnRGMT() throws Exception {
        rgmtLandingPage.clickOnGlobalTransferHistoryTab();
    }

    /**
     * Verify Verify Your currency watchlist on Overview Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify Your currency watchlist on Overview Tab")
    public void verifyYourCurrencyWatchlistOnOverviewTab() throws Exception {
        rgmtLandingPage.verifyYourCurrencyTab();
    }

    /**
     * Verify Verify Your currency watchlist on Overview Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify Choose a contact on Overview Tab")
    public void verifyChooseAContactOnOverviewTab() throws Exception{
        rgmtLandingPage.verifyChooseAContactOnOverviewTab();
    }

    /**
     * Verify Verify Global transfer history on Overview Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify Global transfer history on Overview Tab")
    public void verifyGlobalTransferHistoryOnOverviewTab() throws Exception{
        rgmtLandingPage.verifyGlobalTransferHistoryOnOverviewTab();
    }

    /**
     * Verify Verify Other actions on Overview Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify Other actions on Overview Tab")
    public void verifyOtherActionsOnOverviewTab() throws Exception{
        rgmtLandingPage.verifyOtherActionsOnOverviewTab();
    }

    /**
     * Verify the List of Recipients for the Card on Send or Request Money Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Recipients on Overview Tab")
    public void verifyRecipientsOnOverviewTab() throws Exception {
        rgmtLandingPage.verifyRecipientsOnOverviewTab();
    }

    /**
     * Click on Edit button on Currency Watchlist
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Click on Edit button")
    public void clickOnEditButton() throws Exception {
        rgmtLandingPage.clickOnEditButton();
    }

    /**
     * Verify Edit your currency watchlist page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify Edit your currency watchlist page")
    public void verifyEditYourCurrencyWatchlist() throws Exception {
        rgmtLandingPage.verifyEditYourCurrencyWatchlist();
    }

    /**
     * Click all country in the page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Click all country in the page")
    public void clickAllCountryInThePage() throws Exception {
        rgmtLandingPage.clickAllCountryInThePage();
    }

    /**
     * Click random country in the page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Click 5 random country in the page")
    public void click5RandomCountryInThePage() throws Exception {
        rgmtLandingPage.click5RandomCountryInThePage();
    }

    /**
     * Verify country name top and bottom list
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify country name top and bottom list")
    public void verifyCountryNameTopAndBottomList() throws Exception {
        rgmtLandingPage.verifyCountryNameTopAndBottomList();
    }

    /**
     * Click on Continue button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Click on Continue button")
    public void clickOnContinueButton() throws Exception {
        rgmtLandingPage.clickOnContinueButton();
    }

    /**
     * Verify Country name in currency watchlist
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify Country name in currency watchlist")
    public void verifyCountryNameInCurrencyWatchlist() throws Exception {
        rgmtLandingPage.verifyCountryNameInCurrencyWatchlist();
    }

    /**
     * Click to remove all country
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Click to remove all country")
    public void clickToRemoveAllCountry() throws Exception {
        rgmtLandingPage.clickToRemoveAllCountry();
    }

    /**
     * Click on Cancel button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Click on Cancel button on RGMT")
    public void clickOnCancelButton() throws Exception {
        rgmtLandingPage.clickOnCancelButton();
    }

    /**
     * Verify Confirm Cancellation Component in RGMT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify Confirm Cancellation Component in RGMT")
    public void verifyConfirmCancellationComponentInRGMT() throws Exception {
        rgmtLandingPage.verifyConfirmCancelRGMT();
    }

    /**
     * Click on Stay button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Click on Stay button on RGMT")
    public void clickOnStayButtonOnRGMT() throws Exception {
        rgmtLandingPage.clickOnStayButton();
    }

    /**
     * Click on Leave button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Click on Leave button on RGMT")
    public void clickOnLeaveButtonOnRGMT() throws Exception {
        rgmtLandingPage.clickOnLeaveButton();
    }
}