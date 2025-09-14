package com.quantum.steps.ui.bankAccount.overview;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class BankAccountOverviewSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Verify the Account Name and Number Format on Overview Page of Bank Accounts$")
    public void verifyBankAccountAccountNameAndNumberFormat() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and verifying the Account Number format");
        bankAccountOverview.verifyAccountNameAndNumberFormat();
    }

    @QAFTestStep
    @Then("^Verify the Card Number Format on Card Image on Overview Page of Bank Accounts$")
    public void verifyBankAccountCardNumberFormatOnCardImage() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and verifying the Card Number format");
        bankAccountOverview.verifyCardNumberFormatOnCardImage();
    }

    @QAFTestStep
    @Then("^Verify all of the Labels under Balance Block of Bank Accounts$")
    public void verifyBankAccountAllLabelsOfBalanceBlockSection() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and verifying the all the labels of Balance Block");
        bankAccountOverview.verifyAllLabelsOfBalanceBlockSection();
    }

    @QAFTestStep
    @Then("^Verify if Account Info Accordion is Collapsed by default of Bank Accounts$")
    public void isBankAccountAccountInfoAccordionCollapsed() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and verifying default state of Account info Accordion");
        bankAccountOverview.checkAccountInfoAccordionCollapsed();
    }

    @QAFTestStep
    @Then("^Verify if Account Info Accordion is Expanded of Bank Accounts$")
    public void isBankAccountAccountInfoAccordionExpanded() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and verifying state of Account info Accordion after click");
        bankAccountOverview.checkAccountInfoAccordionExpanded();
    }

    @QAFTestStep
    @Then("^Click on Account Info Accordion on Overview page of Bank Accounts$")
    public void clickOnAccountInfoAccordionOfBankAccount() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Click on Account info Accordion");
        bankAccountOverview.clickOnAccountInfoAccordion();
    }

    @QAFTestStep
    @Then("^Verify all the Label and Values of Account Info Accordion on Overview page of Bank Accounts$")
    public void verifyBankAccountAllLabelsAndValuesOfAccountInfoAccordionPanel() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Verifying the label and formatting of values");
        bankAccountOverview.verifyAllLabelsAndValuesOfAccountInfoAccordionPanel();
    }

    @QAFTestStep
    @Then("^Verify PopOver ToolTip behavior for Money Available on Overview page of Bank Accounts$")
    public void verifyBankAccountMoneyAvailablePopOverToolTip() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Verifying the popover tooltip functionality");
        bankAccountOverview.verifyMoneyAvailablePopOverToolTip();
    }

    @QAFTestStep
    @Then("^Verify PopOver ToolTip behavior for Plan Lead Account on Overview page of Bank Accounts$")
    public void verifyBankAccountPlanLeadAccountPopOverToolTip() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Verifying the popover tooltip functionality");
        bankAccountOverview.verifyPlanLeadAccountPopOverToolTip();
    }

    @QAFTestStep
    @Then("^Verify Amount format of Balance Block on Overview page of Bank Accounts$")
    public void verifyBankAccountAmountFormatOnBalanceBlock() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Verifying the Amount format");
        bankAccountOverview.verifyAmountFormatOnBalanceBlock();
    }

    @QAFTestStep
    @Then("^Verify Alternative Card Image on Overview page of Bank Accounts$")
    public void checkCardImageTextAndAccountNumberOfBankAccount() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Verifying the Alternative Card Image");
        bankAccountOverview.checkCardImageAccountNumberNotPresent();
        bankAccountOverview.checkCardImageAlternativeTextNotPresent();
    }

    @QAFTestStep
    @Then("^Verify Alternative Header on Overview page of Bank Accounts$")
    public void verifyBankAccountAlternativeHeader() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Alternative Header");
        bankAccountOverview.verifyAlternativeHeader();
    }

    @QAFTestStep
    @Then("^Verify Amount contains USD as Currency for Bank Accounts$")
    public void verifyBankAccountAmountContainsUSD() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Verifying Amount to contain USD as Currency");
        bankAccountOverview.verifyAmountContainsUSD();
    }

    @QAFTestStep
    @Then("^User select Bank Account with no transactions$")
    public void clickOnBankAccountWithNoTransactions() throws Exception {
        Logger.logStep("User is on Account summary page and selects the Account with no transactions");
        bankAccountOverview.clickOnBankAccountWithNoTransactions();
    }

    @QAFTestStep
    @Then("^User validate Empty table is present for Bank Account$")
    public void validateEmptyBankAccountTransactionTable() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Verifying Empty Transaction Table");
        bankAccountOverview.validateEmptyBankAccountTransactionTable();
    }

    @QAFTestStep
    @Then("^User select US Bank Account$")
    public void userSelectUSBankAccount() throws Exception {
        Logger.logStep("User is on Account summary page and selects the Account with USD currency");
        bankAccountOverview.userSelectUSBankAccount();
    }

    @QAFTestStep
    @Then("^Verify All Transactions In US is Displayed for US Bank Account$")
    public void validateBankAccountWithAllTransactionsInUSIsDisplayed() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and Verifying text for USD bank account");
        bankAccountOverview.validateBankAccountWithAllTransactionsInUSIsDisplayed();
    }

    @QAFTestStep
    @Then("^User validate Transaction Table for Bank Account$")
    public void validateBankAccountsTransactionTable() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and validating the Transaction table");
        bankAccountOverview.validateBankAccountsTransactionTable();
    }

    @QAFTestStep
    @Then("^User verify Transaction Table for Bank Account$")
    public void verifyColumnsOfBankAccountsTransactionTable() throws Exception {
        Logger.logStep("User is on Bank Account Detail page and verifying the Transaction table");
        bankAccountOverview.verifyColumnsOfBankAccountsTransactionTable();
    }

    @QAFTestStep
    @Then("^User select transaction hyperlink validate transaction Details for Bank Account$")
    public void clickOnBATransactionHyperlink() throws Exception {
        Logger.logStep("User is on Transactions Detail page and Verifying the modal content");
        bankAccountOverview.clickOnBankAccountTransactionHyperlink();
    }

    @QAFTestStep
    @Then("^User Select chequing account from Left Rail$")
    public void selectChequingAccount() throws Exception {
        Logger.logStep("Select chequing account from Left Rail");
        bankAccountOverview.selectChequingAccount();
    }

    @QAFTestStep
    @Then("^Click and Verify user is on Download Transaction Screen from Bank Accounts$")
    public void verifyDownloadTransactionModalFromBankAccounts() throws Exception {
        Logger.logStep("user is going to click on Download Transaction link on Overview page of Bank Accounts");
        bankAccountOverview.goToDownloadStatementScreenFromBankAccounts();
        bankAccountOverview.verifyUserIsInDownloadStatementScreenFromBankAccounts();
    }

    @QAFTestStep
    @Then("^Verify all the labels and content on Download Transaction Modal from Bank Accounts$")
    public void verifyContentOnDownloadStatementModalFromBankAccounts() throws Exception {
        bankAccountOverview.clickDownloadTransactionButton();
        bankAccountOverview.verifyLabelsOnDownloadTransactionModal();
    }

    @QAFTestStep
    @Then("^Click on FROM Calendar Button on Download Transaction Modal from Bank Accounts$")
    public void clickOnFromCalendarButton() throws Exception {
        bankAccountOverview.clickOnFromCalendarButton();
    }

    @QAFTestStep
    @Then("^Click on TO Calendar Button on Download Transaction Modal from Bank Accounts$")
    public void clickOnToCalendarButton() throws Exception {
        bankAccountOverview.clickOnToCalendarButton();
    }

    @QAFTestStep
    @Then("^Verify future Date on Calendar is disabled$")
    public void verifyFutureCalendarDateDisabledOnBankAccounts() throws Exception {
        manageCard.verifyFutureCalendarDateDisabled();
    }

    @QAFTestStep
    @Then("^Verify last selectable Date on Calendar is in 90 Days range$")
    public void verifyLastSelectableDateInRangeByDays() throws Exception {
        bankAccountOverview.verifyLastSelectableDateInRangeByDays();
    }

    @QAFTestStep
    @Then("^Verify list of accounts on Download Transaction Modal from Bank Accounts$")
    public void verifyListOfAccountsOnDownloadTransactionModalMatchesWithAccountSummary() throws Exception {
        bankAccountOverview.verifyListOfAccountsOnDownloadTransactionModalMatchesWithAccountSummary();
    }


    @QAFTestStep
    @Then("^Verify Required field validation on Download Transaction Modal from Bank Accounts$")
    public void verifyRequiredFieldValidationOnDownloadTransactionModalFromBankAccounts() throws Exception {
        bankAccountOverview.clickDownloadTransactionButton();
        bankAccountOverview.verifyRequiredFieldValidationOnDownloadStatementModal();
    }

    @QAFTestStep
    @Then("^Verify Date field validation on Download Transaction Modal from Bank Accounts$")
    public void verifyDateFieldValidationsOnDownloadTransactionModalFromBankAccounts() throws Exception {
        bankAccountOverview.enterAndVerifyInvalidDatesFromOnDownloadTransactionModal();
        bankAccountOverview.enterAndVerifyInvalidDatesToOnDownloadTransactionModal();
        bankAccountOverview.enterFutureDateFromAndErrorOnDownloadTransactionModal();
        bankAccountOverview.enterFutureDateToAndErrorOnDownloadTransactionModal();
    }

    @QAFTestStep
    @Then("^User select today's date$")
    public void selectTodayDateInDatePicker() throws Exception {
        bankAccountOverview.selectTodayDate();
    }

    @QAFTestStep
    @Then("^Click and Verify Download Transaction in CSV Format for Bank Accounts$")
    public void clickAndVerifyDownloadTransactionInCSVFormatForBankAccounts() throws Exception {
        bankAccountOverview.selectDownloadTransactionsInCSVFormatOfBankAccounts();
        bankAccountOverview.clickDownloadTransactionButton();
    }

    @QAFTestStep
    @Then("^Click and Verify Download Transaction Modal page is Closed from Bank Accounts$")
    public void clickAndCloseDownloadTransactionModalFromBankAccounts() throws Exception {
        bankAccountOverview.clickAndCloseDownloadTransactionModalPage();
        bankAccountOverview.verifyDownloadTransactionModalPageIsClosed();
    }

    @QAFTestStep
    @And("^Verify downloaded file header$")
    public void verifyDownloadedFile() throws Exception {
        bankAccountOverview.verifyBankAccountsDownloadedTrxFile();
    }

    @QAFTestStep
    @Then("^User Select Primary Chequing account$")
    public void selectOther1Account() throws Exception {
        Logger.logStep("User Select Primary Chequing account");
        bankAccountOverview.userSelectPrimaryChequingBankAccount();
    }

    @QAFTestStep
    @Then("^User Select USD Primary Chequing account$")
    public void selectOther2Account() throws Exception {
        Logger.logStep("User Select USD Primary Chequing account");
        bankAccountOverview.userSelectUSDPrimaryChequingBankAccount();
    }

    @QAFTestStep
    @Then("^User Select Other3 account$")
    public void selectOther3Account() throws Exception {
        Logger.logStep("Select Other3 account");
        bankAccountOverview.userSelectOther3BankAccount();
    }

    @QAFTestStep
    @Then("^Verify full funds on hold in Balance block section$")
    public void verifyFullFundsOnHold() throws Exception {
        Logger.logStep("Verify the Full Funds on Hold");
        bankAccountOverview.verifyFullFundsOnHold();
    }

    @QAFTestStep
    @Then("^Verify Money On Hold Accordion$")
    public void verifyMoneyOnHoldAccordion() throws Exception {
        Logger.logStep("Verify money on Hold accordion");
        bankAccountOverview.verifyMoneyOnHoldAccordion();
    }

    @QAFTestStep
    @Then("^Verify Money On Hold table headers$")
    public void validateMoneyOnHoldTransactionTable() throws Exception {
        Logger.logStep("Verify money on hold table header and sorting");
        bankAccountOverview.validateMoneyOnHoldTransactionTable();
    }

    @QAFTestStep
    @Then("^Verify all types, Date format and Amount format for Money On Hold table$")
    public void verifyAllTypesOfSortingMoneyOnHoldTable() throws Exception {
        Logger.logStep("Verify sorting, date format, amount format for Money on hold table");
        bankAccountOverview.verifyAllTypesOfSortingMoneyOnHoldTable();
    }

    @QAFTestStep
    @Then("^Verify table headers and tooltip for Investment Hold$")
    public void verifyTableHeadersAndInvestmentHoldToolTip() throws Exception {
        Logger.logStep("Verify table headers and tooltip for Investment Hold");
        bankAccountOverview.verifyTableHeadersAndInvestmentHoldToolTip();
    }

    @QAFTestStep
    @Then("^Verify filter values after returning from Transaction Details for Bank Accounts$")
    public void validateBATransactionTableWithFilter() throws Exception {
        Logger.logStep("Verify filter values after returning from Transaction Details for Bank Accounts");
        bankAccountOverview.validateBATransactionTableWithFilter();
    }

    @QAFTestStep
    @Then("^Verify Quick Links exists on Account Details page$")
    public void isQuickLinksExists() throws Exception {
        bankAccountOverview.isQuickLinksExists();
    }
}
