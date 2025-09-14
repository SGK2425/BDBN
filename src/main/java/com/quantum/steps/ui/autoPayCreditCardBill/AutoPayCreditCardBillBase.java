package com.quantum.steps.ui.autoPayCreditCardBill;

import com.quantum.interfaces.AutoPayCreditCardBillInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public abstract class AutoPayCreditCardBillBase extends PageObject_Base implements AutoPayCreditCardBillInterface {
    private Modal modal = new Modal(GlobalsWeb.takeoverDivBy);

    public static By autoPayCardTitle = By.xpath("//app-badge-card[contains(@id,'automatically-pay-card-tile')]//p[contains(@class,'fdc-title1')]");
    public static By autoPayCardBody = By.xpath("//app-badge-card[contains(@id,'automatically-pay-card-tile')]//p[contains(@class,'fdc-body2')]");
    public static By autoPayCreditCardTitle = By.id("takeover-title");
    public static By autoPayCreditCardBody = By.id("auto-pay-credit-card-step-1-explanatory-text");
    public static By autoPayCreditTooltip = By.xpath(".//fdc-icon");
    public static By stepNameBy = By.id("step-name");
    public static By step1 = By.id("step-label");
    public static By step2 = By.id("step-label");
    public static By step3 = By.id("step-label");

    public static By autoPayCreditDebitDrop = By.xpath("//*[@id='auto-pay-credit-card-step-1-accountToDebit-dropdown']//select");
    public static By autoPayCreditOptionsDrop = By.xpath("//*[@id='auto-pay-credit-card-step-1-paymentOptions-dropdown']//select");

    public static By autoPayCreditDebitDropParent = By.xpath("//fdc-dropdown[@id='auto-pay-credit-card-step-1-accountToDebit-dropdown']");
    public static By autoPayCreditOptionsDropParent = By.xpath("//fdc-dropdown[@id='auto-pay-credit-card-step-1-paymentOptions-dropdown']");

    public static By autoPayTCCheckBoxLabel = By.xpath(".//*[@class='fdc-body1']");
    public static By autoPayTCCheckBoxLink = By.id("auto-pay-credit-card-bill-step-2-terms-and-conditions-link-id");


    public static By autoPayToolTip = By.xpath(".//*[@class='icon medium blue information']");
    public static By autoPayToolTipHeader = By.xpath(".//*[@class='popover-header']");
    public static By autoPayToolTipBody = By.xpath(".//*[@class='popover-content']");
    public static By autoPayToolTipCloseBtn = By.xpath(".//*[@class='icon medium granite close']");


    public static By modalPrimaryBtn = By.id("takeover-primary-button-text");
    public static By editBtn = By.id("takeover-secondary-button");

    public static By inLineError = By.xpath(".//fdc-inline-error//span");

    public static By acctLabelBy = By.xpath(".//fdc-dropdown[@id='auto-pay-credit-card-step-1-accountToDebit-dropdown']//label[@class='form-field__label ng-star-inserted']");
    public static By amountLabelBy = By.xpath(".//fdc-dropdown[@id='auto-pay-credit-card-step-1-paymentOptions-dropdown']//label[@class='form-field__label ng-star-inserted']");

    public static By otherBankNumberInput = By.xpath("//fdc-input[@formcontrolname='financialInstitutionNumber']");
    public static By otherBankInput = By.xpath("//fdc-input[@formcontrolname='branchTransitNumber']");
    public static By otherBankAcctInput = By.xpath("//fdc-input[@formcontrolname='accountNumber']");

    public static By otherBankNumberInputEditable = By.xpath("//fdc-input[@formcontrolname='financialInstitutionNumber']//input");
    public static By otherBankInputEditable = By.xpath("//fdc-input[@formcontrolname='branchTransitNumber']//input");
    public static By otherBankAcctInputEditable = By.xpath("//fdc-input[@formcontrolname='accountNumber']//input");

    public static By otherBankLabelBy = By.xpath(".//fdc-input[@formcontrolname='branchTransitNumber']//label");
    public static By otherBankNumberLabelBy = By.xpath(".//fdc-input[@formcontrolname='financialInstitutionNumber']//label");
    public static By otherBankAccountLabelBy = By.xpath(".//fdc-input[@formcontrolname='accountNumber']//label");

    // page 2
    public static By step2PaymentAccountLabelBy = By.id("auto-pay-credit-card-bill-step-2-payment-account-label");
    public static By step2PaymentAccountBy = By.id("auto-pay-credit-card-bill-step-2-payment-account");
    public static By step2PaymentOptionsLabelBy = By.id("auto-pay-credit-card-bill-step-2-payment-options-label");
    public static By step2PaymentOptionsBy = By.id("auto-pay-credit-card-bill-step-2-payment-options");
    public static By step2OtherBankTransitLabelBy = By.id("auto-pay-credit-card-bill-step-2-branch-transit-number-label");
    public static By step2OtherBankTransitNumberBy = By.id("auto-pay-credit-card-bill-step-2-branch-transit-number");
    public static By step2OtherBankNumberLabelBy = By.id("auto-pay-credit-card-bill-step-2-financial-institution-number-label");
    public static By step2OtherBankNumberNumberBy = By.id("auto-pay-credit-card-bill-step-2-financial-institution-number");
    public static By step2OtherAccountBy = By.id("auto-pay-credit-card-bill-step-2-account-number");
    public static By step2OtherAccountLabelBy = By.id("auto-pay-credit-card-bill-step-2-account-number-label");
    public static By step2ExitButtonBy = By.id("takeover-bottom-link");


    public static By step3ConfSuccessHeaderBy = By.id("auto-pay-credit-card-bill-step-3-success-header");
    public static By step3ConfSuccessHeaderSubtitleBy = By.id("auto-pay-credit-card-bill-step-3-success-subtitle");
    public static By step3ConfAutomaticPaymentsLabelBy = By.xpath(".//*[@class='fdc-title1']");
    public static By step3ConfPaymentAccountLabelBy = By.id("auto-pay-credit-card-bill-step-3-payment-account-label");
    public static By step3ConfPaymentAccountBy = By.id("auto-pay-credit-card-bill-step-3-payment-account");
    public static By step3ConfSuccessAcctLabelBy = By.id("auto-pay-credit-card-bill-step-3-body-details-account-number");
    public static By step3ConfSuccessAcctNumberBy = By.xpath(".//*[@id='auto-pay-credit-card-bill-step-3-body-details-account-number']/ancestor::div[@class='fdc-col-4']/following-sibling::div");
    public static By step3ConfSuccessPaymentSelectionLabelBy = By.xpath(".//*[@class='fdc-subtitle1 fdc-col-4 granite']");
    public static By step3ConfSuccessPaymentSelectionBy = By.xpath(".//div[@class='mt-24p fdc-row']//*[@class='fdc-col-8 fdc-body1']");
    public static By step3ConfSuccessBodyBy = By.id("auto-pay-credit-card-bill-step-3-body-message");
    public static By step3ConfSuccessReferenceLabelBy = By.id("auto-pay-credit-card-bill-step-3-body-details-reference-number");
    public static By step3ConfSuccessReferenceNumberBy = By.xpath(".//*[@id='auto-pay-credit-card-bill-step-3-body-details-reference-number']/following-sibling::span");
    public static By step3ConfSuccessBankNumberLabelBy = By.id("auto-pay-credit-card-bill-step-3-body-details-FI-number");
    public static By step3ConfSuccessBankNumberBy = By.xpath(".//*[@id='auto-pay-credit-card-bill-step-3-body-details-FI-number']/ancestor::div[@class='fdc-col-4']/following-sibling::div");
    public static By step3ConfSuccessTransitByLabel = By.id("auto-pay-credit-card-bill-step-3-body-details-transit-number");
    public static By step3ConfSuccessTransitBy = By.xpath(".//*[@id='auto-pay-credit-card-bill-step-3-body-details-transit-number']/ancestor::div[@class='fdc-col-4']/following-sibling::div");
    public static By step3ConfSuccessPrintBtnBy = By.id("auto-pay-credit-card-bill-step-3-print-button");
    //T&C page
    public static By tcBMOLogo = By.id("hn-bmo-logo");
    public static By tcBMOTitle = By.xpath("//*[@class='headline-1']");
    public static By tcBMOPrintBtn = By.xpath("//fdc-link[@icon='printer']");
    public static By tcBMOHelpFooter = By.id("fn-help-auth");


    private static ThreadLocal<String> debitAcctSelection = new ThreadLocal<>(),
            branchTransitSelection = new ThreadLocal<>(),
            financialInstitutionSelection = new ThreadLocal<>(),
            acctNumberSelection = new ThreadLocal<>(),
            paymentInfoSelection = new ThreadLocal<>(),
            otherBankSelection = new ThreadLocal<>();

    public static String getDebitAcctSelection() {
        return debitAcctSelection.get();
    }

    public static void setDebitAcctSelection(String debitAcctSelectionSTR) {
        debitAcctSelection.set(debitAcctSelectionSTR);
    }

    public static String getBranchTransitSelection() {
        return branchTransitSelection.get();
    }

    public static void setBranchTransitSelection(String branchTransitSelectionSTR) {
        branchTransitSelection.set(branchTransitSelectionSTR);
    }

    public static String getFinancialInstitutionSelection() {
        return financialInstitutionSelection.get();
    }

    public static void setFinancialInstitutionSelection(String financialInstitutionSelectionSTR) {
        financialInstitutionSelection.set(financialInstitutionSelectionSTR);
    }

    public static String getAcctNumberSelection() {
        return acctNumberSelection.get();
    }

    public static void setAcctNumberSelection(String acctNumberSelectionSTR) {
        acctNumberSelection.set(acctNumberSelectionSTR);
    }

    public static String getPaymentInfoSelection() {
        return paymentInfoSelection.get();
    }

    public static void setPaymentInfoSelection(String paymentInfoSelectionSTR) {
        paymentInfoSelection.set(paymentInfoSelectionSTR);
    }

    public static String getOtherBankSelection() {
        return otherBankSelection.get();
    }

    public static void setOtherBankSelection(String otherBankSelectionSTR) {
        otherBankSelection.set(otherBankSelectionSTR);
    }

    @Override
    public void clickOnAccount() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String autoPayCard = AutomationData.getThirdMasterCard();
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(autoPayCard));
    }

    @Override
    public void verifyCreditCardAutoPayBillHeader() throws Exception {
        String modalTitle = modal.getModalTileOrBodyText(autoPayCreditCardTitle, AutomationData.WAIT_TIME_20S);
        assertEquals(modalTitle, LocaleWeb.AutoPayCreditCard.headerOnAutoPayModalTxt, "Verify Credit Card AutoPay Bill Title text");

        WebElement step = modal.getElementFromModal(step1, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step, LocaleWeb.AutoPayCreditCard.stepName1Label, true);

        WebElement stepName = modal.getElementFromModal(stepNameBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(stepName, LocaleWeb.AutoPayCreditCard.stepName1, true);
    }

    @Override
    public void verifyCreditCardAutoPayBillBody() throws Exception {
        String modalBody = modal.getModalTileOrBodyText(autoPayCreditCardBody, AutomationData.WAIT_TIME_5S);
        assertEquals(modalBody, LocaleWeb.AutoPayCreditCard.bodyOnAutoPayCreditCardTxt, "Verify Credit Card AutoPay Bill Body text");
    }

    @Override
    public void verifyCreditCardAutoPayToolTip() throws Exception {
        WebElement modalToolTip = modal.getElementFromModal(autoPayCreditTooltip, AutomationData.WAIT_TIME_5S);
        assertTrue(modalToolTip instanceof WebElement, "Verify Credit Card AutoPay Bill ToolTip icon");
    }


    @Override
    public void clickAndVerifyAutoPayCard() throws Exception {
        WebElement autoPayTitle = findElementByAndTime(autoPayCardTitle, AutomationData.WAIT_TIME_20S);
        WebElement autoPayBody = findElementByAndTime(autoPayCardBody, AutomationData.WAIT_TIME_20S);
        verifyInnerText(autoPayTitle, LocaleWeb.AutoPayCreditCard.cardAutoPayHeaderTxt, true);
        verifyInnerText(autoPayBody, LocaleWeb.AutoPayCreditCard.bodyOnAutoPayCreditCardTxt, true);
        autoPayTitle.click();
    }

    @Override
    public void clickOnAccountToDebitSelectAndVerify() throws Exception {
        String debitAccount = AutomationData.getChequingAccount();
        debitAccount = String.format("%s %s-%s", debitAccount.substring(0, 4), debitAccount.substring(5, 9), debitAccount.substring(9, 12));

        common.selectValidateMenuAndClickOnOptionText(autoPayCreditDebitDrop, LocaleWeb.AutoPayCreditCard.acctDropDownOtherBank,
                AutomationData.WAIT_TIME_3S);
        common.selectMenuAndClickOnOption(autoPayCreditDebitDrop, 0, LocaleWeb.AutoPayCreditCard.acctDropDownChooseAcct,
                AutomationData.WAIT_TIME_3S);
        ElementInLineErrors errorDebit = new ElementInLineErrors(autoPayCreditDebitDropParent);
        List<String> errorList = new ArrayList<>();
        errorList.add(LocaleWeb.AutoPayCreditCard.errorDebitAccount);
        errorDebit.assertInLineErrors(inLineError, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify debit account inline Error");
        errorDebit.selectOptionByPartialText(autoPayCreditDebitDrop, debitAccount);

        //error empty
        errorDebit = new ElementInLineErrors(autoPayCreditDebitDropParent);
        errorList = new ArrayList<>();
        errorDebit.assertInLineErrors(inLineError, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify debit account inline Error");

    }

    @Override
    public void clickOnPaymentOptionSelectAndVerify() throws Exception {
        common.selectValidateMenuAndClickOnOptionText(autoPayCreditOptionsDrop, LocaleWeb.AutoPayCreditCard.acctDropDownChooseMinimum, AutomationData.WAIT_TIME_3S);
        common.selectMenuAndClickOnOption(autoPayCreditOptionsDrop, 0, LocaleWeb.AutoPayCreditCard.acctDropDownChooseAPayment, AutomationData.WAIT_TIME_3S);

        ElementInLineErrors errorPayments = new ElementInLineErrors(autoPayCreditOptionsDropParent);
        List<String> errorList = new ArrayList<>();
        errorList.add(LocaleWeb.AutoPayCreditCard.errorPaymentsOption);
        errorPayments.assertInLineErrors(inLineError, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify payments  inline Error");

        common.selectValidateMenuAndClickOnOptionText(autoPayCreditOptionsDrop, LocaleWeb.AutoPayCreditCard.acctDropDownChooseFull, AutomationData.WAIT_TIME_3S);

        // verify error empty
        errorPayments = new ElementInLineErrors(autoPayCreditOptionsDropParent);
        errorList = new ArrayList<>();
        errorPayments.assertInLineErrors(inLineError, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify payments  inline Error");
    }

    @Override
    public void clickOnAutoPayDebitToolTipAndVerify() throws Exception {
        WebElement autoPayTooltip = modal.getElementFromModal(autoPayToolTip, AutomationData.WAIT_TIME_3S);
        autoPayTooltip.click();

        WebElement header = findElementByAndTime(autoPayToolTipHeader, AutomationData.WAIT_TIME_3S);
        assertEquals(header.getAttribute("innerText").replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "")
                , LocaleWeb.AutoPayCreditCard.autoPayTooltipHeader.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));

        WebElement body = findElementByAndTime(autoPayToolTipBody, AutomationData.WAIT_TIME_3S);
        assertEquals(body.getAttribute("innerText").replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "")
                , LocaleWeb.AutoPayCreditCard.autoPayTooltipBody.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));

        WebElement closeBtn = findElementByAndTime(autoPayToolTipCloseBtn, AutomationData.WAIT_TIME_3S);
        closeBtn.click();

    }

    @Override
    public void clickOnTCAndVerifyLink() throws Exception {
        String winHandleBefore = getDriver().getWindowHandle();
        WebElement terms = modal.getElementFromModal(autoPayTCCheckBoxLabel, AutomationData.WAIT_TIME_10S);
        assertEquals(terms.getAttribute("innerText").replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "").replaceAll("Opensinanewtab", "")
                , LocaleWeb.AutoPayCreditCard.TCLabel.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
        WebElement checkBoxLink = modal.getElementFromModal(autoPayTCCheckBoxLink, AutomationData.WAIT_TIME_3S);
        checkBoxLink.click();
        TermsAndConditions tcPage = new TermsAndConditions(winHandleBefore, LocaleWeb.AutoPayCreditCard.tcPageTitleTxt);
        tcPage.validateTCPage();
    }

    @Override
    public void selectMandatoryFields() throws Exception {
        String debitAccount = AutomationData.getChequingAccount();
        debitAccount = String.format("%s %s-%s", debitAccount.substring(0, 4), debitAccount.substring(5, 9), debitAccount.substring(9, 12));
        ElementInLineErrors errorDebit = new ElementInLineErrors(autoPayCreditDebitDropParent);
        errorDebit.selectOptionByPartialText(autoPayCreditDebitDrop, debitAccount);
        common.selectValidateMenuAndClickOnOptionText(autoPayCreditOptionsDrop, LocaleWeb.AutoPayCreditCard.acctDropDownChooseFull, AutomationData.WAIT_TIME_3S);

        // save selection for future usage
        setPaymentInfoSelection(common.getSelectedDropDownValue(autoPayCreditOptionsDrop, AutomationData.WAIT_TIME_1S));
        setDebitAcctSelection(common.getSelectedDropDownValue(autoPayCreditDebitDrop, AutomationData.WAIT_TIME_1S));
    }

    @Override
    public void verifyPageVerifyRequestDetails() throws Exception {
        String modalTitle = modal.getModalTileOrBodyText(autoPayCreditCardTitle, AutomationData.WAIT_TIME_20S);
        assertEquals(modalTitle, LocaleWeb.AutoPayCreditCard.headerOnAutoPayModalTxt, "Verify Credit Card AutoPay Bill Title text");

        WebElement step = modal.getElementFromModal(step2, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step, LocaleWeb.AutoPayCreditCard.stepName2Label, true);
    }


    @Override
    public void clickContinueButton() throws Exception {
        WebElement buttonContinue = modal.getElementFromModal(modalPrimaryBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(buttonContinue, LocaleWeb.AutoPayCreditCard.continueBtnTxt, true);
        buttonContinue.click();
    }

    @Override
    public void checkInlineErrorsForAutoPay() throws Exception {

        ElementInLineErrors errorDebit = new ElementInLineErrors(autoPayCreditDebitDropParent);
        List<String> errorListDebit = new ArrayList<>();
        errorListDebit.add(LocaleWeb.AutoPayCreditCard.errorDebitAccount);
        errorDebit.assertInLineErrors(inLineError, 1, errorListDebit, AutomationData.WAIT_TIME_3S,
                "Debit account inline Error doesn't match");

        ElementInLineErrors errorPayments = new ElementInLineErrors(autoPayCreditOptionsDropParent);
        List<String> errorListPayments = new ArrayList<>();
        errorListPayments.add(LocaleWeb.AutoPayCreditCard.errorPaymentsOption);
        errorPayments.assertInLineErrors(inLineError, 1, errorListPayments, AutomationData.WAIT_TIME_3S,
                "Payments inline Error doesn't match");

//        ElementInLineErrors errorCheckBox = new ElementInLineErrors(autoPayCreditCheckBoxParent);
//        List<String> errorListCheckBox = new ArrayList<>();
//        errorListCheckBox.add(LocaleWeb.AutoPayCreditCard.errorCheckBox);
//        errorCheckBox.assertInLineErrors(inLineError, 1, errorListCheckBox, AutomationData.WAIT_TIME_3S,
//                "CheckBox inline Error doesn't match");
    }

    @Override
    public void enterAndVerifyFieldsForOtherBank() throws Exception {
        String bankTransit = "55555";
        String bankNumber = "333";
        String bankAccount = "12345";

        common.selectValidateMenuAndClickOnOptionText(autoPayCreditDebitDrop, LocaleWeb.AutoPayCreditCard.acctDropDownOtherBank,
                AutomationData.WAIT_TIME_3S);

        setDebitAcctSelection(common.getSelectedDropDownValue(autoPayCreditDebitDrop, AutomationData.WAIT_TIME_1S));

        scrollToElement(modalPrimaryBtn);
        WebElement buttonContinue = modal.getElementFromModal(modalPrimaryBtn, AutomationData.WAIT_TIME_3S);
        buttonContinue.click();

        // check InLine Errors for empty fields
        ElementInLineErrors errorTransit = new ElementInLineErrors(otherBankInput);
        List<String> errorListTransit = new ArrayList<>();
        errorListTransit.add(LocaleWeb.AutoPayCreditCard.otherBankEmptyError);
        errorTransit.assertInLineErrors(inLineError, 1, errorListTransit, AutomationData.WAIT_TIME_10S,
                "Other bank transit inline Error doesn't match");

        ElementInLineErrors errorFinancial = new ElementInLineErrors(otherBankNumberInput);
        List<String> errorListFinancial = new ArrayList<>();
        errorListFinancial.add(LocaleWeb.AutoPayCreditCard.otherBankNumberEmptyError);
        errorFinancial.assertInLineErrors(inLineError, 1, errorListFinancial, AutomationData.WAIT_TIME_10S,
                "Other bank number inline Error doesn't match");

        ElementInLineErrors errorAccount = new ElementInLineErrors(otherBankAcctInput);
        List<String> errorListAccount = new ArrayList<>();
        errorListAccount.add(LocaleWeb.AutoPayCreditCard.otherBankAcctEmptyError);
        errorAccount.assertInLineErrors(inLineError, 1, errorListAccount, AutomationData.WAIT_TIME_10S,
                "Other bank account inline Error doesn't match");


        // happy Path with check InLine Errors for partial fields
        //assert which acct label
        WebElement bankLabel = modal.getElementFromModal(acctLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(bankLabel, LocaleWeb.AutoPayCreditCard.acctToPayLabel, true);

        //assert branch transit label
        WebElement branchTransitLabel = modal.getElementFromModal(otherBankLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(branchTransitLabel, LocaleWeb.AutoPayCreditCard.otherBankLabel, true);

        WebElement bankInput = modal.getElementFromModal(otherBankInputEditable, AutomationData.WAIT_TIME_3S);
        bankInput.sendKeys("2");
        ElementInLineErrors errorNotEmptyBank = new ElementInLineErrors(otherBankInput);
        List<String> errorNotEmptyListBank = new ArrayList<>();
        errorNotEmptyListBank.add(LocaleWeb.AutoPayCreditCard.otherBankNotEmptyError);
        errorNotEmptyBank.assertInLineErrors(inLineError, 1, errorNotEmptyListBank, AutomationData.WAIT_TIME_3S,
                "Other bank transit inline Error doesn't match");

        bankInput.clear();
        bankInput.sendKeys(bankTransit); // no errors
        setBranchTransitSelection(bankTransit);

        WebElement branchNumberLabel = modal.getElementFromModal(otherBankNumberLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(branchNumberLabel, LocaleWeb.AutoPayCreditCard.otherBankNumberLabel, true);
        WebElement otherBankNumberInput = modal.getElementFromModal(otherBankNumberInputEditable, AutomationData.WAIT_TIME_3S);
        otherBankNumberInput.sendKeys("2");
        ElementInLineErrors errorNotEmptyBankNumber = new ElementInLineErrors(AutoPayCreditCardBillBase.otherBankNumberInput);
        List<String> errorNotEmptyListBankNumber = new ArrayList<>();
        errorNotEmptyListBankNumber.add(LocaleWeb.AutoPayCreditCard.otherBankNumberNotEmptyError);
        errorNotEmptyBankNumber.assertInLineErrors(inLineError, 1, errorNotEmptyListBankNumber, AutomationData.WAIT_TIME_3S,
                "Other bank bank number inline Error doesn't match");

        otherBankNumberInput.clear();
        otherBankNumberInput.sendKeys(bankNumber); // no errors
        setOtherBankSelection(bankNumber);

        WebElement branchAcctLabel = modal.getElementFromModal(otherBankAccountLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(branchAcctLabel, LocaleWeb.AutoPayCreditCard.otherBankAcctLabel, true);
        WebElement otherBankAcctInput = modal.getElementFromModal(otherBankAcctInputEditable, AutomationData.WAIT_TIME_3S);

        otherBankAcctInput.sendKeys(bankAccount);
        setAcctNumberSelection(bankAccount);

        WebElement howMuchLabel = modal.getElementFromModal(amountLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(howMuchLabel, LocaleWeb.AutoPayCreditCard.howMuchLabel, true);
        // choose minimum payment
        common.selectValidateMenuAndClickOnOptionText(autoPayCreditOptionsDrop, LocaleWeb.AutoPayCreditCard.acctDropDownChooseMinimum, AutomationData.WAIT_TIME_3S);
        setPaymentInfoSelection(common.getSelectedDropDownValue(autoPayCreditOptionsDrop, AutomationData.WAIT_TIME_1S));

    }

    @Override
    public void validateOtherBankFieldsNoError() throws Exception {
        // check InLine Errors
        ElementInLineErrors errorTransit = new ElementInLineErrors(otherBankInput);
        List<String> errorListTransit = new ArrayList<>();
        errorTransit.assertInLineErrors(inLineError, 0, errorListTransit, AutomationData.WAIT_TIME_10S,
                "Other bank transit Empty inline Error doesn't match");

        ElementInLineErrors errorFinancial = new ElementInLineErrors(otherBankNumberInput);
        List<String> errorListFinancial = new ArrayList<>();
        errorFinancial.assertInLineErrors(inLineError, 0, errorListFinancial, AutomationData.WAIT_TIME_10S,
                "Other bank number Empty inline Error doesn't match");

        ElementInLineErrors errorAccount = new ElementInLineErrors(otherBankAcctInput);
        List<String> errorListAccount = new ArrayList<>();
        errorAccount.assertInLineErrors(inLineError, 0, errorListAccount, AutomationData.WAIT_TIME_10S,
                "Other bank account Empty inline Error doesn't match");

    }

    @Override
    public void validateReviewPageBMOAccount() throws Exception {
        String modalTitle = modal.getModalTileOrBodyText(autoPayCreditCardTitle, AutomationData.WAIT_TIME_20S);
        assertEquals(LocaleWeb.AutoPayCreditCard.headerOnAutoPayModalTxt, modalTitle, "Credit Card AutoPay Bill Title text doesn't match");

        WebElement step = modal.getElementFromModal(step2, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step, LocaleWeb.AutoPayCreditCard.stepName2Label, true);

        WebElement stepName = modal.getElementFromModal(stepNameBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(stepName, LocaleWeb.AutoPayCreditCard.stepName2, true);

        WebElement acctLabel = modal.getElementFromModal(step2PaymentAccountLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(acctLabel, LocaleWeb.AutoPayCreditCard.page2PaymentAccountTxt, true);

        WebElement acct = modal.getElementFromModal(step2PaymentAccountBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(acct, getDebitAcctSelection(), true);

        WebElement paymentsLabel = modal.getElementFromModal(step2PaymentOptionsLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(paymentsLabel, LocaleWeb.AutoPayCreditCard.howMuchLabel, true);

        WebElement paymentsOption = modal.getElementFromModal(step2PaymentOptionsBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(paymentsOption, getPaymentInfoSelection(), true);

        WebElement exitButton = modal.getElementFromModal(step2ExitButtonBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(exitButton, LocaleWeb.AutoPayCreditCard.step2ExitBtnTxt, true);

        WebElement editButton = modal.getElementFromModal(editBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(editButton, LocaleWeb.AutoPayCreditCard.step2EditBtnTxt, true);

    }

    @Override
    public void validateConfirmationPageBMOAccount() throws Exception {
        String modalTitle = modal.getModalTileOrBodyText(autoPayCreditCardTitle, AutomationData.WAIT_TIME_20S);
        assertEquals(modalTitle, LocaleWeb.AutoPayCreditCard.headerOnAutoPayModalTxt, "Credit Card AutoPay Bill Title text dosn't match");

        WebElement step = modal.getElementFromModal(step3, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step, LocaleWeb.AutoPayCreditCard.stepName3Label, true);

        WebElement stepName = modal.getElementFromModal(stepNameBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(stepName, LocaleWeb.AutoPayCreditCard.stepName3, true);

        WebElement headerSuccess = modal.getElementFromModal(step3ConfSuccessHeaderBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccess, LocaleWeb.AutoPayCreditCard.confirmationSuccessHeader, true);

        WebElement headerPrint = modal.getElementFromModal(step3ConfSuccessPrintBtnBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerPrint, LocaleWeb.AutoPayCreditCard.printBtnTxt, true);

        WebElement headerSuccessSubtitle = modal.getElementFromModal(step3ConfSuccessHeaderSubtitleBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessSubtitle, LocaleWeb.AutoPayCreditCard.confirmationBodyFullTxt, true);

        //reference
        WebElement headerSuccessRefLabel = modal.getElementFromModal(step3ConfSuccessReferenceLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessRefLabel, LocaleWeb.AutoPayCreditCard.referenceNumberLabel, true);
        WebElement headerSuccessRefNumber = modal.getElementFromModal(step3ConfSuccessReferenceNumberBy, AutomationData.WAIT_TIME_3S);
        Integer refNumber = Integer.parseInt(headerSuccessRefNumber.getAttribute("innerText"));
        assertTrue(refNumber instanceof Integer, "Step3 header success Reference number does not match");

        // automatic details
        WebElement headerSuccessAutomaticTxt = modal.getElementFromModal(step3ConfAutomaticPaymentsLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessAutomaticTxt, LocaleWeb.AutoPayCreditCard.confirmationAutomaticLabelTXT, true);

        //acct
        WebElement headerSuccessAcctNumberTxt = modal.getElementFromModal(step3ConfPaymentAccountLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessAcctNumberTxt, LocaleWeb.AutoPayCreditCard.confirmationAcctNumberLabel, true);

        WebElement headerSuccessAcctNumber = modal.getElementFromModal(step3ConfPaymentAccountBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessAcctNumber, getDebitAcctSelection(), true);

        // payments selection
        WebElement headerSuccessPaymentSelectionTxt = modal.getElementFromModal(step3ConfSuccessPaymentSelectionLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessPaymentSelectionTxt, LocaleWeb.AutoPayCreditCard.confirmationPaymentSelectionLabel, true);

        WebElement headerSuccessPaymentSelection = modal.getElementFromModal(step3ConfSuccessPaymentSelectionBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessPaymentSelection, getPaymentInfoSelection(), true);

        // conf body text
        WebElement headerSuccessBody = modal.getElementFromModal(step3ConfSuccessBodyBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessBody, LocaleWeb.AutoPayCreditCard.confirmationBody2Txt, true);

    }

    @Override
    public void clickOnGotItButton() throws Exception {
        WebElement buttonGotIt = modal.getElementFromModal(modalPrimaryBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(buttonGotIt, LocaleWeb.AutoPayCreditCard.gotItBtnTxt, true);
        buttonGotIt.click();
    }


    @Override
    public void validateReviewPageOtherBankAccount() throws Exception {
        String modalTitle = modal.getModalTileOrBodyText(autoPayCreditCardTitle, AutomationData.WAIT_TIME_20S);
        assertEquals(modalTitle, LocaleWeb.AutoPayCreditCard.headerOnAutoPayModalTxt, "Credit Card AutoPay Bill Title text dosn't match");

        WebElement step = modal.getElementFromModal(step2, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step, LocaleWeb.AutoPayCreditCard.stepName2Label, true);

        WebElement stepName = modal.getElementFromModal(stepNameBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(stepName, LocaleWeb.AutoPayCreditCard.stepName2, true);

        //which account selection
        WebElement acctSelectionLabel = modal.getElementFromModal(step2PaymentAccountLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(acctSelectionLabel, LocaleWeb.AutoPayCreditCard.page2PaymentAccountTxt, true);

        WebElement acctSelection = modal.getElementFromModal(step2PaymentAccountBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(acctSelection, getDebitAcctSelection(), true);

        // transit
        WebElement transitLabel = modal.getElementFromModal(step2OtherBankTransitLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(transitLabel, LocaleWeb.AutoPayCreditCard.otherBankLabel, true);

        WebElement transitNumber = modal.getElementFromModal(step2OtherBankTransitNumberBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(transitNumber, getBranchTransitSelection(), true);

        // financial institution
        WebElement bankNumberLabel = modal.getElementFromModal(step2OtherBankNumberLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(bankNumberLabel, LocaleWeb.AutoPayCreditCard.otherBankNumberLabel, true);
        assertEquals(bankNumberLabel.getAttribute("innerText"), LocaleWeb.AutoPayCreditCard.otherBankNumberLabel, "Bank Number label does not match");

        WebElement bankNumber = modal.getElementFromModal(step2OtherBankNumberNumberBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(bankNumber, getOtherBankSelection(), true);

        //acct
        WebElement acctLabel = modal.getElementFromModal(step2OtherAccountLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(acctLabel, LocaleWeb.AutoPayCreditCard.otherBankAcctLabel, true);

        WebElement acct = modal.getElementFromModal(step2OtherAccountBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(acct, getAcctNumberSelection(), true);

        //payments
        WebElement paymentsLabel = modal.getElementFromModal(step2PaymentOptionsLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(paymentsLabel, LocaleWeb.AutoPayCreditCard.howMuchLabel, true);

        WebElement paymentsOption = modal.getElementFromModal(step2PaymentOptionsBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(paymentsOption, getPaymentInfoSelection(), true);

        WebElement editButton = modal.getElementFromModal(editBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(editButton, LocaleWeb.AutoPayCreditCard.step2EditBtnTxt, true);

        WebElement exitButton = modal.getElementFromModal(step2ExitButtonBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(exitButton, LocaleWeb.AutoPayCreditCard.step2ExitBtnTxt, true);

    }

    @Override
    public void validateConfirmationPageOtherBankAccount() throws Exception {
        String modalTitle = modal.getModalTileOrBodyText(autoPayCreditCardTitle, AutomationData.WAIT_TIME_20S);
        assertEquals(modalTitle, LocaleWeb.AutoPayCreditCard.headerOnAutoPayModalTxt
                , "Credit Card AutoPay Bill Title text doesn't match");

        // header - steps
        WebElement step = modal.getElementFromModal(step3, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step, LocaleWeb.AutoPayCreditCard.stepName3Label, true);

        WebElement stepName = modal.getElementFromModal(stepNameBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(stepName, LocaleWeb.AutoPayCreditCard.stepName3, true);

        //print
        WebElement headerPrint = modal.getElementFromModal(step3ConfSuccessPrintBtnBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerPrint, LocaleWeb.AutoPayCreditCard.printBtnTxt, true);

        WebElement headerSuccess = modal.getElementFromModal(step3ConfSuccessHeaderBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccess, LocaleWeb.AutoPayCreditCard.confirmationSuccessHeader, true);

        WebElement headerSuccessSubtitle = modal.getElementFromModal(step3ConfSuccessHeaderSubtitleBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessSubtitle, LocaleWeb.AutoPayCreditCard.confirmationBodyMinimumTxt, true);

        WebElement headerSuccessRefLabel = modal.getElementFromModal(step3ConfSuccessReferenceLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessRefLabel, LocaleWeb.AutoPayCreditCard.referenceNumberLabel, true);

        WebElement headerSuccessRefNumber = modal.getElementFromModal(step3ConfSuccessReferenceNumberBy, AutomationData.WAIT_TIME_3S);
        Integer refNumber = Integer.parseInt(headerSuccessRefNumber.getAttribute("innerText"));
        assertTrue(refNumber instanceof Integer, "Step3 header success Reference number does not match");

        // payment account
        WebElement headerSuccessAcctNumberTxt = modal.getElementFromModal(step3ConfPaymentAccountLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessAcctNumberTxt, LocaleWeb.AutoPayCreditCard.confirmationAcctNumberLabel, true);

        WebElement headerSuccessAcctNumber = modal.getElementFromModal(step3ConfPaymentAccountBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessAcctNumber, getDebitAcctSelection(), true);

        // bank number
        WebElement bankNumberTxt = modal.getElementFromModal(step3ConfSuccessBankNumberLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(bankNumberTxt, LocaleWeb.AutoPayCreditCard.step3ConfBankNumberSuccessTxt, true);

        WebElement bankNumber = modal.getElementFromModal(step3ConfSuccessBankNumberBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(bankNumber, getOtherBankSelection(), true);

        //transit
        WebElement transitTxt = modal.getElementFromModal(step3ConfSuccessTransitByLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(transitTxt, LocaleWeb.AutoPayCreditCard.step3ConfTransitSuccessTxt, true);

        WebElement transit = modal.getElementFromModal(step3ConfSuccessTransitBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(transit, getBranchTransitSelection(), true);

        // acct number
        WebElement headerSuccessPaymentAccountTxt = modal.getElementFromModal(step3ConfSuccessAcctLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessPaymentAccountTxt, LocaleWeb.AutoPayCreditCard.step3ConfAccountSuccessTxt, true);

        WebElement headerSuccessPaymentAccount = modal.getElementFromModal(step3ConfSuccessAcctNumberBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessPaymentAccount, getAcctNumberSelection(), true);

        // success message
        WebElement headerSuccessBody = modal.getElementFromModal(step3ConfSuccessBodyBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(headerSuccessBody, LocaleWeb.AutoPayCreditCard.confirmationBody2Txt, true);


    }

    @Override
    public void clickOnCardNoLinkage() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String autoPayCard = AutomationData.getDataFromExcel("actSummary", "linkedCardToSelect");
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(autoPayCard));
    }

    @Override
    public void clickOnWhichAcctToPayDropDown() throws Exception {
        List<String> selectableOptions = new ArrayList<>();
        List<String> expectedSelectableOptions = Arrays.asList(new String[]{LocaleWeb.AutoPayCreditCard.acctDropDownChooseAcct,
                LocaleWeb.AutoPayCreditCard.acctDropDownOtherBank});

        WebElement myDropDown = modal.getElementFromModal(autoPayCreditDebitDrop, AutomationData.WAIT_TIME_3S);
        Select selectMenu = new Select(myDropDown);
        List<WebElement> op = selectMenu.getOptions();
        op.forEach(option -> selectableOptions.add(option.getAttribute("innerText")));

        assertEquals(selectableOptions.size(), expectedSelectableOptions.size(), "check size on drop down list for account used to pay");
        assertEquals(selectableOptions, expectedSelectableOptions, "check options on drop down list for account used to pay");
    }

    @Override
    public void clickOnIAgreeButton() throws Exception {
        WebElement buttonContinue = modal.getElementFromModal(modalPrimaryBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(buttonContinue, LocaleWeb.AutoPayCreditCard.iAgreeBtnTxt, true);
        buttonContinue.click();
    }
}
