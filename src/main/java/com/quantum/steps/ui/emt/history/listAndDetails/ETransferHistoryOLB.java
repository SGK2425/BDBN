package com.quantum.steps.ui.emt.history.listAndDetails;


import com.quantum.locale.LocaleMobile;
import com.quantum.locale.LocaleOLB;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class ETransferHistoryOLB extends ETransferHistoryBase {

    protected static final String emtStatusCancelled = LocaleOLB.EMTHistory.statusCancelled;
    protected final String cancelBtnText = LocaleOLB.EMTHistory.btnCancelEMT;
    protected final String mainHeaderID = "mainHeader";
    protected final String outgoingPaymentTableRow = "OutgoingPayment";
    protected final String moneyRequestTableRow = LocaleOLB.RequestMoney.moneyRequestRowText;
    protected final String emtHistoryTableClass = "ptHistoryTableContentBlock";
    protected final String completedTableRow = "completedRow";
    protected final String moneyRequestID = "MoneyRequest1";
    protected final String cancelRequestBtn = "btnVerifyMoneyRequestCancel";
    protected final String cancelRequestConfirmationTextXpath = "//*[@id='homepage_right_column_body']/p";
    protected final String eTransferHistoryLink = "//*[@id='ptBottomMenu']//*[contains(text(), 'e-Transfer History')]";
    protected final String htmlTagTd = "td";
    protected final String htmlTagTr = "tr";
    protected final String htmlTagDiv = "Div";
    protected final String htmlTagSpan = "span";
    protected final String emtHistoryPageHeaderText = LocaleOLB.EMTHistory.categoriesTitle;
    protected final String cancelRMPageHeaderText = LocaleOLB.RequestMoney.cancelRequestMoneyHeader;
    protected final String getCancelRequestConfirmationText = LocaleOLB.RequestMoney.cancelRequestMoneyConfirmationText;
    protected final String categoryTitleID = "emtHistoryContainer_tablist_outgoingPaymentHistoryPane";
    protected final String categoryHelperTextXpath = String.format("//*[@id='homepage_right_column_body']//*[contains(text(), '%s')]", LocaleOLB.EMTHistory.helperTextPartial);

    @Override
    public String getConfirmationNumber() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void cancelMoneyTransfersSent() throws Exception {
        ArrayList<String> listAllConfirmationNumbers = moneyTransfer.getAllConfirmationNumbersToBeCancelled();
        ArrayList<String> cancelledConfirmationNumbers = new ArrayList<>();

        // Cancel all the eTransfers using confirmation number
        for (String confirmationNumber : listAllConfirmationNumbers) {
            try {
                verifyAndCancelMoneyTransferByConfirmationNumber(confirmationNumber);
                cancelledConfirmationNumbers.add(confirmationNumber);
                moneyTransfer.updateStatusOfTransaction(confirmationNumber, LocaleMobile.EMTHistory.statusCancelled);

                verifyMoneyTransferCancelled(confirmationNumber);

            } catch (Exception unableToCancel) {
                Logger.logWarning(String.format("Unable to Cancel Money Transfer with Confirmation Number - %s", confirmationNumber));
            }
        }

        //Check all the transactions from the moneyTransfer object are cancelled
        if (listAllConfirmationNumbers.size() != cancelledConfirmationNumbers.size()) {
            throw new Exception(String.format("Could NOT Cancel Money Transfers with confirmation numbers - %s", listAllConfirmationNumbers.removeAll(cancelledConfirmationNumbers)));
        }
    }

    @Override
    public void cancelMoneyRequestsSent() throws Exception {
        Logger.logAction("Cancelling the money request");
        ArrayList<String> listAllConfirmationNumbers = moneyRequest.getAllConfirmationNumbersToBeCancelled();
        ArrayList<String> cancelledConfirmationNumbers = new ArrayList<>();

        // Cancel all the money requests using confirmation number
        for (String confirmationNumber : listAllConfirmationNumbers) {
            try {
                verifyAndCancelMoneyRequestByConfirmationNumber(confirmationNumber);
                cancelledConfirmationNumbers.add(confirmationNumber);
                moneyRequest.updateStatusOfTransaction(confirmationNumber, LocaleOLB.EMTHistory.statusCancelled);

                verifyMoneyRequestCancelled(confirmationNumber);

            } catch (Exception unableToCancel) {
                Logger.logWarning(String.format("Unable to Cancel Money Request with Confirmation Number - %s", confirmationNumber));
            }
        }

        //Check all the transactions from the moneyRequest object are cancelled
        if (listAllConfirmationNumbers.size() != cancelledConfirmationNumbers.size()) {
            throw new Exception(String.format("Could NOT Cancel Money Request with confirmation numbers - %s", listAllConfirmationNumbers.removeAll(cancelledConfirmationNumbers)));
        }
    }


    @Override
    public void verifyMoneyTransferCancelled(String emtConfirmationNumber) throws Exception {
        Logger.logAction("Verify money transfer is cancelled with the confirmation number:" + emtConfirmationNumber);

        WebElement moneySentTransactionRowElement;
        // Get transaction object
        JSONObject transaction = moneyTransfer.getTransactionForConfirmationNumber(emtConfirmationNumber);

        ArrayList<WebElement> moneySentTableElements = getEMTMoneySentHistoryOnScreen();

        // Get The transaction row element from the money sent history table and verify the details
        for (WebElement element : moneySentTableElements) {
            List<WebElement> transactionDetails = element.findElements(By.tagName(htmlTagTd));

            //Check if confirmation number exists in the money sent history table
            if (transactionDetails.get(4).getText().equals(emtConfirmationNumber)) {
                moneySentTransactionRowElement = element;
                WebElement buttonElements = moneySentTransactionRowElement.findElements(By.tagName(htmlTagTd)).get(5);
                String onScreenStatus = buttonElements.findElement(By.tagName(htmlTagSpan)).getText();

                // Verify recipient name , amount , transaction type against the transaction object
                String recipientName = moneySentTransactionRowElement.findElements(By.tagName(htmlTagTd)).get(1).getText();
                String transactionAmount = moneySentTransactionRowElement.findElements(By.tagName(htmlTagTd)).get(3).getText().replace(" ", "");
                Assert.assertEquals(recipientName, transaction.get(moneyTransfer.getContactNameKey()), String.format("Recipient name on the cancelled transaction '%s' does not match with the selected contact name '%s'", recipientName, transaction.get(moneyTransfer.getContactNameKey())));
                Assert.assertEquals(transactionAmount, transaction.get(moneyTransfer.getAmountKey()).toString(), String.format("Transaction amount on the cancelled transaction '%s' does not match with the sent EMT amount '%s'", transactionAmount, transaction.get(moneyTransfer.getAmountKey()).toString()));

                // Verify the onscreen status of the cancelled transaction
                Assert.assertEquals(emtStatusCancelled, onScreenStatus, String.format("Status found on the cancelled transaction '%s' does not match with the expected transaction '%s'", onScreenStatus, emtStatusCancelled));

                // Verify status of the transaction from transaction object
                String expectedStatus = LocaleMobile.EMTHistory.statusCancelled;
                Assert.assertEquals(transaction.get(moneyTransfer.getStatusKey()).toString(), expectedStatus, String.format("Status of Transaction does NOT match - %s", expectedStatus));
                return;
            }
        }

        Logger.logWarning(String.format("Money Transfer is NOT found in History: %s", emtConfirmationNumber));
        throw new Exception(String.format("Money Transfer is NOT found in History: %s - May Not be cancelled.", emtConfirmationNumber));
    }

    @Override
    public void verifyMoneyRequestCancelled(String emtConfirmationNumber) throws Exception {
        Logger.logAction("Verify money request is cancelled with the confirmation number:" + emtConfirmationNumber);

        WebElement moneyRequestedRowElement;
        // Get transaction object
        JSONObject transaction = moneyRequest.getTransactionForConfirmationNumber(emtConfirmationNumber);

        ArrayList<WebElement> moneyRequestedTableElements = getMoneyRequestedHistoryOnScreen();

        // Get The transaction row element from the money requested history table and verify the details
        for (WebElement element : moneyRequestedTableElements) {
            List<WebElement> transactionDetails = element.findElements(By.tagName(htmlTagTd));

            //Check if confirmation number exists in the money requested history table
            if (transactionDetails.get(4).getText().equals(emtConfirmationNumber)) {
                moneyRequestedRowElement = element;
                WebElement buttonElements = moneyRequestedRowElement.findElements(By.tagName(htmlTagTd)).get(5);
                String onScreenStatus = buttonElements.findElement(By.tagName(htmlTagSpan)).getText();

                // Verify recipient name , amount , transaction type against the transaction object
                String recipientName = moneyRequestedRowElement.findElements(By.tagName(htmlTagTd)).get(1).getText();
                String transactionAmount = moneyRequestedRowElement.findElements(By.tagName(htmlTagTd)).get(3).getText().replace(" ", "");
                Assert.assertEquals(recipientName, transaction.get(moneyRequest.getContactNameKey()), String.format("Recipient name on the cancelled transaction '%s' does not match with the selected contact name '%s'", recipientName, transaction.get(moneyRequest.getContactNameKey())));
                Assert.assertEquals(transactionAmount, transaction.get(moneyRequest.getAmountKey()).toString(), String.format("Transaction amount on the cancelled transaction '%s' does not match with the requested amount '%s'", transactionAmount, transaction.get(moneyRequest.getAmountKey()).toString()));

                // Verify the onscreen status of the cancelled transaction
                Assert.assertEquals(emtStatusCancelled, onScreenStatus, String.format("Status found on the cancelled transaction '%s' does not match with the expected transaction '%s'", onScreenStatus, emtStatusCancelled));

                // Verify status of the transaction from transaction object
                String expectedStatus = LocaleOLB.EMTHistory.statusCancelled;
                Assert.assertEquals(transaction.get(moneyRequest.getStatusKey()).toString(), expectedStatus, String.format("Status of Transaction does NOT match - %s", expectedStatus));
                return;
            }
        }

        Logger.logWarning(String.format("Money Request is NOT found in History: %s", emtConfirmationNumber));
        throw new Exception(String.format("Money Request is NOT found in History: %s - May Not be cancelled.", emtConfirmationNumber));

    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneySent() throws Exception {
        Logger.logAction("Verify EMT History Category screen");
        Assert.assertEquals(getElementTextByID(mainHeaderID), LocaleOLB.EMTHistory.categoriesTitle, "History Categories title does NOT match");
        Assert.assertTrue(getElementTextByXPath(categoryHelperTextXpath).contains(LocaleOLB.EMTHistory.helperText), "History Categories helper text does NOT match");
        Assert.assertEquals(getElementTextByID(categoryTitleID), LocaleOLB.EMTHistory.moneySentTitle, "Money you sent title does NOT match");
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneyRequested() throws Exception {
        Logger.logAction("Verify EMT History Category screen");
        Assert.assertNotNull(findElementByText(LocaleOLB.EMTHistory.categoriesTitle), "History Categories title does NOT match");
        Assert.assertTrue(getElementTextByXPath(categoryHelperTextXpath).contains(LocaleOLB.EMTHistory.helperText), "History Categories helper text does NOT match");
        findElementAndClickByText(LocaleOLB.EMTHistory.moneyYouRequestedOption);
        waitForMoneyRequestedCategoryListToLoad();
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneyReceived() throws Exception {
        throw new Exception("verifyHistoryCategoriesAndSelectMoneyReceived() is NOT implemented for OLB yet !!!");
    }

    @Override
    public void verifyHistoryCategories() throws Exception {
        throw new Exception("verifyHistoryCategories() is NOT implemented for OLB yet !!!");
    }

    @Override
    public void verifyHistoryListAndDetailForMoneySent() throws Exception {
        throw new Exception("verifyHistoryListAndDetailForMoneySent() is NOT implemented for OLB yet !!!");
    }

    @Override
    public void verifyHistoryListAndDetailForMoneyRequested() throws Exception {
        throw new Exception("verifyHistoryListAndDetailForMoneyRequested() is NOT implemented for OLB yet !!!");
    }

    @Override
    public void verifyHistoryListAndDetailForMoneyReceived() throws Exception {
        throw new Exception("verifyHistoryListAndDetailForMoneyReceived() is NOT implemented for OLB yet !!!");
    }

    @Override
    public void waitForMoneySentCategoryListToLoad() throws Exception {
        throw new Exception("waitForMoneySentCategoryListToLoad() not yet implemented !!!");
    }

    @Override
    public void waitForMoneyRequestedCategoryListToLoad() throws Exception {
        waitForElementToLoadByID(moneyRequestID);
    }

    @Override
    public void waitForMoneyReceivedCategoryListToLoad() throws Exception {
        throw new Exception("waitForMoneyReceivedCategoryListToLoad() is NOT implemented for OLB yet !!!");
    }

    /**
     * Get the list of transactions from money sent history table
     *
     * @return moneySentTableElements - Elements of money sent transactions
     * @throws Exception
     */
    private ArrayList<WebElement> getEMTMoneySentHistoryOnScreen() throws Exception {
        Logger.logAction("Get transactions from the money sent history table");
        waitForHistoryLandingPageToLoad();
        WebElement moneySentTable = findElementsByClassName(emtHistoryTableClass).get(0);
        List<WebElement> allTableRows = moneySentTable.findElements(By.tagName(htmlTagTr));
        ArrayList<WebElement> moneySentTableElements = new ArrayList<>();

        // get money sent row elements
        for (WebElement element : allTableRows) {
            if (element.getAttribute("id").contains(outgoingPaymentTableRow)) {
                moneySentTableElements.add(element);
            }
        }
        return moneySentTableElements;
    }

    /**
     * Get the list of transactions from money requested history table
     *
     * @return moneyRequestedTableElements - Elements of money requested transactions
     * @throws Exception
     */
    private ArrayList<WebElement> getMoneyRequestedHistoryOnScreen() throws Exception {
        Logger.logAction("Get transactions from the money requested history table");
        WebElement moneyRequestedTable = findElementsByClassName(emtHistoryTableClass).get(1);
        List<WebElement> allTableRows = moneyRequestedTable.findElements(By.tagName(htmlTagTr));
        ArrayList<WebElement> moneyRequestedTableElements = new ArrayList<>();
        // get money requested row elements
        for (WebElement element : allTableRows) {
            if (element.getAttribute("id").contains(moneyRequestTableRow)) {
                moneyRequestedTableElements.add(element);
            }
        }
        return moneyRequestedTableElements;
    }

    /**
     * Verify and cancel the eTransfer by confirmation number
     *
     * @param confirmationNumber - sentMoneyTransactionRowElement
     * @throws Exception
     */
    private void verifyAndCancelMoneyTransferByConfirmationNumber(String confirmationNumber) throws Exception {
        Logger.logAction(String.format("Cancelling Money Transfer with confirmation number: %s", confirmationNumber));

        WebElement moneySentTransactionRowElement = getTransactionByConfirmationNumber(confirmationNumber);

        //Verify the money sent transaction details
        verifyTransactionDetailsByConfirmationNumber(confirmationNumber, moneySentTransactionRowElement);

        //Cancel the money transfer with confirmation number
        WebElement cancelButtonElement = moneySentTransactionRowElement.findElements(By.tagName(htmlTagTd)).get(5).findElement(By.tagName(htmlTagDiv)).findElement(By.linkText(cancelBtnText));
        cancelButtonElement.click();
        eTransfer.setEMTTransactionType(LocaleOLB.EMTLanding.cancelEtransfer);
        cancelTransfer.waitForCancelTransfersScreenToLoad();
        cancelTransfer.completeCancelEMT();
    }

    /**
     * Verify and cancel the request money by confirmation number
     *
     * @param confirmationNumber - requestMoneyTransactionRowElement
     * @throws Exception
     */
    private void verifyAndCancelMoneyRequestByConfirmationNumber(String confirmationNumber) throws Exception {
        Logger.logAction(String.format("Cancelling Money Request with confirmation number: %s", confirmationNumber));

        WebElement moneyRequestedRowElement = getRequestMoneyTransactionByConfirmationNumber(confirmationNumber);

        //Verify the money requested transaction details
        verifyRequestMoneyTransactionDetailsByConfirmationNumber(confirmationNumber, moneyRequestedRowElement);

        //Cancel the money request with confirmation number
        WebElement cancelButtonElement = moneyRequestedRowElement.findElements(By.tagName(htmlTagTd)).get(5).findElement(By.tagName(htmlTagDiv)).findElement(By.linkText(cancelBtnText));
        cancelButtonElement.click();
        eTransfer.setEMTTransactionType(LocaleOLB.EMTLanding.cancelEtransfer);
        cancelMoneyRequest();
    }

    /**
     * Get the transaction element from the money sent category using confirmation number
     *
     * @param confirmationNumber - Sent emt confirmation number
     * @return Entire row element of the money sent transaction
     * @throws Exception
     */
    private WebElement getTransactionByConfirmationNumber(String confirmationNumber) throws Exception {
        Logger.logAction("Get the transaction element for the confirmation number:" + confirmationNumber);

        WebElement moneySentTransactionRowElement = null;

        ArrayList<WebElement> moneySentTableElements = getEMTMoneySentHistoryOnScreen();

        // Get entire element of the transaction if correct confirmation number is found
        for (WebElement element : moneySentTableElements) {
            List<WebElement> transactionDetails = element.findElements(By.tagName(htmlTagTd));
            if (transactionDetails.get(4).getText().equals(confirmationNumber)) {
                moneySentTransactionRowElement = element;
                break;
            }
        }
        return moneySentTransactionRowElement;
    }

    /**
     * Get the transaction element from the money requested category using confirmation number
     *
     * @param confirmationNumber - Request money confirmation number
     * @return Entire row element of the money requested transaction
     * @throws Exception
     */
    private WebElement getRequestMoneyTransactionByConfirmationNumber(String confirmationNumber) throws Exception {
        Logger.logAction("Get the transaction element for the confirmation number:" + confirmationNumber);

        WebElement moneyRequestedTransactionRowElement = null;

        ArrayList<WebElement> moneyRequestedTableElements = getMoneyRequestedHistoryOnScreen();

        // Get entire element of the transaction if correct confirmation number is found
        for (WebElement element : moneyRequestedTableElements) {
            List<WebElement> transactionDetails = element.findElements(By.tagName(htmlTagTd));
            if (transactionDetails.get(4).getText().equals(confirmationNumber)) {
                moneyRequestedTransactionRowElement = element;
                break;
            }
        }
        return moneyRequestedTransactionRowElement;
    }

    /**
     * TODO: This method can be modified and reused for the request money transactions
     * Get the list of transactions from completed history table
     *
     * @return completedTableElements - Elements of completed transactions
     * @throws Exception
     */
    private ArrayList<WebElement> getEMTCompletedHistoryOnScreen() throws Exception {
        Logger.logAction("Get the completed EMT history details");
        waitForHistoryLandingPageToLoad();
        WebElement completedTable = findElementsByClassName(emtHistoryTableClass).get(1);
        List<WebElement> allTableRows = completedTable.findElements(By.tagName(htmlTagTr));
        ArrayList<WebElement> completedTableElements = new ArrayList<>();

        // get only completed row elements
        for (WebElement element : allTableRows) {
            if (element.getAttribute("id").contains(completedTableRow)) {
                completedTableElements.add(element);
            }
        }
        return completedTableElements;
    }

    /**
     * Verify the transaction details using confirmation number
     *
     * @param confirmationNumber             - Sent emt confirmation number
     * @param moneySentTransactionRowElement - Entire transaction row element from the money sent history table
     * @throws Exception
     */
    private void verifyTransactionDetailsByConfirmationNumber(String confirmationNumber, WebElement moneySentTransactionRowElement) throws Exception {
        Logger.logAction("Verify the transaction details with the confirmation number:" + confirmationNumber);

        // Get transaction object
        JSONObject transaction = moneyTransfer.getTransactionForConfirmationNumber(confirmationNumber);

        // Verify recipient name and transaction amount of the transaction to be cancelled from the money sent history table
        String recipientName = moneySentTransactionRowElement.findElements(By.tagName(htmlTagTd)).get(1).getText();
        String transactionAmount = moneySentTransactionRowElement.findElements(By.tagName(htmlTagTd)).get(3).getText().replace(" ", "");
        Assert.assertEquals(recipientName, transaction.get(moneyTransfer.getContactNameKey()), String.format("Recipient name on the money sent transaction '%s' does not match with the selected contact name '%s'", recipientName, moneyTransfer.getContactName()));
        Assert.assertEquals(transactionAmount, transaction.get(moneyTransfer.getAmountKey()).toString(), String.format("Transaction amount on the money sent transaction '%s' does not match with the sent EMT amount '%s'", transactionAmount, moneyTransfer.getAmount()));
    }

    /**
     * Verify the transaction details using confirmation number
     *
     * @param confirmationNumber       - Request money confirmation number
     * @param moneyRequestedRowElement - Entire transaction row element from the money requested history table
     * @throws Exception
     */
    private void verifyRequestMoneyTransactionDetailsByConfirmationNumber(String confirmationNumber, WebElement moneyRequestedRowElement) throws Exception {
        Logger.logAction("Verify the transaction details with the confirmation number:" + confirmationNumber);

        // Get transaction object
        JSONObject transaction = moneyRequest.getTransactionForConfirmationNumber(confirmationNumber);

        // Verify recipient name and transaction amount of the transaction to be cancelled from the money requested history table
        String recipientName = moneyRequestedRowElement.findElements(By.tagName(htmlTagTd)).get(1).getText();
        String transactionAmount = moneyRequestedRowElement.findElements(By.tagName(htmlTagTd)).get(3).getText().replace(" ", "");
        Assert.assertEquals(recipientName, transaction.get(moneyRequest.getContactNameKey()), String.format("Recipient name on the money requested transaction '%s' does not match with the selected contact name '%s'", recipientName, moneyRequest.getContactName()));
        Assert.assertEquals(transactionAmount, transaction.get(moneyRequest.getAmountKey()).toString(), String.format("Transaction amount on the money requested transaction '%s' does not match with the sent request amount '%s'", transactionAmount, moneyRequest.getAmount()));
    }

    /**
     * Wait for history landing page to load
     *
     * @throws Exception
     */
    private void waitForHistoryLandingPageToLoad() throws Exception {
        Logger.logComment("Wait for Emt history landing page to load");
        waitForElementToLoadByID(mainHeaderID);
        verifyElementIDHasText(mainHeaderID, emtHistoryPageHeaderText);
    }

    /**
     * Wait for cancel money request page to load
     *
     * @throws Exception
     */
    private void waitForCancelMoneyRequestPageToLoad() throws Exception {
        Logger.logComment("Wait for cancel money request page to load");
        waitForElementToLoadByID(mainHeaderID);
        verifyElementIDHasText(mainHeaderID, cancelRMPageHeaderText);
    }

    /**
     * Cancel Money Request Transaction from Details screen
     *
     * @throws Exception
     */
    private void cancelMoneyRequest() throws Exception {
        Logger.logComment("Cancelling the Money Request");
        waitForCancelMoneyRequestPageToLoad();
        findElementAndClickByID(cancelRequestBtn);
        verifyElementXpathHasText(cancelRequestConfirmationTextXpath, getCancelRequestConfirmationText);
        findElementAndClickByXpath(eTransferHistoryLink);
        verifyHistoryCategoriesAndSelectMoneyRequested();
    }

    @Override
    public boolean clickOnContactAndCheckConfirmationNumberOnDetails(WebElement rowToClick, String emtConfirmationNumber, By detailsPage) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }
}
