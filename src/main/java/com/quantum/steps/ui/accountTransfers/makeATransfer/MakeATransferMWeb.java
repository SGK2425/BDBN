package com.quantum.steps.ui.accountTransfers.makeATransfer;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.transactions.AccountTransferTransaction.AccountTransferData;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.LocalDate;
import java.util.List;

public class MakeATransferMWeb extends MakeATransferBase {
    private static By accountListXpath = By.xpath(String.format("//div[@aria-label='%s']/select-list-item", LocaleMobile.Transfer.listOfAccounts));
    private static By amountFieldXpath = By.xpath(String.format("//amount-input[@data-ana='%s']//input", LocaleMobile.Transfer.amount));
    private static By continueButtonXpath = By.xpath(String.format("//round-button[@data-ana='%s']", LocaleMobile.Transfer.continueButton));
    private static By confirmTransferButtonXpath = By.xpath("//round-button[@ng-reflect-analytics='KEY.ANA.CONFIRM']");
    private static By allDoneButtonXpath = By.xpath(String.format("//round-button[contains(@ng-reflect-analytics,'%s')]", LocaleMobile.Transfer.allDoneButtonCaps));
    //Account Transfer Data Object

    private By paySectionFieldLocator(String label) {
        return By.xpath(String.format("//*[@ng-reflect-label='%s']", label));
    }

    @Override
    public void waitForAccountTransfersToLoad() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnTransferActivityTab() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnMakeATransferTab() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public boolean isDetailsPageVerified() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void closeDetailsModal() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnCancelTransferLink() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyEligibleAccountTransfersPage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyNoEligibleAccountTransfersPage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void validateAccountTransferCreditCardTransfers() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void validatePaymentButtonsHidden() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectBankAccFromAccountOnAccTrans(int accountIndex) throws Exception {
        waitForElementToPresentAndDisplayed(paySectionFieldLocator(LocaleMobile.Transfer.fromYourAccount), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(paySectionFieldLocator(LocaleMobile.Transfer.fromYourAccount), AutomationData.WAIT_TIME_30S);
        clickElement(paySectionFieldLocator(LocaleMobile.Transfer.fromYourAccount));
        waitForElementToPresentAndDisplayed(accountListXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(accountListXpath, AutomationData.WAIT_TIME_30S);
        List<WebElement> accountList = findElementsBy(accountListXpath);
        String[] displayedTxt = accountList.get(accountIndex).getAttribute("innerText").split(" ");
        accountList.get(accountIndex).click();
        AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setFromAccount(displayedTxt[0]);
        accTrf.setFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        //accTrf.setFromAccountIndex((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectUSDAccFromAccountOnAccTrans(int accountIndex) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectUSDAccToAccountOnAccTrans(int accountIndex) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void selectBankAccToAccountOnAccTrans(int accountIndex) throws Exception {
        waitForElementToPresentAndDisplayed(paySectionFieldLocator(LocaleMobile.Transfer.toYourAccount), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(paySectionFieldLocator(LocaleMobile.Transfer.toYourAccount), AutomationData.WAIT_TIME_30S);
        clickElement(paySectionFieldLocator(LocaleMobile.Transfer.toYourAccount));
        waitForElementToPresentAndDisplayed(accountListXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(accountListXpath, AutomationData.WAIT_TIME_30S);
        List<WebElement> accountList = findElementsBy(accountListXpath);
        String[] displayedTxt = accountList.get(accountIndex).getAttribute("innerText").split(" ");
        accountList.get(accountIndex).click();
        AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setToAccount(displayedTxt[0]);
        accTrf.setToAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void enterAmountOnAccTrans(String amount,boolean writeFlag) throws Exception {
        ElementInLineErrors amountTxtBox = new ElementInLineErrors(amountFieldXpath);
        waitForElementToPresentAndDisplayed(amountFieldXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(amountFieldXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(amountFieldXpath).click();
        amountTxtBox.wipeOutText(amountFieldXpath, AutomationData.WAIT_TIME_20S);
        amountTxtBox.sendTextToInput(amountFieldXpath, amount, AutomationData.WAIT_TIME_20S);
        amountTxtBox.sendTab(amountFieldXpath, AutomationData.WAIT_TIME_60S);
        AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        if(writeFlag) {
            accTrf.setTransferAmount(amount);
            accountTransferTransaction.setAccountTransferData(accTrf);
        }
    }

    @Override
    public void selectAccountTransferFreq(String frequency, boolean editMode) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyHeadsUpTxt() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void selectAccountTransferDate(LocalDate sDate, boolean editTransferFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void clickOnContinueButton() throws Exception {
        waitForElementToPresentAndDisplayed(continueButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(continueButtonXpath).click();
        waitForElementToPresentAndDisplayed(confirmTransferButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(confirmTransferButtonXpath).click();
        waitForElementToPresentAndDisplayed(allDoneButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(allDoneButtonXpath).click();
    }

    @Override
    public void verifyAccountTransferStep2(boolean editTransferFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyTodayAccountTransferStep3() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void verifyErrorPageAccountTransferStep3(String errorCode, String errorTxt, String errorHdr) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyAccountBalanceCardsOnStep3() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyAccountBalanceCardsFromAPIOnStep3() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void clickOnAccountBalanceCardOnStep3() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void clickOnTakeOverPrimaryButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnTakeOverExit() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnOverlayLeave() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnOverlayStay() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void verifyTakeOverDismissBanner() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryFromAccountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryToAccountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidFormatDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidFormatEndDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMaxMinSelectableDate() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void verifySameToAndFromAccountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clearDateField() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clearENDDateField() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInsufficientAccountBalanceInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMaxAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyZeroAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectNOEndingRadioButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectEndDateRadioButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectAccountTransferEndDate(LocalDate sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterAccountTransferEndDate(LocalDate sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectNumberOfTransferRadioButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterNumberOfTransfers(String numberOfTransfers) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyTakeoverNotOpened() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryEndDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidEndDateInLineError(boolean isEditFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryNumberOfTransferInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidNumberOfTransferInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterAlphanumericAccountTransferEndDate() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMandatoryFirstTransferDateInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyRecurringAccountTransferStep3(boolean editTransferFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyOneTimeFutureAccountTransferStep3(boolean editTransferFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyTransferEndingOnDetailsPage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyTransferEndingOnEDITStep1() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void cancelTransferFromBOS() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectCCFromAccountOnAccTrans(int accountIndex) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectOverLimitCCFromAccountOnAccTrans() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void selectCCToAccountOnAccTrans(int accountIndex) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectLinkedCCFromAccountOnAccTrans(String currency) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectLinkedCCToAccountOnAccTrans() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }


    @Override
    public void selectNonLinkedCCToAccountOnAccTrans() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep2SeeingBelievingOnceMsgBox() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep2SeeingBelievingScheduledMsgBox() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep3CCTransferMsgBox() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep1ExchangeBox() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep2ExchangeBox() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep3ExchangeBox() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep3MoneyReadyBox() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep2OverLimitBox() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyCrossCurrencyDropDown() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectUSDInCurrencyDropDown() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectCADInCurrencyDropDown() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyNewAmountNewRateAlertOnStep1() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyEstAmountAndExchangeRateStep1() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep2TransferBackMsg() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnEditTransfer() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyStep1Values(String oneTime) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyCrossCurrencyAccountTransferStep3() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnEditTransferLinkDetailsPage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyEditTakeOverStep1Values() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnBackToTransferActivity() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifySameDayOverLimitStep3() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMoreThanUSDAmountLimitErrorBanner() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyMoreThanExchangeUSDLimitErrorBanner() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyInvalidAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterAccountTransferDate(String sDate) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyRecurTransferDateCannotBeTodayOrPastError(boolean isEditFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyTransferDateAfterEndDateError(boolean isEditFlow) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyTransferDateCannotBePastError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyTransferDateGreaterThan30YearsError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyTransferEndDateGreaterThan30YearsError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyEstAmountAndExchangeRateOnTakeOver() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnBackToAccountTransfers() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyAccountTransferDateOnStep1() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyCrossCurrencyAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

}