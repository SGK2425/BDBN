//Created by Roland Castelino - 18th March 2020
package com.quantum.interfaces;

public interface AccountListInterface {

    /**
     * To select a Account from the list by name. Should be used in all EMT forms
     * @param accountName - String Account full name / partial name / email id
     * @throws Exception
     */
    void selectAccountByName(String accountName) throws Exception;

    /**
     * To verify the Account value available in list and in the Request money Form are exactly the same
     * @param rawAccountListText - String Account value available in Account List
     * @throws Exception
     */
    void verifyAccountSelectedInListShownInForm(String rawAccountListText) throws Exception;

    /**
     * Navigate to the Account list and verify accounts list is loaded successfully
     * @throws Exception
     */
    void navigateToAccountSelection() throws Exception;

    /**
     * Navigate to the Account list and select an Account by Index
     * @param index - index of account to be selected
     * @throws Exception
     */
    void navigateToAccountListAndSelectAccountByIndex(int index) throws Exception;

    /**
     * Select a Random Account from Request Money Account List
     * @throws Exception
     */
    void selectAccountByRandomIndex() throws Exception;

    /**
     * Select a Account by Index
     * @param index is >=1 . Should be less than total available Account, else will throw exception
     * @throws Exception
     */
    void selectAccountByIndex(int index) throws Exception;

    /**
     * To get all elements in Choosing Account List is loaded
     * @throws Exception
     */
    void waitForAccountsListToLoad() throws Exception;

    /**
     * To get the Account value available in Request Money Form and Format it
     * @param rawAccountValueInForm - String Account value available in RequestMoney Form
     * @throws Exception
     */
    String getAccountValueInForm(String rawAccountValueInForm) throws Exception;

    /**
     * To get the Account value available in List and Format it
     * @param rawAccountValueInList - String Account value available in Account List
     * @throws Exception
     */
    String getAccountValueInList(String rawAccountValueInList) throws Exception;
}
