package com.quantum.steps.ui.accountDetailOptions.balanceTransfer;

import com.quantum.interfaces.BalanceTransferInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.BalanceTransferTransaction;
import com.quantum.steps.ui.globals.freddy.AmountValidator;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;

import static org.testng.Assert.*;

public abstract class BalanceTransferBase extends PageObject_Base implements BalanceTransferInterface {
    private static final String balanceTransferTakeoverByPath = "//app-balance-transfer//fdc-takeover//div[@role='dialog']";
    private Takeover takeover = new Takeover(By.xpath(balanceTransferTakeoverByPath), 3);
    public static By balanceTransferStepperBar = By.xpath("//*[starts-with(@id,'step-label')]");
    public static By balanceTransferStepperProgressBar = By.xpath("//*[starts-with(@id,'step-name')]");
    private static BigDecimal minAmount = new BigDecimal("0.01");
    private static BigDecimal maxAmount = new BigDecimal("20000.00");

    private String formCardNumber = "123456789123456789";
    private int minBalanceTransferCount = 1;
    private int maxBalanceTransferCount = 3;
    private int maxAmountLength = 20;
    private int maxCardLength = 16;

    private static By balanceTransferContainerBy = By.xpath(balanceTransferTakeoverByPath);
    private static By balanceTransferQuickLinkContainerID =
            By.xpath("//app-credit-card-account-overview//*[contains(@id,'account-details-transfer-balance-link')]");
    private static By balanceTransferQuickLinkXpath =
            By.xpath("//app-credit-card-account-overview//*[contains(@id,'account-details-transfer-balance-text')]");

    //Step 1 related locators start
    private static By balanceTransferCardTitleID =
            By.xpath("//app-manage-account-hub//*[contains(@id,'account-options-transfer-balance-card-heading')]");
private static By balanceTransferCardLinkXpath =
        By.xpath("//app-badge-card[contains(@id,'transfer-balance-card')]//button");

    private static By explanatoryTextLabelID =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-explanation')]",
                    balanceTransferTakeoverByPath));
    private static By availableCreditHeaderLabelID =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-header')]",
                    balanceTransferTakeoverByPath));
    private static By availableCreditLabelID =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-main')]",
                    balanceTransferTakeoverByPath));
    private static By availableCreditAmountLabelID =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-amount')]",
                    balanceTransferTakeoverByPath));
    private static By availableCreditExplanatoryTextLabelID =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-credit-explanation')]",
                    balanceTransferTakeoverByPath));

    private static String balanceTransferCardContainerDynamicLocator = "//div";

    private static String balanceTransferHeaderLabelFirstDynamicID = "balance-transfer-form-%s-header-first";
    private static String balanceTransferHeaderLabelOtherDynamicID = "balance-transfer-form-%s-header-other";

    private static String financialInstitutionLabelDynamicLocator = "//fdc-dropdown//label[contains(@class, 'form-field__label')]";
    private static String financialInstitutionDropdownDynamicLocator = "//fdc-dropdown//select";
    private static String financialInstitutionDropdownValidationLabelDynamicLocator = "//fdc-dropdown//span[contains(@id,'inline-error')]";

    private static String accountNumberLabelDynamicLocator = "//fdc-input//label[contains(@class, 'form-field__label')]";
    private static String accountNumberInputDynamicLocator = "//fdc-input//input";
    private static String accountNumberInputValidationLabelDynamicLocator = "//fdc-input//fdc-inline-error/span";

    private static String amountLabelDynamicLocator = "//fdc-currency-input//label[contains(@class, 'form-field__label')]";
    private static String amountInputDynamicLocator = "//fdc-currency-input//div[not(@hidden) and @class='input-container']//input";
    private static String amountInputValidationLabelDynamicLocator = "//fdc-currency-input//span[contains(@id,'inline-error')]";

    //TODO: Cross check the id seems not correct
    private static String additionalBalanceTransferDeleteLinkContainerDynamicID = "balance-transfer-form-%s-delete";
    private static String additionalBalanceTransferDeleteLinkDynamicID = "balance-transfer-form-%s-delete";

    private static By additionalBalanceTransferLinkContainerID =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-link')]",
                    balanceTransferTakeoverByPath));
    private static By additionalBalanceTransferLinkXpath =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-link')]//a",
                    balanceTransferTakeoverByPath));

    private static By tncHeader =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-tc-header')]",
                    balanceTransferTakeoverByPath));
    private static By tncBody =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-tc-body')]",
                    balanceTransferTakeoverByPath));
    private static By impInfoHeader =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-imp-ins-header')]",
                    balanceTransferTakeoverByPath));
    private static By impInfoBody =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-imp-ins-body')]",
                    balanceTransferTakeoverByPath));

    //Step 1 related locators end

    //Step 2 related locators start

    private static String step2FIAccountNumberLabelDynamicID = "balance-transfer-step-2-account-number-label-%s";
    private static String step2BalanceTransferAccountNameLabelDynamicID = "balance-transfer-step-2-account-name-%s";
    private static String step2BalanceTransferAccountNumberDynamicID = "balance-transfer-step-2-account-number-%s";
    private static String step2BalanceTransferLabelDynamicID = "balance-transfer-step-2-transfer-amount-%s";
    private static String step2BalanceTransferAmountLabelDynamicID = "balance-transfer-step-2-transfer-detail-%s";

    private static By step2BalanceTransferTotalTitleBy = By.xpath(String.format("%s//*[contains(@id,'balance-transfer-step-2-total-balance-title')]", balanceTransferTakeoverByPath));
    private static By step2BalanceTransferTotalAmountBy = By.xpath(String.format("%s//*[contains(@id,'balance-transfer-step-2-total-amount')]", balanceTransferTakeoverByPath));

    //Step 2 related locators end

    //Step 3 related locators start

    private static By step3PrintButtonBy =
            By.xpath(String.format("%s//*[contains(@id,'balance-transfer-print-button')]",
                    balanceTransferTakeoverByPath));
    private static By step3ConfirmationSuccessHeaderBy =
            By.xpath(String.format("%s//*[contains(@id,'balance-transfer-success-header')]",
                    balanceTransferTakeoverByPath));
    private static By step3ConfirmationSuccessBody1By =
            By.xpath(String.format("%s//*[contains(@id,'balance-transfer-success-body1')]",
                    balanceTransferTakeoverByPath));
    private static By step3ConfirmationSuccessDetailsBy =
            By.xpath(String.format("%s//*[contains(@id,'balance-transfer-success-details')]",
                    balanceTransferTakeoverByPath));
    private static String step3BalanceTransferDynamicID = "balance-transfer-success-entry-%s";
    private static By step3ConfirmationSuccessBody2By =
            By.xpath(String.format("%s//*[contains(@id,'balance-transfer-success-body2')]",
                    balanceTransferTakeoverByPath));
    private static By step3ReferenceNumberLabelBy =
            By.xpath(String.format("%s//*[contains(@id,'balance-transfer-success-reference')]",
                    balanceTransferTakeoverByPath));

    //Step 3 related locators end

    private static By bannerErrorIconBy =
            By.xpath(String.format("%s//*[@type='danger']//span[contains(@class, 'notification-icon')]",
                    balanceTransferTakeoverByPath));
    private static By bannerErrorTitleBy =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-banner-header')]",
                    balanceTransferTakeoverByPath));
    private static By bannerErrorMessageBy =
            By.xpath(String.format("%s//*[contains(@id,'cc-balance-transfer-step1-banner-body')]",
                    balanceTransferTakeoverByPath));

    @Override
    public void verifyQuickLink() throws Exception {
        waitForElementToLoadBy(balanceTransferQuickLinkXpath, false, AutomationData.WAIT_TIME_20S);
        verifyInnerText(balanceTransferQuickLinkXpath, LocaleWeb.OverviewPage.balanceTransferQuickLink, false);

        common.scrollAndClickElement(balanceTransferQuickLinkXpath);

        verifyTakeoverOpened();
    }

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.BalanceTransfer.header);
        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                BalanceTransferBase.balanceTransferStepperProgressBar,
                new String[]{
                        LocaleWeb.TakeoverThreeSteps.stepOneProgressBarTitle,
                        LocaleWeb.BalanceTransfer.step2ProgressBarTitle,
                        LocaleWeb.TakeoverThreeSteps.stepThreeProgressBarTitle
                });
        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep, balanceTransferStepperBar, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(currentStep, GlobalsWeb.stepperProgressBarIndicatorsBy);
        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep, GlobalsWeb.takeoverExitButtonBy, LocaleWeb.TakeoverThreeSteps.exitButtonText);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                GlobalsWeb.takeoverPrimaryButtonBy,
                LocaleWeb.TakeoverThreeSteps.continueButtonText,
                LocaleWeb.BalanceTransfer.step2RequestBalanceTransferButtonText,
                LocaleWeb.BalanceTransfer.closeButtonText);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Reference Number is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy);
    }

    @Override
    public void userIsOnTakeoverStepX(int currentStep) throws Exception {
        takeover.verifyStepTextOnStepX(currentStep, BalanceTransferBase.balanceTransferStepperBar, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void clickOnTakeoverPrimaryButton() throws Exception {
        takeover.clickOnPrimaryButton();
    }

    @Override
    public void clickOnTakeoverExitButton() throws Exception {
        takeover.clickOnExitButton();
    }

    @Override
    public void clickOnTakeoverEditButton() throws Exception {
        takeover.clickOnEditButton();
    }

    @Override
    public void verifyConfirmCancellationComponents() throws Exception {
        takeover.verifyConfirmCancellationHeader(
                GlobalsWeb.takeoverConfirmCancellationHeaderBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeover.verifyConfirmCancellationInstructions(
                GlobalsWeb.takeoverConfirmCancellationInstructionsBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeover.verifyConfirmCancellationLeaveButton(
                GlobalsWeb.takeoverConfirmCancellationLeaveButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeover.verifyConfirmCancellationStayButton(
                GlobalsWeb.takeoverConfirmCancellationStayButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    @Override
    public void clickOnTakeoverStayButton() throws Exception {
        takeover.clickOnStayButton();
    }

    @Override
    public void clickOnTakeoverLeaveButton() throws Exception {
        takeover.clickOnLeaveButton();
    }

    @Override
    public void clickOnBalanceTransferCard() throws Exception {
        Logger.logStep("Click on Balance Transfer Card");

        waitForElementToLoadBy(balanceTransferCardLinkXpath, false, AutomationData.WAIT_TIME_20S);
        scrollToElement(balanceTransferCardLinkXpath);

        common.scrollAndClickElement(balanceTransferCardLinkXpath);
    }

    @Override
    public void verifyTakeoverOpened() throws Exception {
        assertTrue(takeover.isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
    }

    @Override
    public void verifyTakeoverNotOpened() throws Exception {
        takeover.exitInAnyCase();
    }

    @Override
    public void verifyBalanceTransferFormComponents() throws Exception {
        verifyBalanceTransferFormComponentsBasedOnInput();
    }

    @Override
    public void clickOnTransferAnotherBalanceLink(int balanceTransferCount) throws Exception {
        for (int i = 0; i < balanceTransferCount; i++) {
            balanceTransferTransaction.getBalanceTransferData().setBalanceTransferCardCount(balanceTransferCount);
            common.scrollAndClickElement(additionalBalanceTransferLinkXpath);
        }
    }

    @Override
    public void enterValidDataToBalanceTransferForm() throws Exception {
        setBalanceTransferList();
        setBalanceTransferFormData();
    }

    @Override
    public void initiateXNumberOfBalanceTransfer(int balanceTransferCount) throws Exception {
        balanceTransferTransaction.setBalanceTransferData(
                new BalanceTransferTransaction.BalanceTransferData() {
                    {
                        setAvailableAmountToTransfer(common.getAmountToIntByFormat(getLabelText(availableCreditAmountLabelID)));
                        setBalanceTransferCardCount(balanceTransferCount);
                        setListOfBalanceTransfer(new ArrayList<>());
                    }
                }
        );

        for (int i = 1; i < balanceTransferCount; i++) {
            common.scrollAndClickElement(additionalBalanceTransferLinkXpath);
        }
    }

    @Override
    public void verifyBalanceTransferDetails() throws Exception {
        for (int i = 0; i < balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); i++) {
            switch (i) {
                case 1:
                    takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.step2BalanceTransferHeader2, false);
                    break;
                case 2:
                    takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.step2BalanceTransferHeader3, false);
                    break;
                default:
                    if (balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount() > 1)
                        takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.step2BalanceTransferHeader, false);
                    break;
            }

            verifyElementText(getDynamicLocatorByID(step2FIAccountNumberLabelDynamicID, i, balanceTransferContainerBy),
                    LocaleWeb.BalanceTransfer.step2FIAccountNumberLabel);
            verifyElementText(getDynamicLocatorByID(step2BalanceTransferAccountNameLabelDynamicID, i, balanceTransferContainerBy),
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getFiName());
            verifyElementText(getDynamicLocatorByID(step2BalanceTransferAccountNumberDynamicID, i, balanceTransferContainerBy),
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAccountNumber());
            verifyElementText(getDynamicLocatorByID(step2BalanceTransferLabelDynamicID, i, balanceTransferContainerBy),
                    LocaleWeb.BalanceTransfer.step2BalanceTransferAmountLabel);
            verifyElementText(getDynamicLocatorByID(step2BalanceTransferAmountLabelDynamicID, i, balanceTransferContainerBy),
                    common.getCurrencyFormat(balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAmount()));
        }

        if (balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount() > 1) {
            verifyElementText(step2BalanceTransferTotalTitleBy, LocaleWeb.BalanceTransfer.step2TotalBalanceTransferAmount);
            verifyElementText(step2BalanceTransferTotalAmountBy, common.getCurrencyFormat(balanceTransferTransaction.getBalanceTransferData().getTotalAmountTransferRequested()));
        }
    }

    @Override
    public void verifyConfirmationDetails() throws Exception {
        // Validate success header
        verifyElementText(step3ConfirmationSuccessHeaderBy, LocaleWeb.BalanceTransfer.step3BalanceTransferSuccessHeader);

        String confirmationSuccessBody = getLabelText(step3ConfirmationSuccessBody1By);
        String expectedSuccessBody1 = String.format(LocaleWeb.BalanceTransfer.step3BalanceTransferSuccessMessage,
                common.getCurrencyFormat(balanceTransferTransaction.getBalanceTransferData().getTotalAmountTransferRequested()));
        assertEquals(confirmationSuccessBody, expectedSuccessBody1,
                String.format("Actual Text '%s' does not contain expected Text '%s'", confirmationSuccessBody, expectedSuccessBody1));

        for (int i = 0; i < balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); i++) {
            switch (i)
            {
                case 1:
                    takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.step3BalanceTransferHeader2, false);
                    break;
                case 2:
                    takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.step3BalanceTransferHeader3, false);
                    break;
                default:
                    if (balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount() > 1)
                        takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.step3BalanceTransferHeader, false);
                    break;
            }

            takeover.getElementByInnerText(
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getFiName(), false);
            takeover.getElementByInnerText(
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAccountNumber(), false);
            takeover.getElementByInnerText(
                    common.getCurrencyFormat(
                            balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAmount()), false);
        }

        verifyElementText(step3ConfirmationSuccessBody2By, LocaleWeb.BalanceTransfer.step3BalanceTransferSuccessBody2);
    }

    @Override
    public void verifyFormDataStillPersists() throws Exception {
        for (int i = 0, j = 1; i < balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); i++, j++) {
            String fiName = getSelectedFinancialInstitution(getCardChildElementDynamicLocator(financialInstitutionDropdownDynamicLocator, j));
            String accountNumber = getDataFromTextBox(getCardChildElementDynamicLocator(accountNumberInputDynamicLocator, j));
            String amount = getAmountFromCurrencyInput(getCardChildElementDynamicLocator(amountInputDynamicLocator, j), true);

            String expectedAmount = common.getCurrencyFormat(
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAmount());

            assertEquals(fiName.trim(),
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getFiName().trim(),
                    String.format("Actual Text '%s' does not contain expected Text '%s'", fiName,
                            balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getFiName()));
            assertEquals(accountNumber,
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAccountNumber(),
                    String.format("Actual Text '%s' does not contain expected Text '%s'", accountNumber,
                            balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAccountNumber()));
            assertEquals(amount, expectedAmount,
                    String.format("Actual Text '%s' does not contain expected Text '%s'", amount, expectedAmount));
        }
    }

    @Override
    public void userDeleteXNumberOfBalanceTransfer(int balanceTransferCount) throws Exception {
        if(balanceTransferCount >= maxBalanceTransferCount)
            throw new Exception(String.format("The balance transfer delete count %s cannot be more than or equals the max balance transfer %s"
                    , balanceTransferCount, maxBalanceTransferCount));

        if(balanceTransferCount > balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().size() - 1)
            throw new Exception(String.format("The balance transfer delete count %s cannot be more than or equals the balance transfer list size %s"
                    , balanceTransferCount, balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().size()));

        for (int i = balanceTransferCount; i > 0; i--) {
            common.scrollAndClickElement(getDynamicLocatorByID(additionalBalanceTransferDeleteLinkDynamicID, i, balanceTransferContainerBy));

            balanceTransferTransaction.getBalanceTransferData().getTotalAmountTransferRequested().subtract(
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAmount());
            balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().remove(i);
        }

        balanceTransferTransaction.getBalanceTransferData().setBalanceTransferCardCount(
                balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().size());
    }

    @Override
    public void userAddXNumberOfBalanceTransfer(int balanceTransferCount) throws Exception {
        if(balanceTransferCount > maxBalanceTransferCount)
            throw new Exception(String.format("The balance transfer add count %s cannot be more than or equals the max balance transfer %s"
                    , balanceTransferCount, maxBalanceTransferCount));

        if(balanceTransferCount < minBalanceTransferCount)
            throw new Exception(String.format("The balance transfer add count %s cannot be less than or equals the min balance transfer %s"
                    , balanceTransferCount, minBalanceTransferCount));

        if(balanceTransferCount + balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount() > maxBalanceTransferCount)
            throw new Exception(String.format("The balance transfer add count %s cannot be more than or equals the max balance transfer %s"
                    , balanceTransferCount + balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(), maxBalanceTransferCount));

        BigDecimal amountToUse = getAmount();
        balanceTransferTransaction.getBalanceTransferData().setTotalAmountTransferRequested(new BigDecimal(0));
        for (int i = 1; i <= balanceTransferCount; i++) {
            int randomCardDigit = getRandomCardNumber();
            String cardNumber = generateCardNumber(randomCardDigit);
            String financialInstitutionName = AutomationData.getFINameByNoOfAccountDigitCount(randomCardDigit);

            BigDecimal amountToUseRandom = new BigDecimal(getRandomNumber(1, amountToUse.intValue())).setScale(2);
            balanceTransferTransaction.getBalanceTransferData().setTotalAmountTransferRequested(
                    balanceTransferTransaction.getBalanceTransferData().getTotalAmountTransferRequested().add(amountToUseRandom));
            balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().add(
                    new BalanceTransferTransaction.BalanceTransfer() {
                        {
                            setFiName(financialInstitutionName);
                            setAccountNumber(cardNumber);
                            setAmount(amountToUseRandom);
                        }
                    });

            common.scrollAndClickElement(additionalBalanceTransferLinkXpath);
        }

        balanceTransferTransaction.getBalanceTransferData().setBalanceTransferCardCount(balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().size());
    }

    @Override
    public void userEditNumberXBalanceTransfer(int index) throws Exception {
        int randomCardDigit = getRandomCardNumber();
        String cardNumber = generateCardNumber(randomCardDigit);
        String financialInstitutionName = AutomationData.getFINameByNoOfAccountDigitCount(randomCardDigit);

        BalanceTransferTransaction.BalanceTransfer balanceTransfer =
                balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(index);
        balanceTransfer.setFiName(financialInstitutionName);
        balanceTransfer.setAccountNumber(cardNumber);
        balanceTransfer.setAmount(new BigDecimal(getRandomNumber(1, getAmount().intValue())).setScale(2));
    }

    @Override
    public void changedTransferAmountGreaterThenAvailableLimit(int index) throws Exception {
        String amount = Integer.toString( maxAmount.intValue() - 1);
        clearAndSendKeysToCurrencyInput(getCardChildElementDynamicLocator(amountInputDynamicLocator, index),
                amount, true);
    }

    @Override
    public void verifyBannerErrorAppear() throws Exception {
        waitForElementToLoadBy(bannerErrorTitleBy, AutomationData.WAIT_TIME_5S);
        scrollToElement(findElementBy(bannerErrorTitleBy));

        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorIconBy), "Banner error icon is not present");
        Assert.assertTrue(getLabelText(bannerErrorTitleBy).contains(LocaleWeb.BalanceTransfer.totalTransferAmountExceededErrorHeader),
                String.format("Banner error does not contain '%s'", LocaleWeb.BalanceTransfer.totalTransferAmountExceededErrorHeader));
        Assert.assertTrue(getLabelText(bannerErrorMessageBy).contains(LocaleWeb.BalanceTransfer.totalTransferAmountExceededErrorDescription),
                String.format("Banner error does not contain '%s'", LocaleWeb.BalanceTransfer.totalTransferAmountExceededErrorDescription));
    }

    @Override
    public void verifyRequiredFieldValidation() throws Exception {
        verifyRequiredFields();
    }

    @Override
    public void verifyAccountNumberRequiredFieldValidation() throws Exception {
        verifyAccountNumberRequiredFields();
    }

    @Override
    public void verifyFormatFieldValidation() throws Exception {
        verifyFormatValidations();
    }

    /**
     * Set Balance Transfer List
     * @throws Exception
     */
    private void setBalanceTransferList() throws Exception {
        balanceTransferTransaction.getBalanceTransferData().setListOfBalanceTransfer(new ArrayList<>());
        balanceTransferTransaction.getBalanceTransferData().setTotalAmountTransferRequested(new BigDecimal(0));

        BigDecimal amountToUse = getAmount();

        for (int i = 0; i < balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); i++) {
            int randomCardDigit = getRandomCardNumber();
            String cardNumber = generateCardNumber(randomCardDigit);
            String financialInstitutionName = AutomationData.getFINameByNoOfAccountDigitCount(randomCardDigit);

            BigDecimal amountToUseRandom = new BigDecimal(getRandomNumber(1, amountToUse.intValue())).setScale(2);
            balanceTransferTransaction.getBalanceTransferData().setTotalAmountTransferRequested(
                    balanceTransferTransaction.getBalanceTransferData().getTotalAmountTransferRequested().add(amountToUseRandom));
            balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().add(
                    new BalanceTransferTransaction.BalanceTransfer() {
                        {
                            setFiName(financialInstitutionName);
                            setAccountNumber(cardNumber);
                            setAmount(amountToUseRandom);
                        }
                    });
        }
    }

    /**
     * Set Balance Transfer Form Data
     * @throws Exception
     */
    private void setBalanceTransferFormData() throws Exception {
        for (int i = 0, j = 1; i < balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); i++, j++) {
            selectDropdownByValue(getCardChildElementDynamicLocator(financialInstitutionDropdownDynamicLocator, j),
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getFiName(), true);

            waitForElementToLoadBy(getCardChildElementDynamicLocator(accountNumberInputDynamicLocator, j),
                    AutomationData.WAIT_TIME_10S);

            clearAndSendKeysToTextBox(getCardChildElementDynamicLocator(accountNumberInputDynamicLocator, j),
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAccountNumber(), maxCardLength);

            clearAndSendKeysToCurrencyInput(getCardChildElementDynamicLocator(amountInputDynamicLocator, j),
                    balanceTransferTransaction.getBalanceTransferData().getListOfBalanceTransfer().get(i).getAmount(), true);
        }
    }

    /**
     * Verify Balance Transfer Form Components Based On Input
     * @throws Exception
     */
    private void verifyBalanceTransferFormComponentsBasedOnInput() throws Exception {
        verifyElementText(explanatoryTextLabelID, LocaleWeb.BalanceTransfer.explanatoryText);
        verifyElementText(availableCreditHeaderLabelID, LocaleWeb.BalanceTransfer.availableCreditHeader);
        verifyElementText(availableCreditLabelID, LocaleWeb.BalanceTransfer.availableCreditLabel);
        assertTrue(common.getAmountToIntByFormat(getLabelText(availableCreditAmountLabelID)) > -1, "Current credit limit is not valid.");
        verifyElementText(availableCreditExplanatoryTextLabelID, LocaleWeb.BalanceTransfer.availableCreditExplanatoryText);

        if (balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount() >= this.maxBalanceTransferCount)
            assertFalse(isElementExistsOnScreenBy(additionalBalanceTransferLinkXpath),
                    String.format("Transfer additional balance link still exists for %s balance transfers.", balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount()));
        else
            verifyInnerText(additionalBalanceTransferLinkXpath, LocaleWeb.BalanceTransfer.additionalBalanceTransferLink, false);

        for (int i = 0, j = 1; i < balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); i++, j++) {
            WebElement formContainer = findElementBy(getCardChildElementDynamicLocator(balanceTransferCardContainerDynamicLocator, j));
            scrollToElement(formContainer);

            if (balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount() > this.minBalanceTransferCount
                    && j < this.maxBalanceTransferCount)
                verifyInnerText(getDynamicLocatorByID(additionalBalanceTransferDeleteLinkDynamicID, j),
                        LocaleWeb.BalanceTransfer.additionalBalanceTransferDeleteLabel, false);
            else
                assertFalse(isElementExistsOnScreenBy(getDynamicLocatorByID(additionalBalanceTransferDeleteLinkDynamicID, j, balanceTransferContainerBy)),
                        "Delete button exists for single balance transfer.");

            switch (i)
            {
                case 1:
                    verifyElementText(getDynamicLocatorByID(balanceTransferHeaderLabelFirstDynamicID, i, balanceTransferContainerBy),
                            LocaleWeb.BalanceTransfer.balanceTransferHeader2);
                    break;
                case 2:
                    verifyElementText(getDynamicLocatorByID(balanceTransferHeaderLabelFirstDynamicID, i, balanceTransferContainerBy),
                            LocaleWeb.BalanceTransfer.balanceTransferHeader3);
                    break;
                default:
                    verifyElementText(getDynamicLocatorByID(balanceTransferHeaderLabelFirstDynamicID, i, balanceTransferContainerBy),
                            LocaleWeb.BalanceTransfer.balanceTransferHeader);
                    break;
            }

            verifyElementText(getCardChildElementDynamicLocator(financialInstitutionLabelDynamicLocator, j),
                    LocaleWeb.BalanceTransfer.financialInstitutionLabel);
            validatePresence(getCardChildElementDynamicLocator(financialInstitutionDropdownDynamicLocator, j));

            verifyElementText(getCardChildElementDynamicLocator(accountNumberLabelDynamicLocator, j),
                    LocaleWeb.BalanceTransfer.accountNumberLabel);
            validatePresence(getCardChildElementDynamicLocator(accountNumberInputDynamicLocator, j));

            verifyElementText(getCardChildElementDynamicLocator(amountLabelDynamicLocator, j),
                    LocaleWeb.BalanceTransfer.amountLabel);
            validatePresence(getCardChildElementDynamicLocator(amountInputDynamicLocator, j));

            takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.importantInstructionsHeader, false);
            verifyElementText(impInfoBody, LocaleWeb.BalanceTransfer.importantInstructions1);
            verifyElementText(impInfoBody, LocaleWeb.BalanceTransfer.importantInstructions2);

            takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.tncHeader, false);
            takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.tncDescription1, false);
            takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.tncDescription2, false);
            takeover.getElementByInnerText(LocaleWeb.BalanceTransfer.tncDescription3, false);
        }
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        for (int i = 1; i <= balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); i++) {
            verifyElementText(getCardChildElementDynamicLocator(financialInstitutionDropdownValidationLabelDynamicLocator, i),
                    LocaleWeb.BalanceTransfer.financialInstitutionRequiredErrorLabel);
            verifyElementText(getCardChildElementDynamicLocator(amountInputValidationLabelDynamicLocator, i),
                    LocaleWeb.BalanceTransfer.amountRequiredErrorLabel);
        }
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyAccountNumberRequiredFields() throws Exception {
        for (int i = 1; i <= balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); i++) {
            selectDropdownByIndex(getCardChildElementDynamicLocator(financialInstitutionDropdownDynamicLocator, i),
                    i, true);
        }

        takeover.clickOnPrimaryButton();

        for (int i = 1; i <= balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); i++) {
            waitForElementToLoadBy(getCardChildElementDynamicLocator(accountNumberInputValidationLabelDynamicLocator, i),
                    false, AutomationData.WAIT_TIME_5S);

            verifyElementText(getCardChildElementDynamicLocator(accountNumberInputValidationLabelDynamicLocator, i),
                    LocaleWeb.BalanceTransfer.accountNumberRequiredErrorLabel);
        }
    }

    /**
     * Verify Format Validations
     *
     * @throws Exception
     */
    private void verifyFormatValidations() throws Exception {
        for (int j = 1; j <= balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); j++) {
            int randomCardDigit = getRandomCardNumber();
            String financialInstitutionName = AutomationData.getFINameByNoOfAccountDigitCount(randomCardDigit);

            selectDropdownByValue(getCardChildElementDynamicLocator(financialInstitutionDropdownDynamicLocator, j),
                    financialInstitutionName, true);

            clearAndSendKeysToTextBox(getCardChildElementDynamicLocator(accountNumberInputDynamicLocator, j),
                    "1", 20, true);

            verifyElementText(getCardChildElementDynamicLocator(accountNumberInputValidationLabelDynamicLocator, j),
                    String.format(LocaleWeb.BalanceTransfer.accountNumberFormattingErrorLabel, randomCardDigit));
        }

        for (int j = 1; j <= balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount(); j++) {
            AmountValidator amountToTransfer = new AmountValidator.Builder(
                    getCardChildElementDynamicLocator(amountInputDynamicLocator, j),
                    getCardChildElementDynamicLocator(amountInputValidationLabelDynamicLocator, j),
                    minAmount,
                    maxAmount,
                    maxAmountLength)
                    .withRequiredValidation(LocaleWeb.BalanceTransfer.amountRequiredErrorLabel)
                    .withMinimumAmountValidation(LocaleWeb.BalanceTransfer.amountFormattingErrorLabel)
                    .withMaximumAmountValidation(LocaleWeb.BalanceTransfer.amountFormattingTooHighErrorLabel)
                    .withNotAllowedCharsValidation(LocaleWeb.BalanceTransfer.amountFormattingAcceptedFormatErrorLabel)
                    .withValidRangeValidation()
                    .build();

            amountToTransfer.validate();
        }
    }

    /**
     * Get Card Child Element Dynamic Locator
     * @param childLocator
     * @param index
     * @return
     * @throws Exception
     */
    private By getCardChildElementDynamicLocator(String childLocator, int index) throws Exception {
        return By.xpath(String.format("(%s//app-balance-transfer-card-form)[%s]%s", balanceTransferTakeoverByPath, index, childLocator));
    }

    /**
     * Get Random Card Number
     * @return
     * @throws Exception
     */
    private int getRandomCardNumber() throws Exception {
        // TODO: Change back to getRandomNumber(14, 16); again once the api gets all in list
        return getRandomNumber(14, 16);
    }

    /**
     * Generate Card Number
     * @param maxDigit
     * @return
     */
    private String generateCardNumber(int maxDigit) {
        return this.formCardNumber.substring(0, maxDigit);
    }

    /**
     * Get Amount
     * @return
     */
    private BigDecimal getAmount() {
        int amount = balanceTransferTransaction.getBalanceTransferData().getAvailableAmountToTransfer();

        if (amount > 0) {
            amount = amount/(balanceTransferTransaction.getBalanceTransferData().getBalanceTransferCardCount() + 1);
        }

        return BigDecimal.valueOf(amount).setScale(2);
    }

    /**
     * Get Selected Financial Institution
     * @param by
     * @return
     * @throws Exception
     */
    private String getSelectedFinancialInstitution(By by) throws Exception {
        Select select = new Select(findElementBy(by));
        scrollToElement(findElementBy(by));
        return select.getFirstSelectedOption().getText();
    }

    /**
     * Validate Presence
     * @param by
     * @throws Exception
     */
    private void validatePresence(By by) throws Exception {
        WebElement element = findElementBy(by);
        scrollToElement(element);
        assertTrue(isElementExistsOnScreenBy(by), "The element by locator '%s' is not present.");
    }

    /**
     * Get Label Text
     * @param by
     * @return
     * @throws Exception
     */
    private String getLabelText(By by) throws Exception {
        WebElement label = findElementBy(by);
        scrollToElement(label);
        return replaceNBSP(label.getText());
    }
}