package com.quantum.steps.ui.billPayment.makeAPayment;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.LocalDate;
import java.util.List;

public class MakeAPaymentMWeb extends MakeAPaymentBase {
    private static By payeeListXpath = By.xpath(String.format("//div[@aria-label='%s']/select-list-item", LocaleMobile.Transfer.listOfPayess));
    private static By accountListXpath = By.xpath(String.format("//div[@aria-label='%s']/select-list-item", LocaleMobile.Transfer.listOfAccounts));
    private static By continueButtonXpath = By.xpath(String.format("//round-button[@data-ana='%s']", LocaleMobile.Transfer.continueButton));
    private static By amountFieldXpath = By.xpath(String.format("//amount-input[@data-ana='%s']//input", LocaleMobile.Transfer.amount));
    private static By confirmTransferButtonXpath = By.xpath("//round-button[@ng-reflect-analytics='KEY.ANA.CONFIRM']");
    private static By allDoneButtonXpath = By.xpath(String.format("//round-button[contains(@ng-reflect-analytics,'%s')]", LocaleMobile.Transfer.allDoneButtonCaps));
    private static By successPage = By.xpath("//success-page");

    private By paySectionFieldLocator(String label) {
        return By.xpath(String.format("//*[@ng-reflect-label='%s']", label));
    }

    @Override
    public void selectPayeeOnBillPayment(int payeeIndex) throws Exception {
        List<WebElement> payeeCardList = findElementsBy(payeeListXpath);
        WebElement payeeCard = payeeCardList.get(payeeIndex);
        String payeeName = payeeCard.getAttribute("ng-reflect-text1");
        String payeeAccountNumber = payeeCard.getAttribute("ng-reflect-text2");
        billPay.setBillPaymentToPayee(payeeName);
        billPay.setPayeeAccountNumber(payeeAccountNumber);
        payeeCardList.get(payeeIndex).click();
    }

    @Override
    public String validatePayeeCard(WebElement payeeCard, String payeeName, String payeeAccountNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectBankAccFromAccountOnBillPayment(int accountIndex) throws Exception {
        waitForElementToPresentAndDisplayed(paySectionFieldLocator(LocaleMobile.Transfer.fromYourAccount), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(paySectionFieldLocator(LocaleMobile.Transfer.fromYourAccount), AutomationData.WAIT_TIME_30S);
        clickElement(paySectionFieldLocator(LocaleMobile.Transfer.fromYourAccount));
        waitForElementToPresentAndDisplayed(accountListXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(accountListXpath, AutomationData.WAIT_TIME_30S);
        List<WebElement> accountList = findElementsBy(accountListXpath);
        String[] displayedTxt = accountList.get(accountIndex).getAttribute("innerText").split(" ");
        accountList.get(accountIndex).click();

        billPay.setBillPaymentFromAccount(displayedTxt[0]);
        billPay.setBillPaymentFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        billPay.setBillPaymentFromAccountIndex(String.valueOf(accountIndex));
    }

    @Override
    public void enterAmountOnBillPayment(String amount) throws Exception {
        ElementInLineErrors amountTxtBox = new ElementInLineErrors(amountFieldXpath);
        waitForElementToPresentAndDisplayed(amountFieldXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(amountFieldXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(amountFieldXpath).click();
        amountTxtBox.wipeOutText(amountFieldXpath, AutomationData.WAIT_TIME_20S);
        amountTxtBox.sendTextToInput(amountFieldXpath, amount, AutomationData.WAIT_TIME_20S);
        amountTxtBox.sendTab(amountFieldXpath, AutomationData.WAIT_TIME_60S);
        billPay.setBillPaymentTransactionAmount(amount);
    }

    @Override
    public void selectBillPaymentFreq(String frequency) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectBillPaymentDate(LocalDate sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnTakeOverPrimaryButton() throws Exception {
        // TODO: update this for Mobile Convergence
        waitForElementToPresentAndDisplayed(continueButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(continueButtonXpath).click();
        waitForElementToPresentAndDisplayed(confirmTransferButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(confirmTransferButtonXpath).click();
        waitForElementToPresentAndDisplayed(allDoneButtonXpath, AutomationData.WAIT_TIME_20S);
        String confirmationNumber = findElementBy(successPage).getAttribute("ng-reflect-reference-number");
        billPay.setBillPaymentReferenceNumber(confirmationNumber);
        findElementBy(allDoneButtonXpath).click();
        makeAPayment.addBillPaymentTransaction();
    }

    @Override
    public void verifyBillPaymentStep2() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifySameDayBillPaymentStep3() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyAccountBalanceCardsFromAPI() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void cancelHistoricalBillPayFromBOS() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void cancelScheduledBillPayFromBOS() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnPayeeActivityLinkOnDetails() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectEndDateRadioButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectBillPaymentEndDate(LocalDate sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyRecurringBillPaymentStep3() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectCCFromAccountOnBillPay(int accountIndex) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectNumberOfPaymentsRadioButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterNumberOfPayments(String numberOfPayments) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectLOCFromAccountOnBillPay(int accountIndex) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep1OriginalValuesOnEDITClickOnStep2() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyBillPaymentStep1() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectNOEndingRadioButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryFromAccountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMaxAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInsufficientAccountBalanceInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyZeroAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMaxMinSelectableDate() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clearDateField() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterBillPaymentDate(String sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidFormatDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryFirstPaymentDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryEndDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterBillPaymentEndDate(LocalDate sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidEndDateInLineError(boolean isEditFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterAlphanumericBillPaymentEndDate() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidFormatEndDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryNumberOfPaymentsInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidNumberOfPaymentsInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnMakeAPaymentTab() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyAdditionalInfoOnMakeAPaymentTab() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPayeeCardOnMakeAPayment() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyAddAPayeeSectionOnMakeAPayment() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnAddPayeeLink() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyRecentPaymentHistoryOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPaymentHistPageLoadsOnClickLink() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyAddPayeeTakeOver() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterSearchPayeeChar(String inputTxt) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPredictiveSearchResults(boolean matchCount) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clearSearchPayeeInput() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void removeXCharFromPayeeInput(String numberOfChar) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectSearchedPayee() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterPayeeAccountNumber(String accountNumber, boolean maskedPayee) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterPayeeNickName(String payeeNickName) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickAddPayeeOnTakeOver() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyNewPayee(String payeeNickName, String payeeAccountNumber, boolean isPayeeMasked) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyForBillPaymentTabsToLoad() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnPaymentActivityTab() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPaymentActivityTab() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPayeeCardOnDetailsPage(String referenceNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void userOnPaymentActivityTab() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void userClickOnInvestigatePaymentLink() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyBillPaymentTakeoverNotOpened() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void setPayeeBillerID(String payeeBillerID) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPayeeDropDownList() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectChooseAPayee() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPayeeMandatoryError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnEditPayment() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyEditTakeOverStep1Values(String referenceNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void payeeCardValidationNoPaymentInfo(WebElement payeeCard, String payeeName, String payeeAccountNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPaymentEndingOnEDITTakeOver(String referenceNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clearAmountField() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnTakeOverExit() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnTakeOverLeave() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnTakeOverStay() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clearENDDateField() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyLastDayOfMonthHeadsUpTxt() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterDuplicatePayeeNickNameOnAddPayee() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidNickNameInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnPreAuthPaymentLink() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPreAuthPaymentLinkNavigation() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyBillPaymentTakeoverFromAccountPrefilled(String productName, String productIndex) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectPayeeFromDropDownOnTakeOver(int payeeIndex) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPastDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyRecurringPaymentDateCannotBeTodayOrPastInLineError(boolean isEditFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPaymentDateGreaterThan30YrInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPaymentDateAfterEndDateInLineError(boolean isEditFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyEndDateGreaterThan30YrInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterAmountOnEditBillPayment(String referenceNumber, String amount) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectBillPaymentFreqOnEdit(String referenceNumber, String frequency) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectBillPaymentDateOnEdit(String referenceNumber, LocalDate sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectNOEndingRadioButtonOnEditBillPayment(String referenceNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyEditBillPaymentStep2(String referenceNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyRecurringEditBillPaymentStep3(String referenceNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectBillPaymentEndDateOnEditPage(String referenceNumber, LocalDate sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterNumberOfPaymentsOnEditPayment(String referenceNumber, String numberOfPayments) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifySameDayEditBillPaymentStep3(String referenceNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnMakeAnotherPaymentButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectLinkedCCFromAccountOnBillPayment(String currency) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyErrorPageBillPaymentStep3(String errorCode, String errorTxt, String errorHdr) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnBackToBillPaymentsButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnCancelButtonOnAddPayee() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnLeaveButtonOnExitAddPayee() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyOpenAnAccountStateLandingPage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyBillPaymentDateOnStep1() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterValidBillPaymentDate(LocalDate sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }
}
