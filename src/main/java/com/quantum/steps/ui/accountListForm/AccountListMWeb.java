package com.quantum.steps.ui.accountListForm;

import com.quantum.interfaces.AccountListInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class AccountListMWeb  extends PageObject_Base implements AccountListInterface {

    private static String fromAccountLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.SendMoney.fromYourAccount);
    private static String fromAccountTitleLocator = String.format("//*[contains(@aria-label,'%s')]", LocaleMobile.SendMoney.sendMoneyAccountListTitle);

    private static String yourDepositAccountLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.RequestMoney.yourDepositAccount);
    private static String yourDepositAccountTitleLocator = String.format("//*[contains(@aria-label,'%s')]", LocaleMobile.RequestMoney.requestMoneyAccountListTitle);

    private static String toYourAccountLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.AutoDeposit.autoDepositAccountLabel);
    private static String toYourAccountTitleLocator = String.format("//*[contains(@aria-label,'%s')]", LocaleMobile.AutoDeposit.autoDepositAccountsLabel);
    private static String receiveMoneyAccountTitleLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.ReceiveMoney.formAccountLabel);
    private static String fulFillMoneyAccountTitleLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.FulFillMoney.formAccountLabel);

    private static String accountInFormLocator = String.format("//*[contains(@class,'%s')]", CommonFunctionsMWeb.classLine1);
    private static String accountInAutoDepositFormLocator = String.format("//*[contains(text(), '%s')]/following-sibling::*]", LocaleMobile.AutoDeposit.autoDepositAccountLabel);

    @Override
    public void selectAccountByName(String accountName) throws Exception {
        findElementAndClickByText(accountName);
        eTransfer.waitForEMTScreenToLoad();
        verifyAccountSelectedInListShownInForm(accountName);

        // We verify accounts selected only in the Money Transfer and Money Request flow.
        if (eTransfer.isMoneyTransfer()) {
            moneyTransfer.setAccount(accountName);
        }
        else if (eTransfer.isMoneyRequest()) {
            moneyRequest.setAccount(accountName);
        }
        else {
            Logger.logWarning("Not setting account selection since we are not interested at the moment !!!");
        }
    }

    @Override
    public void verifyAccountSelectedInListShownInForm(String expectedAccount) throws Exception {
        String accountInForm;
        if (eTransfer.isMoneyTransfer() || eTransfer.isMoneyRequest()) {
            accountInForm = getElementTextByXPath(accountInFormLocator);
        }
        else if (eTransfer.isAutoDepositRegistration()) {
            accountInForm = getElementTextByXPath(String.format("//*[contains(text(), '%s')]", expectedAccount));
        } else {
            return;
        }
        Assert.assertEquals(accountInForm, expectedAccount, String.format("Account in form '%s' does NOT match account selected from list '%s'", accountInForm, expectedAccount));
    }

    @Override
    public void navigateToAccountSelection() throws Exception {
        navigateToAccountListViaEMTForm();
    }

    @Override
    public void navigateToAccountListAndSelectAccountByIndex(int index) throws Exception {
        Logger.logAction(String.format("Navigate to account list and select account by index: %s", index));
        navigateToAccountListViaEMTForm();
        selectAccountByIndex(index);
    }

    @Override
    public void selectAccountByRandomIndex() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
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
        // Index in parameter will be > 1. E.g index = 1,2,3.... However, real index = 0,1,2...
        index = index - 1;
        // Checking if the index is greater than available AccountList in list
        if (index > accountList.size()) {
            throw new Exception(String.format("Index %d is greater than total available Account %d", index, accountList.size()));
        }
        accountName = accountList.get(index);
        selectAccountByName(accountName);
    }

    @Override
    public void waitForAccountsListToLoad() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public String getAccountValueInForm(String rawAccountValueInForm) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public String getAccountValueInList(String rawAccountValueInList) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    /**
     * Via an EMT form i.e Send Money / Request Money / Auto Deposit Registration etc; Navigate to Account List
     * @throws Exception
     */
    private void navigateToAccountListViaEMTForm() throws Exception {
        Logger.logAction("Navigate to Account List via Form");
        if(eTransfer.isMoneyTransfer()) {
            findElementAndClickByXpath(fromAccountLocator);
            waitForElementToLoadByLocator(fromAccountTitleLocator);
        } else if(eTransfer.isMoneyRequest()) {
            findElementAndClickByXpath(yourDepositAccountLocator);
            waitForElementToLoadByLocator(yourDepositAccountTitleLocator);
        } else if(eTransfer.isAutoDepositRegistration()) {
            findElementAndClickByXpath(toYourAccountLocator);
            waitForElementToLoadByLocator(toYourAccountTitleLocator);
        } else if (eTransfer.isReceiveMoney()) {
            findElementAndClickByXpath(toYourAccountLocator);
            waitForElementToLoadByLocator(receiveMoneyAccountTitleLocator);
        } else if (eTransfer.isFulFillRequest()) {
            findElementAndClickByXpath(fromAccountLocator);
            waitForElementToLoadByLocator(fulFillMoneyAccountTitleLocator);
        }
        else {
            Logger.logWarning(String.format("This transaction type %s is not supported", eTransfer.getEMTTransactionType()));
            throw new Exception(String.format("This transaction type %s is not supported", eTransfer.getEMTTransactionType()));
        }
    }

    /**
     * Get the Account list
     * @return String List of Account
     * @throws Exception
     */
    private List<String> getAccountList() throws Exception {
        Logger.logAction("Get Account list");
        //Get the list of buttons in page
        List<WebElement> allAccounts = findElementsBy(By.className(CommonFunctionsMWeb.classText1));
        Logger.logComment(String.format("Total number of accounts found = %d", allAccounts.size()));

        List<String> accountList = new ArrayList<>();
        for (WebElement account : allAccounts) {
            Logger.logComment(String.format("Elements are : %s", account.getText()));
            //Get the list of Account Names from the Account List
            accountList.add(account.getText());
        }
        return accountList;
    }
}
