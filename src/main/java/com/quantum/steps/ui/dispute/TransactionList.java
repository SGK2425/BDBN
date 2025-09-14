/**
 * @Author - Created by Rama Reddy on 6th Nov, 2019
 *  * This class is used to select credit card, select transaction and verify transaction details screen
 */
package com.quantum.steps.ui.dispute;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMobile;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class TransactionList extends PageObject_Base {

    //declaration - static Texts and labels
    private static String transactionDescription;
    protected static String accountNumber;
    protected static String filterRecentTransactions = "Filtered by Recent transactions";
    protected static String transactionsTabLabel = "transactions";
    protected static String transactionsTabResourceID = "md-tab-label-1-0";
    protected static String accountDetailsTabLabel = "account details";
    protected static String filterTransactions = "Filtered by";
    protected static String transactionDateLabel = "Transaction date";
    protected static String postedDateLabel = "Posted date";
    protected static String creditCardChargedLabel = "Credit card charged";
    protected static String accountNumberLabel = "Account number";

    //Locators
    public static  String accountNumberLabelLocator  = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, accountNumberLabel);
    public static  String filterLocator  = String.format("(//*[contains(%s,'%s')])[2]", CommonFunctionsMobile.idType, filterTransactions);
    public static  String filterTransactionsLocator  = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, filterTransactions);
    public static  String transactionsTabLabelLocator  = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.valueType, transactionsTabResourceID);
    public static  String accountDetailsTabLabelLocator  = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, accountDetailsTabLabel);
    public static  String transactionAmountTDLocator  = String.format("((//*[contains(%s,'%s')]/preceding-sibling::*)/child::*)[2]", CommonFunctionsMobile.idType, transactionDateLabel);
    public static  String merchantNameTDLocator  = String.format("((//*[contains(%s,'%s')]/preceding-sibling::*)/child::*)[1]", CommonFunctionsMobile.idType, transactionDateLabel);
    public static  String transactionDateTDLocator  = String.format("(//*[contains(%s,'%s')]/following-sibling::%s)[1]", CommonFunctionsMobile.idType, transactionDateLabel, CommonFunctionsMobile.elementClassLocator);
    public static  String postedDateTDLocator  = String.format("(//*[contains(%s,'%s')]/following-sibling::%s)[1]", CommonFunctionsMobile.idType, postedDateLabel, CommonFunctionsMobile.elementClassLocator);
    public static  String creditCardChargedLocator  = String.format("(//*[contains(%s,'%s')]/following-sibling::%s)[1]", CommonFunctionsMobile.idType, creditCardChargedLabel, CommonFunctionsMobile.elementClassLocator);


    /**
     * navigate to credit card summary screen
     * @param accountType - Product type (Ex: MC/Chequing) to be navigated
     * @throws Exception
     */
    @QAFTestStep
    @When("^Navigate to \"(.+)\" accounts summary screen and select credit Card$")
    public void navigateToTransactionListScreen(String accountType) throws Exception {
        Logger.logAction(String.format("Selecting account: %s from Account Summary screen", accountType));
        clickButtonByLabel(accountType);
        waitForTransactionListScreenToLoad();
    }



    /**
     * Wait until Transaction List screen gets loaded
     * @throws Exception
     */
    public void waitForTransactionListScreenToLoad() throws Exception {
        Logger.logAction("Wait for Transaction list to load");
        waitForElementToLoadByLocator(accountDetailsTabLabelLocator);
    }

    /**
     * Verify Transaction List screen
     */
    @QAFTestStep
    @Then("Credit card transaction list screen is displayed")
    public void verifyTransactionListScreen() throws Exception {
        Logger.logAction("Transaction list screen verification");
        String transactionListTitle, transactionsTab, accountDetailsTab;
        // Get Credit card number from Transaction List screen
        accountNumber = getAccountNumber(findElementByXpath(accountNumberLabelLocator).getText());
        dispute.setCreditCardNumber(accountNumber);

        String accountLocator  = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, loginScreen.getAccountType());
        transactionListTitle = findElementByXpath(accountLocator).getText();
        Assert.assertTrue(transactionListTitle.equals(loginScreen.getAccountType()), String.format("credit Card transaction list screen title  (`%s`), does not match with expected text:(`%s`)", transactionListTitle, loginScreen.getAccountType()));

        transactionsTab = findElementByXpath(transactionsTabLabelLocator).getText();
        Assert.assertTrue(transactionsTab.equals(transactionsTabLabel), String.format("Transactions Tab label  (`%s`), does not match with expected text:(`%s`)", transactionsTab, transactionsTabLabel));

        accountDetailsTab = findElementByXpath(accountDetailsTabLabelLocator).getText();
        Assert.assertTrue(accountDetailsTab.equals(accountDetailsTabLabel), String.format("Account details tab text  (`%s`), does not match with expected text:(`%s`)", accountDetailsTab, accountDetailsTabLabel));
    }

    /**
     * Select recent transaction filter from Transaction list screen
     * @throws Exception
     */
    @QAFTestStep
    @When("Select transactions from \"(.+)\" using the transaction filter")
    public void selectRecentTransactionsFromFilter(String filterMonth) throws Exception {
        Logger.logAction("Selecting recent transactions from transaction filter");
        clickButtonByLabel(filterRecentTransactions);
        waitForElementToLoadByLocator(CommonFunctionsMobile.closeButtonLocator);
        clickButtonByLabel(filterMonth);
        waitForTransactionListScreenToLoad();
        waitForElementToLoadByLocator(filterTransactionsLocator);
    }

    /**
     * Select recent transaction filter from Transaction list screen
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify recent transactions and select transaction filter as necessary")
    public void verifyRecentTransactionsAndSelectFilter() throws Exception {
        verifyAndSelectTransactionFilter();
    }

    /**
     * Check for recent transactions and select transactions filter by index
     * @throws Exception
     */
    private void verifyAndSelectTransactionFilter() throws Exception {
        int filterIndex = 2;
        Logger.logAction(String.format("Verify recent transactions, and select 'Transaction filter' in case recent transactions are not available"));

        List<WebElement> listOfTransactions = getTransactionListElementsDisplayedOnScreen();
        for(int i = 0; i < 3; i++) {
            if (listOfTransactions.size() < 4) {
                clickElementByXPath(filterLocator);
                waitForElementToLoadByLocator(CommonFunctionsMobile.closeButtonLocator);
                findElementAndClickByClassNameAndIndex(CommonFunctionsMobile.buttonClassLocator, filterIndex);
                waitForTransactionListScreenToLoad();
                waitForElementToLoadByLocator(filterTransactionsLocator);
                listOfTransactions = getTransactionListElementsDisplayedOnScreen();
                filterIndex++;
            } else {
                Logger.logComment("Transaction List screen has displayed transactions more than 4, hence good to proceed to dispute a transaction");
                break;
            }
        }
    }

    /**
     * Select transaction from transaction list screen
     */
    @QAFTestStep
    @Then("Select a transaction from transaction list screen")
    public void selectTransactionFromTransactionList() throws Exception {
        Logger.logAction("Select a transaction from Transaction list screen");

        //TODO: Below method is added to close the Card not activated popup, commenting out for now and but will need to enable in case nightly scripts fails
//        checkAndCloseCardNotActivatedPopUp();

        //TODO: Selecting transaction by index, in future can make this logic dynamic
        int index = 2;  //Transaction to select from the list
        selectTransactionByIndex(index);
    }

    /**
     * Select transaction by given index
     * @param index - index of the transaction to select
     * @throws Exception
     */
    private void selectTransactionByIndex(int index) throws Exception {
        Logger.logComment("Select transaction by Index: " + index);
        scrollDown(1);
        List<WebElement> listOfTransactions = getTransactionListElementsDisplayedOnScreen();
        transactionDescription = listOfTransactions.get(index).getText();
        Logger.logComment(String.format("Transaction description to select: %s", transactionDescription));
        scrollToElement(listOfTransactions.get(index));
        listOfTransactions.get(index).click();
        waitForElementToLoadByLocator(CommonFunctionsMobile.backButtonLocator);
    }

    /**
     * Get list of transaction records displayed on list screen
     * @return  - returns list of transaction records
     * @throws Exception
     */
    private List<WebElement> getTransactionListElementsDisplayedOnScreen() throws Exception {
        refreshDOM();
        List<WebElement> transactionRecords = findElementsByClassName(CommonFunctionsMobile.buttonClassLocator);
        //remove first 4 elements which are not transactions
        for(int j = 0; j < 4; j++) {
            transactionRecords.remove(0);
        }
        // Remove last 3 buttons which are on top of list and last 3 buttons that are located on tab bar
        for (String button : CommonFunctionsMobile.tabBarMenu) {
            transactionRecords.remove(transactionRecords.size() - 1);
        }
        return transactionRecords;
    }

    /**
     * Verify transaction information displayed under transaction details screen are correct
     */
    @QAFTestStep
    @Then ("Transaction details screen displayed screen as expected")
    public void verifyTransactionDetailsScreen() throws Exception {
        Logger.logAction("Verify Transaction details screen displayed screen as expected");
        String transactionDetailMerchantName, transactionDetailTransactionDate, transactionDetailPostedDate, transactionDetailCreditCardNumber, transactionDetailAmount;
        printDOMtoLog();
        transactionDetailCreditCardNumber = getWebElementText(creditCardChargedLocator);
        dispute.setCreditCardNumber(transactionDetailCreditCardNumber);

        transactionDetailCreditCardNumber = transactionDetailCreditCardNumber.replace("-", "");
        Assert.assertTrue(accountNumber.equalsIgnoreCase(transactionDetailCreditCardNumber), String.format("Credit card charged on transaction details screen: (`%s`), is not as expected from transaction list: (`%s`)", transactionDetailCreditCardNumber, accountNumber));

        transactionDetailMerchantName = getWebElementText(merchantNameTDLocator);
        Assert.assertTrue(transactionDescription.contains(transactionDetailMerchantName), String.format("Merchant name on transaction details screen: (`%s`), is not as expected from transaction list: (`%s`)", transactionDetailMerchantName, transactionDescription));
        dispute.setMerchantName(transactionDetailMerchantName);

        transactionDetailAmount = getWebElementText(transactionAmountTDLocator);
        Assert.assertTrue(transactionDescription.contains(transactionDetailAmount), String.format("transaction amount displayed on transaction details screen: (`%s`), is not as expected from transaction list: (`%s`)", transactionDetailAmount, transactionDescription));
        dispute.setDisputeAmount(transactionDetailAmount);

        transactionDetailTransactionDate = getWebElementText(transactionDateTDLocator).toUpperCase();
        Assert.assertTrue(transactionDescription.contains(transactionDetailTransactionDate), String.format("Transaction date on transaction details screen: (`%s`), is not as expected from transaction list: (`%s`)", transactionDetailTransactionDate, transactionDescription));
        dispute.setTransactionDate(transactionDetailTransactionDate);

        //Need to store 'transactionDetailPostedDate' into dispute data object
        transactionDetailPostedDate = getWebElementText(postedDateTDLocator).toUpperCase();
        dispute.setPostedDate(transactionDetailPostedDate);

        //Since posted date is not available in transaction list screen to compare against added below code as a workaround comparision
        if(transactionDetailPostedDate.length() < 13 && transactionDetailPostedDate.length() > 10){
            Logger.logComment(String.format("Posted date on transaction details screen: (`%s`), is displayed in proper format", transactionDetailPostedDate));
        } else {
            Logger.logWarning(String.format("Posted date on transaction details screen: (`%s`), is NOT displayed correctly, please check manually", transactionDetailPostedDate));
        }
    }

    /**
     * return formatted account number received from transaction list screen
     * @param accountNumber - unformatted account number
     * @return
     */
    private String getAccountNumber(String accountNumber) {
        accountNumber = accountNumber.substring(15, accountNumber.length());
        accountNumber = accountNumber.replace(" ", "");
        return accountNumber;
    }

    /**
     * Select a transaction for dispute and verify dispute reasons screen
     */
    @QAFTestStep
    @Given("Select a transaction and verify dispute reasons screen")
    public void selectDisputableTransactionAndVerifyDisputeReasons() throws Exception {
        Logger.logAction("Select a transaction and verify dispute reasons list is displayed as expected");
        verifyRecentTransactionsAndSelectFilter();
        selectTransactionFromTransactionList();
        verifyTransactionDetailsScreen();
        disputeForm.selectDisputeThisTransactionLink();
        disputeForm.verifyDisputeReasons();
    }
}
