/**
 * GIC Renewals steps to be used by feature files / scripts to be defined in here. Created by Kishore Das - 19th Jul 2022
 */
package com.quantum.steps.ui.investmentAccount.gicRenewals;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class GICRenewalSteps extends PageObject_Base {
    /**
     * Click on the GIC Renewal Banner
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Click on the GIC Renewal Banner$")
    public void clickOnGicRenewalBanner() throws Exception {
        Logger.logStep("Click on the GIC Renewal Banner");
        renewGIC.clickOnGICRenewalBanner();
    }


    /**
     * Validate that the Appropriateness page is displayed
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate that the Appropriateness page is displayed$")
    public void waitForAppropriatenessPageToBeDisplayed() throws Exception {
        Logger.logStep("Validating that appropriateness page is displayed");
        renewGIC.waitForAppropriatenessPageToBeDisplayed();
    }

    /**
     * Validate that all the elements (text,link,button etc. ) in the Appropriateness page are displayed correctly
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate that all the elements and content in Appropriateness page is displayed correctly$")
    public void validateAppropriatenessPage() throws Exception {
        renewGIC.verifyAllElementsInAppropriatenessPage();
    }


    /**
     * Click on the Cancel button in Appropriateness page of GIC Renewal flow
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Click on the Cancel button in Appropriateness page$")
    public void clickOnCancelButtonInAppropriatenessPage() throws Exception {
        Logger.logStep("Click on the Cancel button in Appropriateness page");
        renewGIC.clickOnCancelBtn();
    }

    /**
     * Click on the Continue button in Appropriateness page of GIC Renewal flow
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Click on the Continue button in Appropriateness page$")
    public void clickOnContinueButtonInAppropriatenessPage() throws Exception {
        Logger.logStep("Click on the Continue button in Appropriateness page");
        renewGIC.clickOnContinueBtn();
    }

    /**
     * Verify that the "Step X of 3" of GIC Renewal flow is displayed alongwith proper step name and page header
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate that the Step\"(.+)\" of 3 of GIC Renewal flow is displayed$")
    public void verifyRenewGicTakeoverOnStepX(int currentStep) throws Exception {
            Logger.logStep(String.format("Verify Renew GIC Stepper & Page Header on Step %s", currentStep));
            renewGIC.verifyGicStepperOnStepX(currentStep);
    }

     /**
     * Method to go to French pages
     * Use this only for now, we can move to switching to FR from CDB login page once GIC-FR toggle issue is fixed
     * @throws Exception
     */
     //TODO: This code will need to be removed after JIRA ticket RIDG-553 is completed.
     //This is a temporary method. Currently to navigate to French pages we have to modify the url and navigate.
     //Once the above story is completed USer can switch language in CDB and navigate to French pages without modifying url.
     //At that time we'll no longer need this method and will remove this method for navigating to French pages.
    @QAFTestStep
    @Then ("^Navigate to French GIC pages Temporary Use Only$")
    public void navigateToAppropriatenessPageInFrench() throws Exception {
        Logger.logStep("Navigate to French GIC pages Temporary Use Only");
        BaseTest.getDriver().get("https://www.olb-qa4.dev.bmo.com/banking/digital/gic-renewal/rid/step0?lan=fr");
    }

    /**
     * This will validate the Term Navigation bar in Step1 of GIC renewal flow
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate the Term Navigation Bar$")
    public void verifyTheTermNavigationBar() throws Exception {
        Logger.logStep("Validating the Term Navigation bar in Step1 of GIC renewal flow");
        renewGIC.verifyTheTermNavBar();
    }

    /**
     * This will validate the all the tables present under each Term tabs alongwith their headers
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate all the tables under each Term$")
    public void verifyAllTableUnderEachTerm() throws Exception {
        Logger.logStep("Validating all the tables present under each Term tabs alongwith their headers");
        renewGIC.verifyAllTableSectionsUnderEachTerm();
    }

    /**
     * This will validate all the columns for the Rates Tables
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate all fields in the Rates Table and validate the links$")
    public void verifyAllFieldsInRatesTable() throws Exception {
        Logger.logStep("Validating all the columns for the Rates Tables");
        renewGIC.verifyTheRatesTable();
    }
    /**
     * This will select the radio button next to the desired GIC within the Rates Tables
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Select the GIC \"(.+)\" from the Rates Table$")
    public void selectAGicFromRatesTable(String GicToSelect) throws Exception {
        Logger.logStep(String.format("Selecting GIC '%s' from the Rates Tables", GicToSelect));
        renewGIC.searchAndSelectDesiredGICByGICType(GicToSelect);
    }

    /**
     * This will select the radio button next to the desired GIC within the Maturing GICs Table
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Select the GIC \"(.+)\" from the Maturing GICs Table$")
    public void selectAGicFromMaturingGicsTable(String MaturingGicToSelect) throws Exception {
        Logger.logStep(String.format("Selecting GIC '%s' from the Maturing GICs Tables",MaturingGicToSelect));
        renewGIC.selectDesiredGicFromMaturingGicsTable(MaturingGicToSelect);
    }

    /**
     * This will validate the static text and visibility of the 2 radio buttons in Payout section
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate the payout section text and the two radio buttons visibility$")
    public void verifyPayoutSection() throws Exception {
        Logger.logStep("Validating the static text in Payout section and that 2 radio buttons get displayed");
        renewGIC.verifyMaturityInstructionsSection();
    }

    /**
     * This will validate that the Continue button is showing as disabled
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate that the Continue button is showing as disabled$")
    public void gicRenewalVerifyContinueButtonIsDisabled() throws Exception {
        Logger.logStep("Validating that the Continue button is showing as disabled");
        renewGIC.verifyContinueBtnIsDisabled();
    }

    /**
     * This will validate that the Continue button is showing as Enabled
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate that the Continue button is showing as Enabled$")
    public void gicRenewalVerifyContinueButtonIsEnabled() throws Exception {
        Logger.logStep("Validating that the Continue button is showing as enabled");
        renewGIC.verifyContinueBtnIsEnabled();
    }

    /**
     * This will validate that use can select Autorollover radio button and Continue button gets enabled
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate that User can select the Auto rollover radio button and the Continue button gets Enabled$")
    public void selectPayoutAutorollover() throws Exception {
        Logger.logStep("Validating that User can select the Autorollover radio button and the Continue button gets Enabled");
        renewGIC.selectAutoRolloverRadioButton();
        renewGIC.verifyContinueBtnIsEnabled();
    }

    /**
     * This will validate that user can select Pay to bank acct radio button and Select acct drop down gets displayed
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate that User can select Pay To Bank Acct radio button and Select an Account dropdown gets displayed$")
    public void selectPayoutToBankAcct() throws Exception {
        Logger.logStep("Validating that user can select Pay to bank acct radio button and Select acct drop down gets displayed");
        renewGIC.selectPayToBankAcctRadioButton();
        renewGIC.verifySelectAccountDropDownDisplay();
        renewGIC.verifyContinueBtnIsDisabled();
    }

    /**
     * This will select an account from Pay to my bank account dropdown based on index
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Select the \"(.+)\" account from the Pay to Bank acct dropdown and validate that Continue button gets enabled$")
    public void gicRenewalSelectAcctFromPayToBankDropdown(Integer AcctToSelect) throws Exception {
        Logger.logStep(String.format("Selecting '%s' account from the dropdown",AcctToSelect ));
        renewGIC.selectAnAccountFromPayToBankDropdown(AcctToSelect);
        renewGIC.verifyContinueBtnIsEnabled();
    }

    /**
     * To Verify the step1 page header of GIC renewal flow
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate Step1 Page header of GIC Renewal flow$")
    public void verifyStep1GicRenewalPageHeader() throws Exception {
        Logger.logStep("verifying step1 page header of GIC Renewal Flow");
        renewGIC.verifyStep1GicRenewalPageHeader();
    }

    /**
     * To Verify the Note section on Step1 of GIC renewal page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate the Note Section$")
    public void verifyNoteSection() throws Exception {
        Logger.logStep("To Verify the Note section of Step1 of GIC renewal page");
        renewGIC.verifyNoteSection();
    }

    /**
     * To Verify the maturing investment details section
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate Step1 Maturing Investment Details Section$")
    public void verifyMaturityInvestmentSection() throws Exception {
        Logger.logStep("To Verify the Maturing investment section for Step1 of GIC renewal page");
        renewGIC.verifyMaturityInvestmentSection();
    }

    /**
     * To Verify the content for Choose your Investment section   and to verify the link in step1 of renewal GIC
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate Choose your Investment Section content$")
    public void verifyChooseYourInvestmentSectionContents() throws Exception {
        Logger.logStep("To Verify choose your investment section content for Step1 of GIC renewal page");
        renewGIC.verifyChooseYourInvestmentSectionContents();
    }

    /**
     * To Verify the step2 page header of GIC renewal flow by clicking Continue button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Validate Clicking on Continue button Navigates to Step2 of Renewal GIC flow$")
    public void waitForStep2ofRenewalGICPage() throws Exception {
        Logger.logStep("To verify Clicking on Continue button Navigates to step2 of GIC flow");
        renewGIC.waitForStep2ofRenewalGICPage();
    }

    /**
     * To Verify the step2 of maturing Investment details section
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Verify Step2 Maturing Investment details Section$")
    public void verifyStep2MaturingInvestmentDetailsSection() throws Exception {
        Logger.logStep("To verify step2 of maturing Investment details section");
        renewGIC.verifyStep2MaturingInvestmentDetailsSection();
    }

    /**
     * To Verify the step2 of Reinvestment details section
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Verify Step2 Reinvestment details Section$")
    public void verifyStep2ReinvestmentDetailsSection() throws Exception {
        Logger.logStep("To verify step2 of reinvestment details section");
        renewGIC.verifyStep2ReinvestmentDetailsSection();
    }

    /**
     * To Verify the step2 of Reinvestment details screen buttons
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^verify step2 of Renewal GIC flow contains Back,Cancel and Renew GIC buttons$")
    public void verifyStep2ButtonSection() throws Exception {
        Logger.logStep("To verify the existence of BACK,CONTINUE and RENEW GIC buttons in step2 of renewal GIC");
        renewGIC.verifyStep2ButtonSection();
    }

    /**
     * To Click on back button in step2 of Renewal GIC flow.
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then ("^Click on BACK button in step2 Renewal GIC flow$")
    public void clickBackButtonInStep2RenewalGICPage() throws Exception {
        Logger.logStep("To click BACK button in step2 of renewal GIC");
        renewGIC.clickBackButtonInStep2RenewalGICPage();
    }
}
