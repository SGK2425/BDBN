/**
 * Account Details steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.accountDetails;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class AccountDetailsSteps extends PageObject_Base {
    /**
     * Wait for Account Summary screen to load
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("Wait For Account Details Screen to Load")
    public void waitForAccountDetailsScreenToLoad() throws Exception {
        Logger.logStep("Wait for Account Details screen to load");
        accountDetails.waitForAccountsDetailsScreenToLoad();
    }

    /**
     * Navigate to Manage Card Tab
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^Navigate to Manage Card Tab$")
    public void navigateToManageCardTab() throws Exception {
        Logger.logStep("Navigate to Manage Card Tab");
        accountDetails.selectManageCardTab();
    }

    /**
     * Navigate to Manage Card Tab
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^Navigate to Overview Tab$")
    public void navigateToOverviewTab() throws Exception {
        Logger.logStep("Navigate to Overview Tab");
        accountDetails.selectOverviewTab();
    }

    /**
     * Navigate to Account details of Master Card
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^Navigate to Master Card Account Details page$")
    public void navigateToMasterCardDetailPage() throws Exception {
        if(AutomationData.isDebitCardRetail()) {
            Logger.logStep("User is navigating to Account Details page of Retail Master card");
            accountSummary.clickAccountTypeMasterCard();
        }
        else {
            Logger.logStep("User is navigating to Account Details page of Small Business Master card");
            accountSummary.clickAccountTypeMasterCardSB();
        }
    }

    /**
     * Navigate to Account details of VISA Card
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^Navigate to VISA Card Account Details page$")
    public void navigateToVisaCardDetailPage() throws Exception {
        Logger.logStep("User is navigating to Account Details page of VISA card");
        accountSummary.clickAccountTypeVisa();
    }

    /**
     * Navigate to Account details of Dinners Club Card
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^Navigate to Dinners Club Card Account Details page$")
    public void navigateToDinnersClubCardDetailPage() throws Exception {
        Logger.logStep("User is navigating to Account Details page of Dinners Club card");
        accountSummary.clickAccountTypeDinersClub();
    }

    /**
     * Navigate to Back to Account Summary Screen
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^Navigate to Account Summary page$")
    public void navigateToAccountSummaryPage() throws Exception {
        Logger.logStep("User is navigating to Account Summary page");
        accountSummary.goToAccountSummaryScreen();
    }

    @QAFTestStep
    @Then("^Verify CardName on Card Image for VISA Card on Account Details page$")
    public void getAndVerifyCardNameForVisaCard() throws Exception {
        accountDetails.getAndVerifyCardNameForVisaCard();
    }

    @QAFTestStep
    @Then("^Verify CardName on Card Image for Master Card on Account Details page$")
    public void getAndVerifyCardNameForMasterCard() throws Exception {
        accountDetails.getAndVerifyCardNameForMasterCard();
    }

    @QAFTestStep
    @Then("^Verify CardName on Card Image for Dinners Club Card on Account Details page$")
    public void getAndVerifyCardNameForDinnersClubCard() throws Exception {
        accountDetails.getAndVerifyCardNameForDinnersClubCard();
    }

    @QAFTestStep
    @Then("^Verify Card Number format on Card Image for VISA Card on Account Details page$")
    public void getAndVerifyCardAccountNumberForVisaCard() throws Exception {
        accountDetails.getAndVerifyCardAccountNumberForVisaCard();
    }

    @QAFTestStep
    @Then("^Verify Card Number format on Card Image for Master Card on Account Details page$")
    public void getAndVerifyCardAccountNumberForMasterCard() throws Exception {
        accountDetails.getAndVerifyCardAccountNumberForMasterCard();
    }

    @QAFTestStep
    @Then("^Verify Card Number format on Card Image for Dinners Club Card on Account Details page$")
    public void getAndVerifyCardAccountNumberForDinnersClubCard() throws Exception {
        accountDetails.getAndVerifyCardAccountNumberForDinnersClubCard();
    }

    @QAFTestStep
    @Then("^Navigate to Rewards Tab$")
    public void selectRewardsTab() throws Exception {
        Logger.logStep("Click and Verify the Rewards tab on Account Details screen");
        accountDetails.selectRewardsTab();
    }

    @QAFTestStep
    @And("^Validate Account Details Error page for NOINQ$")
    public void validateAccountDetailsErrorPage() throws Exception {
        accountDetails.validateAccountDetailsErrorPage("INQ");
    }

    @QAFTestStep
    @And("^Click on ContactUs and validate page$")
    public void clickOnContactUsAndValidatePage() throws Exception {
        accountDetails.clickOnContactUsAndValidatePage();
    }

    @QAFTestStep
    @And("^Click on Back to Accounts link on Error Page Statements$")
    public void clickOnBackToAccountsLinkOnErrorPageStatements() throws Exception {
        accountDetails.clickOnBackToAccountsLinkOnErrorPageStatements();
    }

    @QAFTestStep
    @Then("^Validate Account Details Error page for NOSTMNT$")
    public void validateAccountDetailsErrorPageForNOSTMNT() throws Exception {
        accountDetails.validateAccountDetailsErrorPage("STMT");
    }

    @QAFTestStep
    @When("^Scroll down to Filter icon$")
    public void scrollDownToFilterIcon() throws Exception {
        accountDetails.scrollDownToFilterIcon();
    }

    @QAFTestStep
    @And("^Click on the first transaction$")
    public void clickOnTheFirstTransaction() throws Exception {
        accountDetails.clickOnFirstTransaction();
    }

    @QAFTestStep
    @And("^Validate Credit Card Transaction Table initial Filtering$")
    public void validateCreditCardTranTableInitialFiltering() throws Exception {
        accountDetails.validateCCTableInitialFiltering();
    }

    @QAFTestStep
    @And("^Validate Credit Card Transaction Table statement Date Filtering$")
    public void validateCCTranTableStatementDateFiltering() throws Exception {
        accountDetails.validateCCTableStatementDateFilters();
    }

    @QAFTestStep
    @And("^Reset Credit Card Transaction Table Filters$")
    public void resetCCTranTableStatementFilters() throws Exception {
        accountDetails.resetTableFilters();
    }

    @QAFTestStep
    @And("^Validate Credit Card Transaction Table initial Filtering with filter string$")
    public void validateCCTranTableFilteringWithFilterString() throws Exception {
        accountDetails.validateCCTableInitialFilterWithString();
    }

    @QAFTestStep
    @And("^Validate Credit Card Transaction Table Statement date Filtering with filter string$")
    public void validateCCTranTableStatementDateFilteringWithFilterString() throws Exception {
        accountDetails.validateCCTableStatementDateFiltersWithFilterString();
    }

    @QAFTestStep
    @And("^Validate Bank Account Transaction Table initial Filtering$")
    public void validateBATranTableInitialFiltering() throws Exception {
        accountDetails.validateBATransactionInitialFiltering();
    }

    @QAFTestStep
    @And("^Validate Bank Account Transaction Table period Filters$")
    public void validateBATranTablePeriodFiltering() throws Exception {
        accountDetails.validateBATableTransactionPeriodFilters();
    }

    @QAFTestStep
    @And("^Validate Bank Account Transaction Table period and text filters$")
    public void validateBATranTablePeriodAndTextFiltering() throws Exception {
        accountDetails.validateBATableTransactionPeriodAndTextFilters();
    }

    @QAFTestStep
    @And("^Validate Lending UI Filter Layout$")
    public void validateLendingUIFilter() throws Exception{
        accountDetails.checkLendingUIFilterLayout();
    }

    @QAFTestStep
    @And("^Validate BA UI Filter Layout$")
    public void validateBAUIFilter() throws Exception {
        accountDetails.checkBAUIFilterLayout();
    }

    @QAFTestStep
    @And("^Validate Credit Card UI Filter Layout$")
    public void validateCCFilter() throws Exception {
        accountDetails.checkCreditCardUIFilterLayout();
    }

    @QAFTestStep
    @And("^Validate Lending Account Transaction Table initial Filtering$")
    public void validateLendingTranTableInitialFiltering() throws Exception {
        accountDetails.validateLendingTableInitialFiltering();
    }

    @QAFTestStep
    @And("^Validate Lending Account Transaction Table statement Date Filtering$")
    public void validateLendingTranTableStatementDateFiltering() throws Exception {
        accountDetails.validateLendingTableStatementDateFilters();
    }

    @QAFTestStep
    @And("^Reset Lending Account Transaction Table Filters$")
    public void resetLendingTranTableStatementFilters() throws Exception {
        accountDetails.resetTableFilters();
    }

    @QAFTestStep
    @Then("^Navigate to Manage Your Mastercard$")
    public void navigateToManageYourMasterCard() throws Exception {
        Logger.logStep("Navigating to Manage Your Mastercard page");
        accountDetails.navigateToManageYourMasterCard();
    }

    @QAFTestStep
    @Then("^Account Details - Click Add Creditor Insurance link on screen$")
    public void clickAddCreditorInsuranceLinkOnAccountDetailsPage() throws Exception{
        Logger.logStep("Validate GCI Link on account details screen");
        accountDetails.clickAddCreditorInsuranceLinkOnAccountDetailsPage();
    }

    @QAFTestStep
    @Then("^Account Details - Click on Mortgage Add Creditor Insurance link$")
    public void clickOnMortgageAddCreditorInsurancelink() throws Exception{
        Logger.logStep("Account Details - Click on Mortgage Add Creditor Insurance link");
        accountDetails.clickMortgageAddCreditorInsuranceLinkOnAccountDetailsPage();
    }

    @QAFTestStep
    @Then("^Account Details - Click Add Optional Balance Protection link on screen$")
    public void clickOnAddOptionalBalanceProtectionlink() throws Exception{
        Logger.logStep("Account Details - Click Add Optional Balance Protection link on screen");
        accountDetails.clickAddOptionalBalanceProtectionLinkOnAccountDetailsPage();
    }

    @QAFTestStep
    @Then("^Account Details - Validate CCBP Popup is displayed$")
    public void validateCcbpPopupIsDisplayed() throws Exception {
        Logger.logStep("Validate CCBP Popup is displayed");
        accountDetails.validateCcbpPopup();
    }
}
