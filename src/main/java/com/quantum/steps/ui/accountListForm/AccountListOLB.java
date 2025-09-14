/**
 * Accounts list related olb methods to be defined in here. Created by Roland Castelino - 18th March 2020
 */
package com.quantum.steps.ui.accountListForm;


import com.quantum.interfaces.AccountListInterface;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsOLB;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class AccountListOLB  extends PageObject_Base implements AccountListInterface {

    //************************************* OLB Locators ***************************************************//
    protected static  String sendEmtAccountDropdownID = "etAccToDebit";
    protected static  String sendEmtAccountToDebitMenuID = "etAccToDebit_menu";
    protected static  String cancelEmtAccountDropdownID = "etAccToCredit";
    protected static  String cancelEmtAccountToDebitMenuID = "etAccToCredit_menu";
    protected static  String requestMoneyAccountDropdownID = "etAccToDebit";
    protected static  String requestMoneyAccountToDebitMenuID = "etAccToDebit_menu";
    protected static  String autoDepositRegistrationAccountDropdownID = "etADR_AccountSelect";
    protected static  String autoDepositRegistrationAccountMenuID = "etADR_AccountSelect_menu";

    @Override
    public void selectAccountByName(String accountName) throws Exception {
        findAndClickElementWithXpathUsingText(accountName.split(" ")[0]);
        if(eTransfer.isMoneyRequest()) {
            moneyRequest.setAccount(accountName);
        } else if(eTransfer.isMoneyTransfer()) {
            moneyTransfer.setAccount(accountName);
        }
    }

    @Override
    public void verifyAccountSelectedInListShownInForm(String rawAccountListText) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void navigateToAccountSelection() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void navigateToAccountListAndSelectAccountByIndex(int index) throws Exception {
        Logger.logAction(String.format("Navigate to account list and select account by index: %s", index));
        selectAccountByIndex(index);
    }

    @Override
    public void selectAccountByRandomIndex() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectAccountByIndex(int index) throws Exception {
        List<String> accountsList = getAccountList();
        String account;
        // User input is 1,2,3... and real index is 0,1,2...
        if (index == 0) {
            index = index + 1;
        }
        // Checking if the index is greater than available contacts in list
        if (index > accountsList.size()) {
            throw new Exception(String.format("Index %d is greater than total available contacts %d", index, accountsList.size()));
        }
        // Index in parameter will be > 1. E.g index = 1,2,3.... However, real index = 0,1,2...
        account = accountsList.get(index);
        selectAccountByName(account);
    }

    @Override
    public void waitForAccountsListToLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public String getAccountValueInForm(String rawAccountValueInForm) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public String getAccountValueInList(String rawAccountValueInList) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    /**
     * Get the Account list
     * @return String List of Account
     * @throws Exception
     */
    private List<String> getAccountList() throws Exception {
        String accountDropdownID = null;
        String accountToDebitMenuID = null;

        // Setting accounts dropdown id based on the transaction type
        if (eTransfer.isCancelETransfer()) {
            accountDropdownID = cancelEmtAccountDropdownID;
            accountToDebitMenuID = cancelEmtAccountToDebitMenuID;
        } else if (eTransfer.isMoneyTransfer()) {
            accountDropdownID = sendEmtAccountDropdownID;
            accountToDebitMenuID = sendEmtAccountToDebitMenuID;
        } else if (eTransfer.isMoneyRequest()) {
            accountDropdownID = requestMoneyAccountDropdownID;
            accountToDebitMenuID = requestMoneyAccountToDebitMenuID;
        } else if (eTransfer.isAutoDepositRegistration()) {
            accountDropdownID = autoDepositRegistrationAccountDropdownID;
            accountToDebitMenuID = autoDepositRegistrationAccountMenuID;
        }

        findElementAndClickByID(accountDropdownID);
        WebElement element = findElementByID(accountToDebitMenuID);
        List<WebElement> listOfAccountElements = element.findElements(By.tagName("tr"));

        List<String> accountsList = new ArrayList<>();
        // To add all account names to the accounts list
        for (WebElement ele : listOfAccountElements) {
            accountsList.add(ele.getText().replaceAll(CommonFunctionsOLB.htmlSpaces, ""));
        }
        Logger.logComment(String.format("Number of accounts found: '%s'",listOfAccountElements.size()));
        return accountsList;
    }
}
