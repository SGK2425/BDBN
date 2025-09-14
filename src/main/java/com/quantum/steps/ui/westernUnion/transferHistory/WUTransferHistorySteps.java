package com.quantum.steps.ui.westernUnion.transferHistory;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class WUTransferHistorySteps extends PageObject_Base {

    @QAFTestStep
    @Then("^WU - Verify User is on Western Union Transfer History Tab$")
    public void verifyUserIsOnWUTransferHistory() throws Exception {
        Logger.logStep("Verifying User is on Western Union Transfer History Tab");
        wuTransferHistory.verifyUserIsOnWUTransferHistoryPage();
    }

    @QAFTestStep
    @Then("^WU - Click on Filter button on Western Union History tab$")
    public void clickOnFilterBtnWUTransferHistory() throws Exception {
        Logger.logStep("Click on filter button on Western Union Transfer History tab");
        wuTransferHistory.clickOnFilterButtonOnWUTransferHistoryPage();
    }

    @QAFTestStep
    @Then("^WU - Verify the Filter modal on Western Union History tab$")
    public void verifyFilterModalWUTransferHistory() throws Exception {
        Logger.logStep("Verifying the filter modal on Western Union Transfer History tab");
        wuTransferHistory.validateFilterModalOnWUTransferHistoryPage();
    }

    @QAFTestStep
    @Then("^WU - User Selects Cancelled Filter on Western Union History Modal$")
    public void clickOnCancelledFilterOnWUTransferHistoryModal() throws Exception {
        Logger.logStep("Clicking on \"Cancelled\"  filter status");
        wuTransferHistory.selectFilterStatusWUTransferHistory(WUTransferHistoryBase.WU_FILTER_STATUS.CANCELLED.toString());
    }

    @QAFTestStep
    @Then("^WU - User Selects Refunded Filter on Western Union History Modal$")
    public void clickOnRefundedFilterOnWUTransferHistoryModal() throws Exception {
        Logger.logStep("Clicking on \"Refunded\"  filter status");
        wuTransferHistory.selectFilterStatusWUTransferHistory(WUTransferHistoryBase.WU_FILTER_STATUS.REFUNDED.toString());
    }

    @QAFTestStep
    @Then("^WU - User Selects All Filter on Western Union History Modal$")
    public void clickOnAllFilterOnWUTransferHistoryModal() throws Exception {
        Logger.logStep("Clicking on \"All\"  filter status");
        wuTransferHistory.selectFilterStatusWUTransferHistory(WUTransferHistoryBase.WU_FILTER_STATUS.ALL.toString());
    }

    @QAFTestStep
    @Then("^WU - User Selects Received Filter on Western Union History Modal$")
    public void clickOnReceivedFilterOnWUTransferHistoryModal() throws Exception {
        Logger.logStep("Clicking on \"Received\"  filter status");
        wuTransferHistory.selectFilterStatusWUTransferHistory(WUTransferHistoryBase.WU_FILTER_STATUS.RECEIVED.toString());
    }

    @QAFTestStep
    @Then("^WU - User Clicks Outside Western Union History Filter Modal$")
    public void clickOutsideWUHistoryModal() throws Exception {
        Logger.logStep("Clicking outside Western Union History Modal");
        wuTransferHistory.clickOutsideModalOnWUTransferHistoryPage();
    }

    @QAFTestStep
    @Then("^WU - User Clicks on Close Button on Western Union History Modal$")
    public void clickCloseBtnWUHistoryModal() throws Exception {
        Logger.logStep("Clicking Close Button Western Union History Modal");
        wuTransferHistory.clickCloseBtnOnWUTransferHistoryPage();
    }

    @QAFTestStep
    @Then("^WU - Verify Filter modal is displayed on Western Union History Tab$")
    public void verifyFilterModalDisplayedWUHistory() throws Exception {
        Logger.logStep("Verifying the display of filter modal on WU History tab");
        wuTransferHistory.verifyFilterModalDisplayedWUTransferHistoryPage();
    }

    @QAFTestStep
    @Then("^WU - Verify Reset on Western Union History Filter Modal$")
    public void verifyResetBtnWUHistoryModal() throws Exception {
        Logger.logStep("Verifying Reset button on Western Union History modal");
        wuTransferHistory.verifyResetButtonWUTransferHistory();
    }

    @QAFTestStep
    @And("^WU - Verify the Content of Money Transfer History page in Empty State$")
    public void checkTheEmptyMoneyTransferHistoryPage() throws Exception {
        Logger.logStep("Checking the Content of Western Union Money Transfer history page in Empty State");
        wuTransferHistory.verifyTheEmptyMoneyTransferHistoryPage();
    }

    @QAFTestStep
    @And("^WU - Verify the Columns on Western Union Money Transfer History page$")
    public void verifyColumnsWUHistory() throws Exception {
        Logger.logStep("Verifying the columns on Western Union Money Transfer History page ");
        wuTransferHistory.verifyWuColumnsTransferHistoryTable();
    }

    @QAFTestStep
    @And("^WU - Verify sorting on Western Union Money Transfer History Table$")
    public void verifyWUMoneyHistorySorting() throws Exception {
        Logger.logStep("Verifying the sorting functionality on Western Union Money Transfer History Table");
        wuTransferHistory.verifyWUDateColumnSorting();
        wuTransferHistory.verifyWUAmountColumnSorting();
        wuTransferHistory.verifyWURecipientColumnSorting();
        wuTransferHistory.verifyWUConfirmationNumberColumnSorting();
        wuTransferHistory.verifyWUStatusColumnSorting();
    }

    @QAFTestStep
    @And("^WU - Verify Filtered Result on Western Union Money Transfer History Table$")
    public void verifyWUFilteredResult() throws Exception {
        Logger.logStep("Verifying the filtered result based on the filter applied.");
        wuTransferHistory.verifyWUFilterResults();
    }

    @QAFTestStep
    @Then("^WU - User Clicks Apply button on Western Union History Filter Modal$")
    public void verifyApplyBtnWUHistoryModal() throws Exception {
        Logger.logStep("Verifying Apply button on Western Union History modal");
        wuTransferHistory.verifyApplyButtonWUTransferHistory();
    }

    @QAFTestStep
    @Then("^WU - Click on a Payee on WU Money Transfer History List$")
    public void clickOnPayeeWUHistoryList() throws Exception {
        Logger.logStep("Click on a payee from WU Money Transfer History List");
        wuTransferHistory.clickAPayeeOnWUHistoryList();
    }

    @QAFTestStep
    @Then("^WU - Click on Cancel Transfer CTA on WU Money Transfer Details Page$")
    public void clickOnCancelCTADetails() throws Exception {
        Logger.logStep("Click on Cancel Transfer CTAon WU Money Transfer Details Page");
        wuTransferHistory.clickCancelTransferCTAOnDetails();
    }

    @QAFTestStep
    @Then("^WU - Verify WU Cancel Details Step 1$")
    public void verifyCancelTransferDetailsWU() throws Exception {
        Logger.logStep("Verify Cancel Transfer Details Step 1");
        wuTransferHistory.validateCancelTransfer();
    }

    @QAFTestStep
    @Then("^WU - Verify content on Money Transfer Details page$")
    public void verifyMoneyTransferDetailsPageContent() throws Exception {
        Logger.logStep("Verify content on Money Transfer Details page");
        wuTransferHistory.verifyMoneyTransferDetailsPage();
    }

    @QAFTestStep
    @Then("^WU - Click on Continue button on Cancel Money Transfer Step 1$")
    public void clickContinueBtnOnCancelMT() throws Exception {
        Logger.logStep("Clicking on Continue button on Cancel Money Transfer Step 1");
        wuTransferHistory.clickContinueBtnCancelMoneyTransferStep1();
    }

    @QAFTestStep
    @Then("^WU - Verify WU Cancel Details Step 2$")
    public void verifyCancelTransferDetailsStep2WU() throws Exception {
        Logger.logStep("Verify Cancel Transfer Details Step 2");
        wuTransferHistory.validateCancelTransferDetailsStep2();
    }

    @QAFTestStep
    @Then("^WU - Verify WU Cancel Details Step 3$")
    public void verifyCancelTransferDetailsStep3WU() throws Exception {
        Logger.logStep("Verify Cancel Transfer Details Step 3");
        wuTransferHistory.validateCancelTransferSuccess();
    }

    @QAFTestStep
    @Then("^WU - Click on Continue button on Cancel Money Transfer Step 2$")
    public void clickContinueBtnOnCancelMTStep2() throws Exception {
        Logger.logStep("Clicking on Continue button on Cancel Money Transfer Step 2");
        wuTransferHistory.clickContinueOnCancelMoneyTransferStep2();
    }

    @QAFTestStep
    @Then("^WU - Click Terms and Conditions checkbox on Cancel Money Transfer Step 2$")
    public void clickTermsAndConditionsOnCancelMTStep2() throws Exception {
        Logger.logStep("Clicking Terms and Conditions checkbox  on Cancel Money Transfer Step 2");
        wuTransferHistory.clickCancelTermsAndConditionsStep2();
    }

    @QAFTestStep
    @Then("^WU - Click Edit Recipient Name on WU Money Transfer Details Page$")
    public void clickEditRecipientNameWUMTDetails() throws Exception {
        Logger.logStep("Clicking Edit Recipient Name on WU Money Transfer Details");
        wuTransferHistory.clickEditRecipientCTA();
    }

    @QAFTestStep
    @Then("^WU - Validate WU Change Recipient Name Modal$")
    public void validateWUChangeRecipientModal() throws Exception {
        Logger.logStep("Validate WU Change Recipient Name Modal");
        wuTransferHistory.validateChangeRecipientNameModal();
    }

    @QAFTestStep
    @Then("^WU - Enter New First Name on Change Recipient Name Modal$")
    public void enterFirstNameChangeRecipientModal() throws Exception {
        Logger.logStep("Enter New First Name on Change Recipient Name Modal");
        wuTransferHistory.enterRecipientFirstNameOnChangeRecipientModal(AutomationData.getFakeData().name().firstName());
    }

    @QAFTestStep
    @Then("^WU - Enter New Last Name on Change Recipient Name Modal$")
    public void enterLastNameChangeRecipientModal() throws Exception {
        Logger.logStep("Enter New Last Name on Change Recipient Name Modal");
        wuTransferHistory.enterRecipientLastNameOnChangeRecipientModal(AutomationData.getFakeData().name().lastName());
    }

    @QAFTestStep
    @Then("^WU - Click Terms and Conditions checkbox on Change Recipient Name Modal$")
    public void clickTCChangeRecipientModal() throws Exception {
        Logger.logStep("Click Terms and Conditions checkbox on Change Recipient Name Modal");
        wuTransferHistory.clickTermsAndConditionsOnChangeRecipientModal();
    }

    @QAFTestStep
    @Then("^WU - Click Update Recipient Name on Change Recipient Name Modal$")
    public void clickRecipientNameCTAOnChangeRecipientModal() throws Exception {
        Logger.logStep("Click Update Recipient Name on Change Recipient Name Modal");
        wuTransferHistory.clickUpdateRecipientNameCTA();
    }

    @QAFTestStep
    @Then("^WU - Click Done button on Cancel Money Transfer Success page$")
    public void clickDoneCancelMoneySuccess() throws Exception {
        Logger.logStep("Click Done button on Cancel Money Transfer Success page");
        wuTransferHistory.clickDoneCancelSuccess();
    }

    @QAFTestStep
    @Then("^WU - Verify Success Message on Change Recipient Name$")
    public void verifySuccessMsgChangeRecipient() throws Exception {
        Logger.logStep("Verify Success Message on Change Recipient Name");
        wuTransferHistory.verifyUpdateRecipientSuccesMsg();
    }

    @QAFTestStep
    @Then("^WU - Verify User is on Money Transfer Details page$")
    public void verifyUserIsOnMoneyTransferDetailsPage() throws Exception {
        Logger.logStep("Verify User is on Money Transfer Details page");
        wuTransferHistory.verifyUserIsOnMoneyTransferDetails();
    }

    @QAFTestStep
    @Then("^WU - Click WU Money Details breadcrumb$")
    public void clickWUMoneyDetailsBreadcrumb() throws Exception {
        Logger.logStep("Click on Money Transfer Details breadcrumb");
        wuTransferHistory.clickMoneyDetailsBreadcrumb();
    }

    @QAFTestStep
    @Then("^WU - Verify Mandatory First Name error on Change Recipient Modal$")
    public void verifyFirstNameMandatoryErrChangeRecipientModal() throws Exception {
        Logger.logStep("Verify Mandatory First Name error on Change Recipient Modal");
        wuTransferHistory.verifyMandatoryFirstNameErrorBannerAndInline();
    }

    @QAFTestStep
    @Then("^WU - Verify Mandatory Last Name error on Change Recipient Modal$")
    public void verifyLastNameMandatoryErrChangeRecipientModal() throws Exception {
        Logger.logStep("Verify Mandatory First Name error on Change Recipient Modal");
        wuTransferHistory.verifyMandatoryLastNameErrorBannerAndInline();
    }

    @QAFTestStep
    @Then("^WU - Verify Mandatory T&C checkbox error on Change Recipient Modal$")
    public void verifyTCMandatoryErrChangeRecipientModal() throws Exception {
        Logger.logStep("Verify Mandatory T&C checkbox error on Change Recipient Modal");
        wuTransferHistory.verifyMandatoryTermsAndConditionsErrorBannerAndInline();
    }

    @QAFTestStep
    @Then("^WU - Verify First Name Special Character error on Change Recipient Modal$")
    public void verifyFNameSplCharErrChangeRecipientModal() throws Exception {
        Logger.logStep("Verify First Name Special Character error on Change Recipient Modal");
        wuTransferHistory.verifySpecialCharactersFirstNameErrorBannerAndInline();
    }

    @QAFTestStep
    @Then("^WU - Verify Last Name Special Character error on Change Recipient Modal$")
    public void verifyLNameSplCharErrChangeRecipientModal() throws Exception {
        Logger.logStep("Verify Last Name Special Character error on Change Recipient Modal");
        wuTransferHistory.verifySpecialCharactersLastNameErrorBannerAndInline();
    }

    @QAFTestStep
    @Then("^WU - Clear the field values on Change Recipient Name Modal$")
    public void clearChangeRecipientNameModal() throws Exception {
        Logger.logStep("Clear the field values on Change Recipient Name Modal");
        wuTransferHistory.clearValuesOnChangeRecipientNameModal();
    }

    @QAFTestStep
    @Then("^WU - Enter Special Characters on First Name of Change Recipient Modal$")
    public void enterSplCharsIntoFNameChangeRecipientModal() throws Exception {
        Logger.logStep("Enter Special Characters to First Name on Change Recipient Modal");
        wuTransferHistory.enterSpecialCharactersToFirstNameChangeRecipient();
    }

    @QAFTestStep
    @Then("^WU - Enter Special Characters on Last Name of Change Recipient Modal$")
    public void enterSplCharsIntoLNameChangeRecipientModal() throws Exception {
        Logger.logStep("Enter Special Characters to Last Name on Change Recipient Modal");
        wuTransferHistory.enterSpecialCharactersToLastNameChangeRecipient();
    }

    @QAFTestStep
    @Then("^WU - Close Change Recipient Modal$")
    public void closeChangeRecipientModal() throws Exception {
        Logger.logStep("Close Change Recipient Modal");
        wuTransferHistory.closeChangeRecipientNameModal();
    }
}
