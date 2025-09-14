package com.quantum.steps.ui.globals.freddy.subHeader;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class SubHeaderSteps extends PageObject_Base {

    /**
     * Verify user is on SubHeaderWeb Bar.
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User navigates and verifies all link on SubHeader section$")
    public void verifyNavigationToSubHeaderSection() throws Exception {
        subHeader.verifyUserNavigationToSubHeaderSection();
    }

    /**
     * Click on Interac e-Transfers Link
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Click on Interac e-Transfers Link")
    public void clickOnInteracETransfersLinkOnSubHeader() throws Exception {
        subHeader.clickOnInteracETransfersLink();
    }

    /**
     * Click on Account Transfers Link
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Click on Account Transfers Link")
    public void clickOnAccountTransfersLinkOnSubHeader() throws Exception {
        subHeader.clickOnAccountTransfersLink();
    }

    /**
     * Click on Bill Payments Link
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Click on Bill Payments Link")
    public void clickOnBillPaymentsLinkOnSubHeader() throws Exception {
        Logger.logStep("Clicking on Bill Payments link");
        subHeader.clickOnBillPaymentsLink();
    }

    /**
     * Click on Accounts Link
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Click on Accounts Link")
    public void clickOnAccountsLink() throws Exception {
        subHeader.clickOnAccountsLink();
    }

    /**
     * Click on Bank Services Link
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Click on Bank Services Link")
    public void bankServicesLinkClick() throws Exception {
        subHeader.clickOnBankServicesLink();
        isMoveMoney.set(false);
    }

    @QAFTestStep
    @When("Click on Move Money Link")
    public void clickMoveMoneyLink() throws Exception {
        subHeader.clickMoveMoneyTab();
        isMoveMoney.set(true);
    }
    /**
     * Click on RGMT Link
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Click on RGMT Link")
    public void clckOnRGMTLink() throws Exception {
        Logger.logStep("Click on RGMT link");
        subHeader.clickOnRGMTLink();
   }

    @QAFTestStep
    @When("^Click on Western Union Money Transfer Link$")
    public void clickOnWesternUnionMoneyTransferLinkOnSubHeader() throws Exception {
        Logger.logStep("Clicking on Western Union Money Transfer link");
        subHeader.clickOnWesternUnionMoneyTransferLink();
    }

    @QAFTestStep
    @Then("^Verify Western Union Money Transfer not displayed$")
    public void verifyWUNotDisplayed() throws Exception {
        Logger.logStep("Verifying Western Union Money Transfer link is not displayed");
        subHeader.verifyWesternUnionMoneyTransferNotDisplayed();
    }

    @QAFTestStep
    @And("^Verify SubHeader Navigation Bar on Account Summary$")
    public void verifySubheaderNavigationBar() throws Exception {
        subHeader.verifySubheaderNavigationBar();
    }
}