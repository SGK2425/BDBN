/**
 * Accounts list related mobile methods to be defined in here. Created by Roland Castelino - 18th March 2020
 */
package com.quantum.steps.ui.accountListForm;

import com.quantum.interfaces.AccountListInterface;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMobile;
import com.quantum.steps.ui.emt.autoDeposit.form.AutoDepositFormBase;
import com.quantum.steps.ui.emt.requestMoney.form.RequestMoneyFormMWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.*;

public class AccountListMobile  extends PageObject_Base implements AccountListInterface {
    private static String sendMoneyAccountListTitle = LocaleMobile.SendMoney.sendMoneyAccountListTitle;
    private static String requestMoneyAccountListTitle = LocaleMobile.RequestMoney.requestMoneyAccountListTitle;
    private static String sendMoneyFromAccount = LocaleMobile.SendMoney.fromYourAccount;
    protected static String sendMoneyAccount = LocaleMobile.SendMoney.fromAccount;
    private static String registerForAutoDepositTitle = LocaleMobile.AutoDeposit.registerForAutoDepositTitle;
    private static String autoDepositAccountListTitle = LocaleMobile.AutoDeposit.autoDepositAccountsLabel;

    private static String sendMoneyAccountListTitleLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, sendMoneyAccountListTitle);
    private static String requestMoneyAccountListTitleLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, requestMoneyAccountListTitle);
    private static String autoDepositAccountListTitleLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, autoDepositAccountListTitle);
    private static String fromAccountLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, sendMoneyFromAccount);
    public static String sendMoneyAccountLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, sendMoneyAccount);
    public static String registerForAutoDepositTitleLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, registerForAutoDepositTitle);



    @Override
    public void selectAccountByName(String accountName) throws Exception {
        String accountLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, accountName);
        Logger.logComment(String.format("account locator is: %s", accountLocator));

        String rawAccountListText = findElementByXpath(accountLocator).getText();
        Logger.logAction(String.format("Raw Account value in List is: %s", rawAccountListText));

        // Select Account from list and wait for form to load
        scrollToElementByLocAndClick(accountLocator);
        eTransfer.waitForEMTScreenToLoad();

        // We verify accounts selected only in the Money Transfer and Money Request flow.
        if (eTransfer.isMoneyTransfer()) {
            verifyAccountSelectedInListShownInForm(rawAccountListText);
            moneyTransfer.setAccount(getAccountValueInList(rawAccountListText));
        }
        else if (eTransfer.isMoneyRequest()) {
            verifyAccountSelectedInListShownInForm(rawAccountListText);
            moneyRequest.setAccount(getAccountValueInList(rawAccountListText));
        }
        else {
            Logger.logWarning("Not verifying account selection since we are not interested at the moment !!!");
        }
    }

    @Override
    public void verifyAccountSelectedInListShownInForm(String rawAccountListText) throws Exception {
        Logger.logAction(String.format("Verify if Account Selected in the List '%s' is shown in form", rawAccountListText));
        String rawAccountFormText;

        // Verify Account Selected from list and shown in form are the same
        if (eTransfer.isMoneyTransfer()) {
            rawAccountFormText = findElementByXpath(fromAccountLocator).getText();
            Logger.logAction(String.format("Raw Account value in Send Money Form is: %s", rawAccountFormText));
        } else if (eTransfer.isMoneyRequest()) {
            rawAccountFormText = findElementByXpath(RequestMoneyFormMWeb.depositAccountLocator).getText();
            Logger.logAction(String.format("Raw Account value in Request Money Form is: %s", rawAccountFormText));
        } else {
            throw new Exception(String.format("Transaction Type not recognized: %s", eTransfer.getEMTTransactionType()));
        }

        String accountValueInList = getAccountValueInList(rawAccountListText);
        String accountValueInForm = getAccountValueInForm(rawAccountFormText);
        Assert.assertTrue(accountValueInList.equals(accountValueInForm), String.format("Account value in List (`%s`), does not match with expected Account value in form ,(`%s`)", accountValueInList, accountValueInForm));
    }

    @Override
    public void navigateToAccountSelection() throws Exception {
        findElementAndClickByXpath(RequestMoneyFormMWeb.depositAccountLocator);
        waitForAccountsListToLoad();
    }

    @Override
    public void navigateToAccountListAndSelectAccountByIndex(int index) throws Exception {
        Logger.logAction(String.format("Navigate to account list and select account by index: %s", index));
        navigateToAccountListViaEMTForm();
        selectAccountByIndex(index);
        eTransfer.waitForEMTScreenToLoad();
    }

    @Override
    public void selectAccountByRandomIndex() throws Exception {
        List<String > AccountList = getAccountList();
        String accountValue;
        Random randomAccountIndex = new Random();
        accountValue = AccountList.get(randomAccountIndex.nextInt(AccountList.size()));
        selectAccountByName(accountValue);
    }

    @Override
    public void selectAccountByIndex(int index) throws Exception {
        Logger.logAction(String.format("Select a Account by index: %d", index));
        List<String > accountList = getAccountList();
        String accountName;
        // if index is 0 then makes it to 1
        if (index == 0) {
            index = 1;
        }
        // Checking if the index is greater than available AccountList in list
        if (index > accountList.size()) {
            throw new Exception(String.format("Index %d is greater than total available Account %d", index, accountList.size()));
        }
        // Index in parameter will be > 1. E.g index = 1,2,3.... However, real index = 0,1,2...
        index = index - 1;
        accountName = accountList.get(index);
        selectAccountByName(accountName);
    }

    @Override
    public String getAccountValueInForm(String rawAccountValueInForm) throws Exception {
        //From your account Chequing dash 3 8 2 5 Current balance nine thousand eight hundred fifty—six dollars and thirty—five cents
        //De mon compte Chèques - 3 8 2 5 Solde actuel neuf mille huit cent cinquante—neuf dollars et quarante—deux cents

        String accountValueInForm;
        String[] totalAccountValue;
        Logger.logComment(String.format("rawAccountValueInForm from form is: %s ", rawAccountValueInForm));
        accountValueInForm = rawAccountValueInForm.split(LocaleBase.Commons.accountSplitByAccount)[1];
        if(eTransfer.isMoneyRequest()){
            //Votre compte de dépôt Chèques - 3 8 2 5 Solde actuel neuf mille deux cent soixante-dix—un dollars et quatre-vingts—six cents
            accountValueInForm = rawAccountValueInForm.split(LocaleMobile.RequestMoney.accountSplitByAccount)[1];
        }
        accountValueInForm = accountValueInForm.split(LocaleBase.Commons.accountSplitByCurrent)[0];
        totalAccountValue = accountValueInForm.split(LocaleBase.Commons.accountDelimiterDash);
        totalAccountValue[1] = totalAccountValue[1].replace(" ", "").substring(0, 4);
        accountValueInForm = totalAccountValue[0] + " - " + totalAccountValue[1].substring(0, 4);

        return accountValueInForm;   //Chequing - 9968
    }

    /**
     * To get the Account value available in List and Format it
     * @param rawAccountValueInList - String Account value available in Account List
     * @throws Exception
     */
    @Override
    public String getAccountValueInList(String rawAccountValueInList) throws Exception {
        String[] accountValueInList;
        //Chequing dash 3 8 2 5 nine thousand seven hundred thirty-nine dollars and twenty-five cents Available balance: Unavailable

        accountValueInList = rawAccountValueInList.split(LocaleBase.Commons.accountDelimiterDash);
        String accountNumber = (accountValueInList[1].replaceAll(" ", "")).substring(0, 4);

        // Chequing - 3825
        accountNumber = accountValueInList[0] + " - " + accountNumber;
        Logger.logAction(String.format("accountValueInList is (`%s`)",accountNumber));

        Logger.logAction(String.format("accountType is (`%s`)",accountValueInList[0]));
        return accountNumber;     // Chequing - 9968
    }

    @Override
    public void waitForAccountsListToLoad() throws Exception {
        Logger.logAction("Wait for Account Screen to load after selecting Choose Account");
        refreshDOM();

        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + AutomationData.WAIT_TIME_30_MS);
        while (true) {
            int  noOfButtons = getDriver().findElements(By.className(CommonFunctionsMobile.buttonClassLocator)).size();
            // Check whether number of buttons is greater than default i.e > 2
            if(noOfButtons > 1) {
                break;
            }
            if (new Date().after(timeToWaitUntil))  {
                Logger.logWarning(String.format("Element(`%s`) didn't load in %d milliseconds. Throwing an exception now",CommonFunctionsMobile.buttonClassLocator,AutomationData.WAIT_TIME_30_MS));
                throw new Exception(
                        String.format("Element(`%s`) did not load. This could have happened for a number of reasons. Usually, an error or " +
                                "pop-up blocked the access to the screen. It's also possible the environment is down / encountering outages", CommonFunctionsMobile.buttonClassLocator));
            }
        }
    }


    /**
     * Get the Account list
     * @return String List of Account
     * @throws Exception
     */
    private List<String> getAccountList() throws Exception {
        Logger.logAction("Get Account list");
        refreshDOM();
        //Get the list of buttons in page
        List<WebElement> allButtonElements = getDriver().findElements(By.className(CommonFunctionsMobile.buttonClassLocator));
        Logger.logComment(String.format("Total number of class elements: %s = %d", CommonFunctionsMobile.buttonClassLocator, allButtonElements.size()));

        List<String> accountList = new ArrayList<>();
        for (WebElement element : allButtonElements) {
            Logger.logComment(String.format("Elements are : %s", element.getText()));
            //Get the list of Account Names from the Account List
            if (!element.getText().contains(LocaleBase.Commons.back)){
                Logger.logComment(String.format("Elements name are as follows: %s", element.getText()));
                accountList.add(element.getText());
                Logger.logComment(String.format("Total Number of Accounts available: %s", accountList.size()));
            }
        }
        return accountList;
    }

    /**
     * Via an EMT form i.e Send Money / Request Money / Auto Deposit Registration etc; Navigate to Account List
     * @throws Exception
     */
    private void navigateToAccountListViaEMTForm() throws Exception {
        Logger.logAction("Navigate to Account List via Form");
        if(eTransfer.isMoneyTransfer()) {
            findElementAndClickByLoc(fromAccountLocator);
            waitForElementToLoadByLocator(sendMoneyAccountLocator);
        } else if(eTransfer.isMoneyRequest()) {
            waitForElementToLoadByLocator(RequestMoneyFormMWeb.depositAccountLocator);
            findElementAndClickByXpath(RequestMoneyFormMWeb.depositAccountLocator);
        } else if(eTransfer.isAutoDepositRegistration()) {
            scrollAndSelectButtonByName(AutoDepositFormBase.autoDepositAccountLabel);
        }
        else {
            Logger.logWarning(String.format("This transaction type %s is not supported", eTransfer.getEMTTransactionType()));
            throw new Exception(String.format("This transaction type %s is not supported", eTransfer.getEMTTransactionType()));
        }
        waitForAccountsListToLoad();
    }

    /**
     * Check if Account List is loaded
     * @return true if Account list is loaded else false
     * @throws Exception
     */
    private boolean isAccountListLoaded() throws Exception {
        Logger.logAction("Checking if Account List is loaded");
        refreshDOM();
        boolean isAccountList = false;
        if(eTransfer.isMoneyTransfer()) {
            isAccountList = isElementExistsByXpath(sendMoneyAccountListTitleLocator);
        } else if(eTransfer.isMoneyRequest()) {
            isAccountList = isElementExistsByXpath(requestMoneyAccountListTitleLocator);
        } else if(eTransfer.isAutoDepositRegistration()) {
            isAccountList = isElementExistsByXpath(autoDepositAccountListTitleLocator);
        }
        return isAccountList;
    }
}
