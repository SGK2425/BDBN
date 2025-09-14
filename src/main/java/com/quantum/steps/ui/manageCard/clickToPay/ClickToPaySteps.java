package com.quantum.steps.ui.manageCard.clickToPay;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.PendingException;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class ClickToPaySteps extends PageObject_Base {

    /**
     * CLick on Back Arrow
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^CLick on Back Arrow$")
    public void clickOnBackArrow() throws Exception {
        clickToPay.clickOnManageCardBackArrowLink();
    }

    /**
     * Back to previous page from windows
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^CLick on Back Arrow from browser$")
    public void clickOnBackArrowFromBrowser() throws Exception {
        clickToPay.backToPreviousPage();
    }

    /**
     * Verify title of Setup C2P Information Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("^Check the title of Setup C2P Information Page$")
    public void checkTheTitleOfSetupC2PInformationPage() throws Exception {
        clickToPay.checkTheTitleC2P();
    }

    /**
     * Verify image size
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Check image size$")
    public void checkImageSize() throws Exception {
        clickToPay.checkImageSize();
    }


    /**
     * Verify the body C2P Information Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("^Check the Content of Body on Setup C2P Information Page$")
    public void checkTheContentOfBodyOnSetupCPInformationPage() throws Exception {
        clickToPay.checkTheContentOfBodyOnC2P();
    }


    /**
     * Check the "Set-Up" now button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("^Check the set up now button$")
    public void checkTheSetUpNowButton() throws Exception {
        clickToPay.verifySetUpBtnDisplayed();
    }

    /**
     * Click Set UP Now and Continue Btn
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click Set UP Now and Continue Btn$")
    public void clickSetUPNowAndContinueBtn() throws Exception {
        clickToPay.clickSetUpNowAndContinueBtn();
    }


    /**
     * Verify navigates user to external page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("^Verify navigates user to external page$")
    public void verifyNavigatesUserToExternalPage() throws Exception {
        clickToPay.verifyNavigateToExternalPage();
    }

    /**
     * Click Set UP Now Btn
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click Set UP Now Btn$")
    public void clickSetUpNowBtn() throws Exception {
        clickToPay.clickSetUpNowBtn();
    }

    /**
     * Verify content of Confirmation Modal Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("^Verify content of Confirmation Modal Screen$")
    public void verifyContentOfConfirmationModalScreen() throws Exception {

        clickToPay.verifyTheContentOfConfirmationModalScreen();
    }

    /**
     * Click Continue Btn
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Click Continue Btn$")
    public void clickContinueBtn() throws Exception {
        clickToPay.clickContinueBtn();
    }

    /**
     * Verify Cross Btn functionality
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify Cross Btn functionality$")
    public void verifyCrossBtnFunctionality() throws Exception {
        clickToPay.verifyCrossBtnFunctionality();
    }

    /**
     * Navigate back to click to pay page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Navigate back to click to pay page$")
    public void navigateBackToClickToPayPage() throws Exception {
        clickToPay.navigateBackToClickToPayScreen();
    }


    /**
     * Verify CLick to Pay information page section2 header
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify CLick to Pay information page section2 header$")
    public void verifyCLickToPayInformationPageSection2Header() throws Exception {
        clickToPay.verifyCLickToPayInformationPageSection2Header();
    }


    /**
     * Verify sub-headings and body
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify sub-headings and body$")
    public void verifySubHeadingsAndBody() throws Exception {
        clickToPay.verifySubHeadingsAndBody();
    }


    /**
     * Scroll down to FAQ questions
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Scroll down to FAQ questions$")
    public void scrollDownToFAQQuestions() throws Exception {
        clickToPay.scrollDownToFAQQuestions();
    }


    /**
     * Validate all FAQ Chevrons are in collapse state by default
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Validate all FAQ Chevrons are in collapse state by default$")
    public void validateAllFAQChevronsAreInCollapseStateByDefault() throws Exception {
        clickToPay.validateAllFAQChevronsAreInCollapseStateByDefault();
    }

    /**
     * Verify all the FAQ question
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify all the FAQ question$")
    public void verifyAllTheFAQQuestion() throws Exception {
        clickToPay.verifyAllTheFAQQuestion();
    }

    /**
     * Click on the nth FAQ Chevron and verify is expended and check its answer
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Click on the \"([^\"]*)\" FAQ Chevron and verify is expended and check its answer$")
    public void clickOnTheNthFAQChevronAndVerifyIsExpendedAndCheckItsAnswer(String nthFAQChevrod) throws Exception {
        clickToPay.clickOnTheNthFAQChevronAndVerifyIsExpendedAndCheckItsAnswer(nthFAQChevrod);

    }

    /**
     * Validate footer of the click to pay page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Validate footer of the click to pay page$")
    public void validateFooterOfTheClickToPayPage() throws Exception {
        clickToPay.validateFooterOfTheClickToPayPage();
    }

    /**
     * CLick on last FAQ Question
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^CLick on last FAQ Question$")
    public void clickOnLastFAQQuestion() throws Exception {
        clickToPay.clickOnLastFAQQuestion();
    }

    /**
     * Click on the hyperlink
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("^Click on the hyperlink$")
    public void clickOnTheHyperlink() throws Exception {
        clickToPay.clickOnTheHyperlink();
    }

}
