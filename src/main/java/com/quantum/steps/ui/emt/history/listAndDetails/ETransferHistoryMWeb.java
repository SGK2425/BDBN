package com.quantum.steps.ui.emt.history.listAndDetails;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.Logger;
import com.quantum.steps.transactions.MoneyRequestTransactions;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class ETransferHistoryMWeb extends ETransferHistoryBase {

    private static String historyHelperTextLocator = "//*[(@class = 'message')]";
    private static String emtTransactionsLocator = "//*[contains(@class, 'emt')]";
    private static String emtTransactionsListAmountLocator = ".//*[contains(@class, 'right')]";
    private static String emtTransactionsListNameLocator = ".//*[contains(@class, 'line1')]";

    private static String nameLocator = "//*[contains(@class, 'line')]";
    private static String statusLocator = "//*[contains(@class, 'status-text')]";
    private static String eTransferDetailsTitleLocator = String.format("//*[(text() = '%s')]", LocaleMobile.EMTHistory.eTransferDetailsTitle);
    private static String requestMoneyDetailsTitleLocator = String.format("//*[(text() = '%s')]", LocaleMobile.EMTHistory.requestDetailsTitle);
    private static String detailItemLocator = "//*[contains(@class, 'detail-item')]";
    private static String confirmationNumberLocator = String.format("%s[last()]", detailItemLocator);
    private static String detailStatusLocator = "//*[contains(@class, 'value-status')]";
    private static String detailButtonLocator = String.format("//*[contains(@class, '%s')]", CommonFunctionsMWeb.classLink);
    private static String cancelRequestLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.EMTHistory.btnConfirmCancel);


    @Override
    public String getConfirmationNumber() throws Exception {
        String confirmationNumber = findElementByXpath(confirmationNumberLocator).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim();
        return confirmationNumber;
    }

    @Override
    public void cancelMoneyTransfersSent() throws Exception {
        String emtConfirmationNumber;

        ArrayList<String> listAllConfirmationNumbers = moneyTransfer.getAllConfirmationNumbersToBeCancelled();

        List<WebElement> moneySentTransactions = getEMTListElementsDisplayedOnScreen();

        // Loop through all transactions on Screen
        for (int i = 0; i < moneySentTransactions.size(); i++) {

            // Check if pending transactions available for cancel. If not, then we can break the loop.
            if (listAllConfirmationNumbers.size() == 0) {
                Logger.logComment("There are No More Send Money transactions to be cancelled.");
                break;
            }

            // Get status on List Screen and navigate to Details screen
            moneySentTransactions = getEMTListElementsDisplayedOnScreen();
            String listStatus = findElementsBy(By.xpath(statusLocator)).get(i).getText().trim();
            moneySentTransactions.get(i).click();
            waitForElementToLoadByLocator(eTransferDetailsTitleLocator);

            // Get confirmation number from Details screen
            emtConfirmationNumber = getConfirmationNumber();
            Logger.logComment(String.format("Confirmation number to delete is: %s", emtConfirmationNumber));

            // Check if transaction confirmation number is from our list of transactions sent in current session
            if (listAllConfirmationNumbers.contains(emtConfirmationNumber)) {

                // Cancel Money Transfer with confirmation number
                verifyAndCancelMoneyTransfer(emtConfirmationNumber, listStatus);

                Logger.logComment(String.format("Cancelled eTransfer with Confirmation#: '%s'", emtConfirmationNumber));
                listAllConfirmationNumbers.remove(emtConfirmationNumber);
            } else {
                Logger.logWarning(String.format("Money Transfer / Send Money transaction found but confirmation number '%s' does NOT match list '%s, " +
                        "trying a different transaction", emtConfirmationNumber, listAllConfirmationNumbers));
            }

            // Navigate back to History List
            common.selectBack();
            waitForMoneySentCategoryListToLoad();

            // need to refresh dom since appium does not find updated list
            refreshDOM();
        }

        // Check if all pending transactions from this session are deleted
        if ((listAllConfirmationNumbers.size() > 0) && (moneyTransfer.getCountOfPendingMoneyTransfers() > 0)) {
            Logger.logWarning(String.format("We are NOT able to Cancel few transactions. Details from List - '%s'  <-- and -->  Money Transfer Object %s", listAllConfirmationNumbers, moneyTransfer.getPendingTransactions().toJSONString()));
            throw new Exception(String.format("Could NOT delete %s", listAllConfirmationNumbers));
        }
    }

    @Override
    public void cancelMoneyRequestsSent() throws Exception {
        String emtConfirmationNumber;

        ArrayList<String> listAllConfirmationNumbers = moneyRequest.getAllConfirmationNumbersToBeCancelled();

        List<WebElement> moneyRequestTransactions = getEMTListElementsDisplayedOnScreen();

        // Loop through all transactions on Screen
        for (int i = 0; i < moneyRequestTransactions.size(); i++) {

            // Check if pending transactions available for cancel. If not, then we can break the loop.
            if (listAllConfirmationNumbers.size() == 0) {
                Logger.logComment("There are No More Money Request transactions to be cancelled.");
                break;
            }

            // Get status on List Screen and navigate to Details screen
            moneyRequestTransactions = getEMTListElementsDisplayedOnScreen();
            String listStatus = findElementsBy(By.xpath(statusLocator)).get(i).getText().trim();
            moneyRequestTransactions.get(i).click();
            waitForElementToLoadByLocator(requestMoneyDetailsTitleLocator);

            // Get confirmation number from Details screen
            emtConfirmationNumber = getConfirmationNumber();
            Logger.logComment(String.format("Confirmation number to delete is: %s", emtConfirmationNumber));

            // Check if transaction confirmation number is from our list of transactions sent in current session
            if (listAllConfirmationNumbers.contains(emtConfirmationNumber)) {

                // Cancel Money Request with confirmation number
                verifyAndCancelMoneyRequest(emtConfirmationNumber, listStatus);

                Logger.logComment(String.format("Cancelled Money Request with Confirmation#: '%s'", emtConfirmationNumber));
                listAllConfirmationNumbers.remove(emtConfirmationNumber);
            } else {
                Logger.logWarning(String.format("Money Request transaction found but confirmation number '%s' does NOT match list '%s, " +
                        "trying a different transaction", emtConfirmationNumber, listAllConfirmationNumbers));
            }

            // Navigate back to History List
            common.selectBack();
            waitForMoneyRequestedCategoryListToLoad();

            // need to refresh dom since appium does not find updated list
            refreshDOM();
        }

        // Check if all pending transactions from this session are deleted
        if ((listAllConfirmationNumbers.size() > 0) && (moneyRequest.getCountOfPendingMoneyRequests() > 0)) {
            Logger.logWarning(String.format("We are NOT able to Cancel few transactions. Details from List - '%s'  <-- and -->  Money Request Object %s", listAllConfirmationNumbers, moneyRequest.getPendingTransactions().toJSONString()));
            throw new Exception(String.format("Could NOT delete %s", listAllConfirmationNumbers));
        }
    }

    @Override
    public void verifyMoneyTransferCancelled(String emtConfirmationNumber) throws Exception {
        Logger.logAction(String.format("Checking if Money Transfer with Confirmation Number '%s' is Cancelled", emtConfirmationNumber));

        String historyConfirmationNumber;
        List<WebElement> moneySentTransactions = getEMTListElementsDisplayedOnScreen();

        // Loop across all EMT transactions in history
        for (int i = 0; i < moneySentTransactions.size(); i++) {
            moneySentTransactions = getEMTListElementsDisplayedOnScreen();
            List<WebElement> transactionStatusList = findElementsBy(By.xpath(statusLocator));

            if (transactionStatusList.get(i).getText().contains(LocaleMobile.EMTHistory.statusCancelled)) {
                moneySentTransactions.get(i).click();
                historyConfirmationNumber = getConfirmationNumber();

                // Check if confirmation number matches with transaction that was cancelled
                if (historyConfirmationNumber.trim().equalsIgnoreCase(emtConfirmationNumber)) {
                    Logger.logComment(String.format("Money Transfer is Cancelled and found in History: %s", emtConfirmationNumber));

                    // Check if status in Money Transfer Object matches with expected status i.e Cancelled
                    JSONObject transaction = moneyTransfer.getTransactionForConfirmationNumber(emtConfirmationNumber);

                    // Check elements on screen match with transaction details
                    // Contact Name / Amount
                    WebElement topDetails = findElementByClassName(CommonFunctionsMWeb.classTopDetails);
                    Assert.assertEquals(topDetails.findElement(By.className(CommonFunctionsMWeb.classTitle)).getText().trim(),
                            transaction.get(moneyTransfer.getContactNameKey()).toString(), "Contact Name in History Details does NOT match with Money Sent");

                    Assert.assertEquals(topDetails.findElement(By.className(CommonFunctionsMWeb.classAmount)).getText().trim(),
                            transaction.get(moneyTransfer.getAmountKey()).toString(), "Amount in History Details does NOT match with Money Sent");

                    // Check if Details in Money Transfer Object matches with status in List and Details
                    // Status / Contact Email
                    List<WebElement> detailElements = findElementsBy(By.xpath(detailItemLocator));
                    Assert.assertEquals(detailElements.get(0).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                            LocaleMobile.EMTHistory.statusText, "Status Label in History Details does NOT match");
                    Assert.assertEquals(getElementTextByXPath(detailStatusLocator).trim(), LocaleMobile.EMTHistory.statusCancelled, "Status in History Details is NOT Cancelled");
                    Assert.assertEquals(transaction.get(moneyTransfer.getStatusKey()).toString(), LocaleMobile.EMTHistory.statusCancelled, "Status in History Details does NOT match with JSON Transaction Object");


                    Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                            LocaleMobile.EMTHistory.contactEmailHeader, "Contact email header in History Details does NOT match");
                    Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                            transaction.get(moneyTransfer.getContactEmailKey()).toString(), "Contact email in History Details does NOT match with Money Sent");

                    // Contact Date
                    Assert.assertEquals(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                            LocaleMobile.EMTHistory.dateHeader, "Date header in History Details does NOT match");
                    Assert.assertFalse(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim().isEmpty(), "Date of transaction in History Details does NOT available");

                    // Transaction Type
                    Assert.assertEquals(detailElements.get(3).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                            LocaleMobile.EMTHistory.moneySentTypeText, "Type of transaction in History Details does NOT match");

                    // Confirmation Number
                    Assert.assertEquals(detailElements.get(4).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                            LocaleMobile.EMTHistory.confirmationNumberHeader, "Confirmation# header in History Details does NOT match");
                    Assert.assertEquals(detailElements.get(4).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                            transaction.get(moneyTransfer.getConfirmationKey()).toString(), "Confirmation# in History Details does NOT match with Money Sent");
                    return;
                } else {
                    Logger.logComment(String.format("Money Transfer confirmation does not match with selected transaction, will go back and select next transaction: %s", emtConfirmationNumber));
                }
                common.selectBack();
                waitForMoneySentCategoryListToLoad();
            }
        }
    }

    @Override
    public void verifyMoneyRequestCancelled(String emtConfirmationNumber) throws Exception {
        Logger.logAction(String.format("Checking if Money Request with Confirmation Number '%s' is Cancelled", emtConfirmationNumber));

        String historyConfirmationNumber;
        List<WebElement> moneyRequestTransactions = getEMTListElementsDisplayedOnScreen();

        // Loop across all EMT transactions in history
        for (int i = 0; i < moneyRequestTransactions.size(); i++) {

            List<WebElement> transactionStatusList = findElementsBy(By.xpath(statusLocator));

            moneyRequestTransactions = getEMTListElementsDisplayedOnScreen();
            if (transactionStatusList.get(i).getText().contains(LocaleMobile.EMTHistory.statusCancelled)) {
                moneyRequestTransactions.get(i).click();
                historyConfirmationNumber = getConfirmationNumber();

                // Check if confirmation number matches with transaction that was cancelled
                if (historyConfirmationNumber.trim().equalsIgnoreCase(emtConfirmationNumber)) {
                    Logger.logComment(String.format("Money Request is Cancelled and found in History: %s", emtConfirmationNumber));

                    // Check if status in Money Request Object matches with expected status i.e Cancelled
                    JSONObject transaction = moneyRequest.getTransactionForConfirmationNumber(emtConfirmationNumber);

                    // Check elements on screen match with transaction details
                    // Contact Name / Amount
                    WebElement topDetails = findElementByClassName(CommonFunctionsMWeb.classTopDetails);
                    Assert.assertEquals(topDetails.findElement(By.className(CommonFunctionsMWeb.classTitle)).getText().trim(),
                            transaction.get(moneyRequest.getContactNameKey()).toString(), "Contact Name in History Details does NOT match with Money Request");

                    Assert.assertEquals(topDetails.findElement(By.className(CommonFunctionsMWeb.classAmount)).getText().trim(),
                            transaction.get(moneyRequest.getAmountKey()).toString(), "Amount in History Details does NOT match with Money Request");

                    // Check if Details in Money Request Object matches with status in List and Details
                    // Status / Contact Email
                    List<WebElement> detailElements = findElementsBy(By.xpath(detailItemLocator));
                    Assert.assertEquals(detailElements.get(0).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                            LocaleMobile.EMTHistory.statusText, "Status Label in History Details does NOT match");
                    Assert.assertEquals(getElementTextByXPath(detailStatusLocator).trim(), LocaleMobile.EMTHistory.statusCancelled, "Status in History Details is NOT Cancelled");
                    Assert.assertEquals(transaction.get(moneyRequest.getStatusKey()).toString(), LocaleMobile.EMTHistory.statusCancelled, "Status in History Details does NOT match with JSON Transaction Object");


                    Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                            LocaleMobile.EMTHistory.contactEmailHeader, "Contact email header in History Details does NOT match");
                    Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                            transaction.get(moneyRequest.getContactEmailKey()).toString(), "Contact email in History Details does NOT match with Money Request");

                    // Date sent
                    Assert.assertEquals(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                            LocaleMobile.EMTHistory.dateSentHeader, "Date header in History Details does NOT match");
                    Assert.assertFalse(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim().isEmpty(), "Date of transaction in History Details does NOT available");

                    // Transaction Type
                    Assert.assertEquals(detailElements.get(3).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                            LocaleMobile.EMTHistory.moneyRequestedTypeText, "Type of transaction in History Details does NOT match");

                    // Confirmation Number
                    Assert.assertEquals(detailElements.get(4).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                            LocaleMobile.EMTHistory.confirmationNumberHeader, "Confirmation# header in History Details does NOT match");
                    Assert.assertEquals(detailElements.get(4).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                            transaction.get(moneyRequest.getConfirmationKey()).toString(), "Confirmation# in History Details does NOT match with Money Request");
                    return;
                } else {
                    Logger.logComment(String.format("Money Request confirmation does not match with selected transaction, will go back and select next transaction: %s", emtConfirmationNumber));
                }
                common.selectBack();
                waitForMoneyRequestedCategoryListToLoad();
            }
        }
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneySent() throws Exception {
        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.categoriesTitle), "History Categories title does NOT match");
        Assert.assertTrue(getElementTextByXPath(historyHelperTextLocator).contains(LocaleMobile.EMTHistory.helperText), "History Categories helper text does NOT match");
        findElementAndClickByText(LocaleMobile.EMTHistory.moneyYouSentOption);
        waitForMoneySentCategoryListToLoad();
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneyRequested() throws Exception {
        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.categoriesTitle), "History Categories title does NOT match");
        Assert.assertTrue(getElementTextByXPath(historyHelperTextLocator).contains(LocaleMobile.EMTHistory.helperText), "History Categories helper text does NOT match");
        findElementAndClickByText(LocaleMobile.EMTHistory.moneyYouRequestedOption);
        waitForMoneyRequestedCategoryListToLoad();
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneyReceived() throws Exception {
        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.categoriesTitle), "History Categories title does NOT match");
        Assert.assertTrue(getElementTextByXPath(historyHelperTextLocator).contains(LocaleMobile.EMTHistory.helperText), "History Categories helper text does NOT match");
        findElementAndClickByText(LocaleMobile.EMTHistory.moneyYouReceivedOption);
        waitForMoneyReceivedCategoryListToLoad();
    }

    @Override
    public void verifyHistoryCategories() throws Exception {
        // check the static text: title, and help text in history categories page
        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.categoriesTitle), "History Categories title does NOT match");
        Assert.assertTrue(getElementTextByXPath(historyHelperTextLocator).contains(LocaleMobile.EMTHistory.helperText), "History Categories helper text does NOT match");

        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.moneyYouSentOption), "History Categories option - money you sent does NOT match");
        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.moneyYouRequestedOption), "History Categories option - money you requested does NOT match");
        //TODO: Commenting this line until v3.5 is released, so all cards see 'Money Received' category.
//        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.moneyYouReceivedOption), "History Categories option - money you received does NOT match");

    }

    @Override
    public void verifyHistoryListAndDetailForMoneySent() throws Exception {
        verifyHistoryCategoriesFor(LocaleMobile.EMTHistory.moneyYouSentOption, LocaleMobile.EMTHistory.moneySentTitle, LocaleMobile.EMTHistory.eTransferDetailsTitle);
    }

    @Override
    public void verifyHistoryListAndDetailForMoneyRequested() throws Exception {
        verifyHistoryCategoriesFor(LocaleMobile.EMTHistory.moneyYouRequestedOption, LocaleMobile.EMTHistory.moneyRequestedTitle, LocaleMobile.EMTHistory.requestDetailsTitle);
    }

    @Override
    public void verifyHistoryListAndDetailForMoneyReceived() throws Exception {
        verifyHistoryCategoriesFor(LocaleMobile.EMTHistory.moneyYouReceivedOption, LocaleMobile.EMTHistory.moneyReceivedTitle, LocaleMobile.EMTHistory.receiveDetailsTitle);
    }


    /**
     * verify category option, then list, and compare name/amount in first list item with detail page, then back
     *
     * @param categoryOption
     * @param categoryListTitle
     * @param categoryDetailTitle
     * @throws Exception
     */
    private void verifyHistoryCategoriesFor(String categoryOption, String categoryListTitle, String categoryDetailTitle) throws Exception {

        // find the category and click
        findElementAndClickByText(categoryOption);
        // wait for the list loaded
        waitForElementToLoadByLocator(emtTransactionsLocator);
        // verify the list page title
        Assert.assertNotNull(findElementByText(categoryListTitle), String.format("list title - %s, does NOT match", categoryListTitle));

        // find first list item, store name and amount, and click
        List<WebElement> historyTransactions = getEMTListElementsDisplayedOnScreen();

        if (historyTransactions.size() == 0) {
            Logger.logComment(String.format("there is no item in history list for %s", categoryOption));
            common.selectBack();
            return;
        }

        String listName = historyTransactions.get(0).findElement(By.xpath(emtTransactionsListNameLocator)).getText().trim();
        String listAmount = historyTransactions.get(0).findElement(By.xpath(emtTransactionsListAmountLocator)).getText().trim();

        historyTransactions.get(0).click();

        // wait detail page to load
        waitForElementToLoadByLocator(detailStatusLocator);

        // check the detail page title
        Assert.assertNotNull(findElementByText(categoryDetailTitle), String.format("detail title - %s, does NOT match", categoryDetailTitle));

        // find name and amount in detail page, then compare
        WebElement topDetails = findElementByClassName(CommonFunctionsMWeb.classTopDetails);
        String detailName = topDetails.findElement(By.className(CommonFunctionsMWeb.classTitle)).getText().trim();
        String detailAmount = topDetails.findElement(By.className(CommonFunctionsMWeb.classAmount)).getText().trim();

        Assert.assertEquals(detailName, listName,
                String.format("Name in History Details does NOT match with list, detail: %s, list: %s", detailName, listName));
        Assert.assertEquals(detailAmount, listAmount,
                String.format("Amount in History Details does NOT match with list, detail: %s, list: %s", detailAmount, listAmount));

        // click back
        common.selectBack();
        // find first item again, and compare name and amount
        List<WebElement> historyTransactions_back = getEMTListElementsDisplayedOnScreen();
        String listNameBack = historyTransactions_back.get(0).findElement(By.xpath(emtTransactionsListNameLocator)).getText().trim();
        String listAmountBack = historyTransactions_back.get(0).findElement(By.xpath(emtTransactionsListAmountLocator)).getText().trim();
        Assert.assertEquals(listNameBack,
                listName, "Contact Name is NOT match when back from detail");
        Assert.assertEquals(listAmountBack,
                listAmount, "Amount is NOT match when back from detail");
        // click back
        common.selectBack();
    }


    /**
     * Get the Elements of EMT transaction in List of History or Pending. Can be used in both tabs.
     *
     * @return List of EMT elements after removing unwanted elements from screen
     * @throws Exception
     */
    private ArrayList<WebElement> getEMTListElementsDisplayedOnScreen() throws Exception {
        refreshDOM();
        ArrayList<WebElement> emtElementsList = (ArrayList<WebElement>) findElementsBy(By.xpath(emtTransactionsLocator));
        return emtElementsList;
    }

    /**
     * Verify Money transfer details and Cancel a Money Transfer
     *
     * @param emtConfirmationNumber - EMT with confirmation number to be cancelled
     * @throws Exception
     */
    private void verifyAndCancelMoneyTransfer(String emtConfirmationNumber, String currentStatus) throws Exception {
        Logger.logAction(String.format("Cancelling Money Transfer with confirmation number: %s", emtConfirmationNumber));

        // Verify transaction details with History details
        verifyMoneyTransferDetailsInHistoryWithSentEMT(emtConfirmationNumber, currentStatus);

        // Cancel Sent EMT and Update status of transaction in Money Transfers object
        cancelMoneyTransfer();
        moneyTransfer.updateStatusOfTransaction(emtConfirmationNumber, LocaleMobile.EMTHistory.statusCancelled);

        // Verify Money Transfer cancelled
        verifyMoneyTransferCancelled(emtConfirmationNumber);
    }

    /**
     * Verify Money request details and Cancel a Money Request
     *
     * @param emtConfirmationNumber - Money Request with confirmation number to be cancelled
     * @throws Exception
     */
    private void verifyAndCancelMoneyRequest(String emtConfirmationNumber, String currentStatus) throws Exception {
        Logger.logAction(String.format("Cancelling Money Request with confirmation number: %s", emtConfirmationNumber));

        // Verify transaction details with History details
        verifyMoneyRequestDetailsInHistoryWithSentRequest(emtConfirmationNumber, currentStatus);

        // Cancel Money Request and Update status of transaction in Money Transfers object
        cancelMoneyRequest(currentStatus);
        moneyRequest.updateStatusOfTransaction(emtConfirmationNumber, LocaleMobile.EMTHistory.statusCancelled);

        // Verify Money Request cancelled
        verifyMoneyRequestCancelled(emtConfirmationNumber);
    }

    /**
     * To check and compare Money Transfer sent details match with History details screen.
     *
     * @param emtConfirmationNumber - Confirmation Number of transaction
     * @throws Exception
     */
    private void verifyMoneyTransferDetailsInHistoryWithSentEMT(String emtConfirmationNumber, String expectedStatus) throws Exception {
        Logger.logAction(String.format("Verifying EMT History details for Sent EMT with confirmation number: %s", emtConfirmationNumber));

        // Get the transaction Object for confirmation number
        JSONObject transaction = moneyTransfer.getTransactionForConfirmationNumber(emtConfirmationNumber);

        // Check elements on screen match with transaction details
        // Contact Name / Amount
        WebElement topDetails = findElementByClassName(CommonFunctionsMWeb.classTopDetails);
        Assert.assertEquals(topDetails.findElement(By.className(CommonFunctionsMWeb.classTitle)).getText().trim(),
                transaction.get(moneyTransfer.getContactNameKey()).toString(), "Contact Name in History Details does NOT match with Money Sent");

        Assert.assertEquals(topDetails.findElement(By.className(CommonFunctionsMWeb.classAmount)).getText().trim(),
                transaction.get(moneyTransfer.getAmountKey()).toString(), "Amount in History Details does NOT match with Money Sent");

        // Check if Details in Money Transfer Object matches with status in List and Details
        // Status / Contact Email
        List<WebElement> detailElements = findElementsBy(By.xpath(detailItemLocator));
        Assert.assertEquals(detailElements.get(0).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                LocaleMobile.EMTHistory.statusText, "Status Label in History Details does NOT match");
        Assert.assertEquals(getElementTextByXPath(detailStatusLocator).trim(), expectedStatus, "Status in History Details does NOT match with List Status");
//        Assert.assertEquals(expectedStatus, transaction.get(moneyTransfer.getStatusKey()).toString(), "Status in History Details does NOT match with JSON Transaction Object");


        Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                LocaleMobile.EMTHistory.contactEmailHeader, "Contact email header in History Details does NOT match");
        Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                transaction.get(moneyTransfer.getContactEmailKey()).toString(), "Contact email in History Details does NOT match with Money Sent");

        // Contact Date
        Assert.assertEquals(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                LocaleMobile.EMTHistory.dateHeader, "Date header in History Details does NOT match");
        Assert.assertFalse(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim().isEmpty(), "Date of transaction in History Details does NOT available");

        // Transaction Type
        Assert.assertEquals(detailElements.get(3).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                LocaleMobile.EMTHistory.moneySentTypeText, "Type of transaction in History Details does NOT match");

        // Confirmation Number
        Assert.assertEquals(detailElements.get(4).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                LocaleMobile.EMTHistory.confirmationNumberHeader, "Confirmation# header in History Details does NOT match");
        Assert.assertEquals(detailElements.get(4).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                transaction.get(moneyTransfer.getConfirmationKey()).toString(), "Confirmation# in History Details does NOT match with Money Sent");
    }

    /**
     * To check and compare Money Request sent details match with History details screen.
     *
     * @param emtConfirmationNumber - Confirmation Number of transaction
     * @throws Exception
     */
    private void verifyMoneyRequestDetailsInHistoryWithSentRequest(String emtConfirmationNumber, String expectedStatus) throws Exception {
        Logger.logAction(String.format("Verifying EMT History details for Money Request with confirmation number: %s", emtConfirmationNumber));

        // Get the transaction Object for confirmation number
        JSONObject transaction = moneyRequest.getTransactionForConfirmationNumber(emtConfirmationNumber);

        // Check elements on screen match with transaction details
        // Contact Name / Amount
        WebElement topDetails = findElementByClassName(CommonFunctionsMWeb.classTopDetails);
        Assert.assertEquals(topDetails.findElement(By.className(CommonFunctionsMWeb.classTitle)).getText().trim(),
                transaction.get(moneyRequest.getContactNameKey()).toString(), "Contact Name in History Details does NOT match with Money Request");

        Assert.assertEquals(topDetails.findElement(By.className(CommonFunctionsMWeb.classAmount)).getText().trim(),
                transaction.get(moneyRequest.getAmountKey()).toString(), "Amount in History Details does NOT match with Money Request");

        // Check if Details in Money Request Object matches with status in List and Details
        // Status / Contact Email
        List<WebElement> detailElements = findElementsBy(By.xpath(detailItemLocator));
        Assert.assertEquals(detailElements.get(0).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                LocaleMobile.EMTHistory.statusText, "Status Label in History Details does NOT match");
        Assert.assertEquals(getElementTextByXPath(detailStatusLocator).trim(), expectedStatus, "Status in History Details does NOT match with List Status");

        // If In Progress
        if (expectedStatus.equals(MoneyRequestTransactions.transactionStatus.IN_PROGRESS.toString())) {
            Assert.assertEquals(transaction.get(moneyRequest.getStatusKey()).toString(), expectedStatus, "Status in History Details does NOT match with JSON Transaction Object");

            Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                    LocaleMobile.EMTHistory.contactEmailHeader, "Contact email header in History Details does NOT match");
            Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                    transaction.get(moneyRequest.getContactEmailKey()).toString(), "Contact email in History Details does NOT match with Money Request");

            // Date sent
            Assert.assertEquals(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                    LocaleMobile.EMTHistory.dateSentHeader, "Date header in History Details does NOT match");
            Assert.assertFalse(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim().isEmpty(), "Date of transaction in History Details does NOT available");

            // Expiry date
            Assert.assertEquals(detailElements.get(3).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                    LocaleMobile.EMTHistory.expiryDateHeader, "Expiry date header in History Details does NOT match");

            // Transaction Type
            Assert.assertEquals(detailElements.get(4).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                    LocaleMobile.EMTHistory.moneyRequestedTypeText, "Type of transaction in History Details does NOT match");

            // Confirmation Number
            Assert.assertEquals(detailElements.get(5).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                    LocaleMobile.EMTHistory.confirmationNumberHeader, "Confirmation# header in History Details does NOT match");
            Assert.assertEquals(detailElements.get(5).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                    transaction.get(moneyRequest.getConfirmationKey()).toString(), "Confirmation# in History Details does NOT match with Money Request");
        }
        // If Invalid Email
        else {
//            Assert.assertEquals(transaction.get(moneyRequest.getStatusKey()).toString(), expectedStatus, "Status in History Details does NOT match with JSON Transaction Object");

            Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                    LocaleMobile.EMTHistory.contactEmailHeader, "Contact email header in History Details does NOT match");
            Assert.assertEquals(detailElements.get(1).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                    transaction.get(moneyRequest.getContactEmailKey()).toString(), "Contact email in History Details does NOT match with Money Request");

            // Date sent
            Assert.assertEquals(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                    LocaleMobile.EMTHistory.dateSentHeader, "Date header in History Details does NOT match");
            Assert.assertFalse(detailElements.get(2).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim().isEmpty(), "Date of transaction in History Details does NOT available");

            // Expiry date
//            Assert.assertEquals(detailElements.get(3).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
//                    LocaleMobile.EMTHistory.expiryDateHeader, "Expiry date header in History Details does NOT match");

            // Transaction Type
            Assert.assertEquals(detailElements.get(3).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                    LocaleMobile.EMTHistory.moneyRequestedTypeText, "Type of transaction in History Details does NOT match");

            // Confirmation Number
            Assert.assertEquals(detailElements.get(4).findElement(By.className(CommonFunctionsMWeb.classLabel)).getText().trim(),
                    LocaleMobile.EMTHistory.confirmationNumberHeader, "Confirmation# header in History Details does NOT match");
            Assert.assertEquals(detailElements.get(4).findElement(By.className(CommonFunctionsMWeb.classValue)).getText().trim(),
                    transaction.get(moneyRequest.getConfirmationKey()).toString(), "Confirmation# in History Details does NOT match with Money Request");
        }

    }

    /**
     * Cancel Money Transfer Transaction from Details screen
     *
     * @throws Exception
     */
    private void cancelMoneyTransfer() throws Exception {
        Logger.logAction("Cancel Money Transfer Transaction");
        List<WebElement> detailButtons = findElementsBy(By.xpath(detailButtonLocator));
        detailButtons.get(0).click();
        cancelTransfer.waitForCancelTransfersScreenToLoad();
        cancelTransfer.selectDepositBackToAccount();
        cancelTransfer.selectAccountByIndex(1);
        cancelTransfer.completeCancelEMT();
    }

    /**
     * Cancel Money Request Transaction from Details screen
     * @param status status of Money Request from UI, since Cancellation is different for IN PROGRESS vs INVALID EMAIL
     * @throws Exception
     */
    private void cancelMoneyRequest(String status) throws Exception {
        Logger.logAction("Cancel Money Request Transaction");
        List<WebElement> detailButtons = findElementsBy(By.xpath(detailButtonLocator));
        detailButtons.get(0).click();
        // Confirmation for Cancel Request is only shown when status is InProgress.
        if (status.equalsIgnoreCase(MoneyRequestTransactions.transactionStatus.IN_PROGRESS.toString())) {
            clickElementByXPath(cancelRequestLocator);
        }
        waitForMoneyRequestedCategoryListToLoad();
    }

    public void waitForMoneySentCategoryListToLoad() throws Exception {
        waitForElementToLoadByLocator(emtTransactionsLocator);
        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.moneySentTitle), "Money you sent title does NOT match");
    }

    @Override
    public void waitForMoneyRequestedCategoryListToLoad() throws Exception {
        waitForElementToLoadByLocator(emtTransactionsLocator);
        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.moneyRequestedTitle), "Money you requested title does NOT match");
    }

    @Override
    public void waitForMoneyReceivedCategoryListToLoad() throws Exception {
        waitForElementToLoadByLocator(emtTransactionsLocator);
        Assert.assertNotNull(findElementByText(LocaleMobile.EMTHistory.moneyReceivedTitle), "Money you received title does NOT match");
    }

    @Override
    public boolean clickOnContactAndCheckConfirmationNumberOnDetails(WebElement rowToClick, String emtConfirmationNumber, By detailsPage) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

}
