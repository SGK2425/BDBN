/**
 * Handles Channel Service API's for EMT - Money Transfer - get / send / cancel / receive / list
 * Created By - Roland Castelino - 20th Mar 2020
 */
package com.quantum.steps.api.chs.emt.moneyTransfer;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.emt.BOS_getEMTProfile;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.api.chs.emt.profile.CHS_Profile;
import com.quantum.steps.api.chs.emt.recipient.CHS_Recipient;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.util.*;

public class CHS_MoneyTransfer extends ChannelServices_Base {

    public static final String defaultAmount = "0.40";
    public static final String defaultQuestion = "one two three";
    public static final String defaultAnswer = "123";
    public static final String defaultMoneyTransferMessage = "Sent Money Transfer via API script";
    static final String defaultCancelMoneyTransferMessage = "Cancelled Money Transfer via API script";
    static final String defaultSenderName = "API Sender";
    static final String defaultReceiverName = "API Receiver";
    static ThreadLocal<List<String>> paymentReferenceNumbers = ThreadLocal.withInitial(ArrayList::new);

    /**
     * API to list Money Transfers (history)
     *
     * @return response
     * @throws Exception
     */
    private static Response listMoneyTransfers() throws Exception {
        Logger.logAction("List Money Transfers");

        Response response;
        RequestSpecification request = getRequestHeader();

        String profileID = CHS_Profile.getEMTProfileID();

        // URL to list money transfers from history
        String url = String.format("%s%s%s", URL_Base, MoneyTransfer.moneyTransferList, profileID);
        Logger.logComment(url);
        request.header("x-api-key", XAPIKEY);
        // List Money Transfers
        response = sendRequest(request, Method.GET, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("List Money Transfer Success");
        } else {
            Logger.logWarning(String.format("Unable to List Money Transfers - %s", statusCode));
        }
        return response;
    }

    /**
     * API to send Money Transfer
     *
     * @param bodyParameters body parameters
     * @return response
     * @throws Exception
     */
    private static Response sendMoneyTransfer(JSONObject bodyParameters) throws Exception {
        Logger.logAction("Send Money Transfer");

        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to send money transfer
        String url = String.format("%s%s", URL_Base, MoneyTransfer.moneyTransferBase);
        Logger.logComment(url);

        // Body to send Money Transfer
        request.body(bodyParameters);
        request.header("x-api-key", XAPIKEY);
        // Send Money Transfer
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Money Transfer Send Success");
        } else {
            Logger.logWarning(String.format("Unable to Send Money Transfers - %s", statusCode));
        }
        return response;
    }

    /**
     * API to Cancel Money Transfer
     *
     * @param moneyTransfer map of Money Transfer transaction. should be obtained via listMoneyTransfer
     * @return response
     * @throws Exception
     */
    private static Response cancelMoneyTransfer(Map moneyTransfer) throws Exception {
        Logger.logAction(String.format("Cancel Money Transfer Payment Reference Number: %s", moneyTransfer.get("paymentId")));
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to cancel money transfer from history
        String url = String.format("%s%s%s", URL_Base, MoneyTransfer.moneyTransferBase, moneyTransfer.get("paymentId"));
        Logger.logComment(url);

        // Body to cancel Money Transfer
        String profileID = CHS_Profile.getEMTProfileID();
        String senderAccountNumber = BOS_getEMTProfile.getAnAccountToCredit();
        String transitNumber = testData.getTransitNumber(senderAccountNumber);
        String accountNumber = testData.getAccountNumber(senderAccountNumber);

        JSONObject bodyParameters = new JSONObject();
        bodyParameters.put("profileId", profileID);
        bodyParameters.put("paymentId", moneyTransfer.get("paymentId").toString());
        bodyParameters.put("transferReferenceNumber", moneyTransfer.get("transferReferenceNumber").toString());
        bodyParameters.put("recipientId", moneyTransfer.get("recipientId").toString());
        bodyParameters.put("recipientName", moneyTransfer.get("recipientName").toString());
        bodyParameters.put("recipientEmailAddress", moneyTransfer.get("recipientEmailAddress").toString());
        bodyParameters.put("currency", defaultCurrency);
        bodyParameters.put("transitNumber", transitNumber);
        bodyParameters.put("accountNumber", accountNumber);
        bodyParameters.put("transactionAmount", moneyTransfer.get("transactionAmount").toString());
        bodyParameters.put("transactionDate", getEpochInMilliseconds(moneyTransfer.get("transactionDate").toString()));
        bodyParameters.put("memoText", defaultCancelMoneyTransferMessage);
        bodyParameters.put("transferType", moneyTransfer.get("transferType").toString());

        request.body(bodyParameters);
        request.header("x-api-key", XAPIKEY);
        // Cancel Money Request
        response = sendRequest(request, Method.PUT, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Cancel Money Transfer Success");
        } else {
            Logger.logWarning(String.format("Unable to Cancel Money Transfer - %s", statusCode));
        }
        return response;
    }

    /**
     * API to Get Receive Money Transfer Details
     *
     * @param paymentReferenceNumber transaction to receive
     * @return response
     * @throws Exception
     */
    private static Response getReceiveMoneyTransfer(String paymentReferenceNumber) throws Exception {
        Logger.logAction("Get Money Transfer Details / Get Receive Money Transfer");
        Response response;
        RequestSpecification request = getRequestHeader();

        String profileId = CHS_Profile.getEMTProfileID();

        // URL to Get Money Transfer Details
        String url = String.format("%s%s%s?profileId=%s", URL_Base, MoneyTransfer.moneyTransferBase, paymentReferenceNumber, profileId);
        Logger.logComment(url);
        request.header("x-api-key", XAPIKEY);
        // Get Money Transfer Details
        response = sendRequest(request, Method.GET, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Get Money Transfer Details Success");
        } else {
            Logger.logWarning(String.format("Unable to Get Money Transfer Details - %s", statusCode));
        }

        return response;
    }

    /**
     * API Receive Money Transfer
     *
     * @param bodyParameters JSONObject of body parameters
     * @return response
     * @throws Exception
     */
    private static Response receiveMoneyTransfer(JSONObject bodyParameters) throws Exception {
        Logger.logAction("Receive Money Transfer");
        Response response;
        RequestSpecification request = getRequestHeader();

        String paymentReferenceNumber = bodyParameters.get("paymentReferenceNumber").toString();

        // URL to Receive Money Transfer
        String url = String.format("%s%s%s", URL_Base, MoneyTransfer.moneyTransferBase, paymentReferenceNumber);
        Logger.logComment(url);

        // Body to receive Money Transfer
        request.body(bodyParameters);
        request.header("x-api-key", XAPIKEY);
        // Receive Money Transfer
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Receive Money Transfer Success");
        } else {
            Logger.logWarning(String.format("Unable to Receive Money Transfer - %s", statusCode));
        }

        return response;
    }

    /**
     * Get Money Transfer Body
     *
     * @param recipient recipient Map / block
     * @param amount    amount of transfer
     * @return Money Transfer Body
     * @throws Exception
     */
    private static JSONObject getMoneyTransferBody(Map recipient, String amount) throws Exception {

        String recipientId = CHS_Recipient.getRecipientId(recipient);
        String recipientName = CHS_Recipient.getRecipientName(recipient);
        String recipientEmail = CHS_Recipient.getRecipientEmail(recipient);

        return getMoneyTransferBody(recipientId,
                recipientName,
                recipientEmail,
                amount,
                defaultSenderName,
                defaultQuestion,
                defaultAnswer,
                defaultMoneyTransferMessage);
    }

    /**
     * Get Money Transfer Body
     *
     * @param recipient recipient Map / block
     * @param amount    amount of transfer
     * @param message   message of transfer
     * @return Money Transfer Body
     * @throws Exception
     */
    private static JSONObject getMoneyTransferBody(Map recipient, String amount, String message) throws Exception {

        String recipientId = CHS_Recipient.getRecipientId(recipient);
        String recipientName = CHS_Recipient.getRecipientName(recipient);
        String recipientEmail = CHS_Recipient.getRecipientEmail(recipient);

        return getMoneyTransferBody(recipientId,
                recipientName,
                recipientEmail,
                amount,
                defaultSenderName,
                defaultQuestion,
                defaultAnswer,
                message);
    }

    /**
     * Get Money Transfer Body
     *
     * @param recipientId    recipientID
     * @param recipientName  recipientName
     * @param recipientEmail recipientEmail
     * @param amount         amount
     * @param senderName     senderName
     * @param question       security question
     * @param answer         security answer
     * @param message        message
     * @return Money Transfer Body
     * @throws Exception
     */
    private static JSONObject getMoneyTransferBody(String recipientId, String recipientName, String recipientEmail, String amount, String senderName, String question, String answer, String message) throws Exception {

        String profileID = CHS_Profile.getEMTProfileID();
        String senderAccountNumber = BOS_getEMTProfile.getAnAccountToDebit();
        String transitNumber = testData.getTransitNumber(senderAccountNumber);
        String accountNumber = testData.getAccountNumber(senderAccountNumber);

        long expiryDate = getExpiryDateAfterDays(defaultExpireDays);

        JSONObject bodyParameters = new JSONObject();
        bodyParameters.put("profileId", profileID);
        bodyParameters.put("recipientId", recipientId);
        bodyParameters.put("recipientName", recipientName);
        bodyParameters.put("recipientEmail", recipientEmail);
        bodyParameters.put("currency", defaultCurrency);
        bodyParameters.put("transitNumber", transitNumber);
        bodyParameters.put("accountNumber", accountNumber);
        bodyParameters.put("transactionAmount", amount);
        bodyParameters.put("senderName", senderName);
        bodyParameters.put("securityQuestion", question);
        bodyParameters.put("securityAnswer", answer);
        bodyParameters.put("expiryDate", expiryDate);
        bodyParameters.put("memoText", message);
        bodyParameters.put("emtSessionId", "001ST-4a6be745-5663-45a1-9f27-090778562dc4");
        bodyParameters.put("tbsRegisterDate", "1536292800000");
        bodyParameters.put("hashType", "SHA2");
        bodyParameters.put("authenticationMethod", "PASSWORD");
        return bodyParameters;
    }

    /**
     * Get Receive Money Transfer Body
     *
     * @param transferDetailsResponse Response from getReceiveDetails API
     * @return Get Receive Money Transfer Body
     * @throws Exception
     */
    private static JSONObject getReceiveMoneyTransferBody(Response transferDetailsResponse) throws Exception {

        String profileID = CHS_Profile.getEMTProfileID();
        String receiverAccountNumber = BOS_getEMTProfile.getAnAccountToCredit();
        String transitNumber = testData.getTransitNumber(receiverAccountNumber);
        String accountNumber = testData.getAccountNumber(receiverAccountNumber);

        JSONObject bodyParameters = new JSONObject();
        bodyParameters.put("profileId", profileID);
        bodyParameters.put("paymentReferenceNumber", transferDetailsResponse.jsonPath().getString("paymentReferenceNumber"));
        bodyParameters.put("currency", transferDetailsResponse.jsonPath().getString("currency"));
        bodyParameters.put("transitNumber", transitNumber);
        bodyParameters.put("accountNumber", accountNumber);
        bodyParameters.put("transactionAmount", transferDetailsResponse.jsonPath().getString("transactionAmount"));
        bodyParameters.put("recipientName", defaultReceiverName);
        bodyParameters.put("senderName", transferDetailsResponse.jsonPath().getString("senderName"));
        bodyParameters.put("senderEmailAddress", transferDetailsResponse.jsonPath().getString("senderEmail"));
        bodyParameters.put("securityAnswer", defaultAnswer);
        bodyParameters.put("hashType", transferDetailsResponse.jsonPath().getString("hashType"));
        bodyParameters.put("hashSalt", transferDetailsResponse.jsonPath().getString("hashSalt"));

        return bodyParameters;
    }

    /**
     * Get all Money Transfers as a List
     *
     * @return List of Map of each Money Transfer
     * @throws Exception
     */
    public static List<Map> getAllMoneyTransfers() throws Exception {
        Logger.logAction("Get all Money Transfers");
        Response response = listMoneyTransfers();
        List<Map> allMoneyTransfers = response.jsonPath().getList("moneyTransfers");
        return allMoneyTransfers;
    }

    /**
     * Get list of all Pending Money Request Reference Numbers
     *
     * @return List of all Pending Money Request Reference Numbers
     * @throws Exception
     */
    public static List<Map> getAllPendingMoneyTransfers() throws Exception {
        Logger.logAction("Getting all Pending Money Request Reference Numbers");

        // List of each Money Transfer stored as a Map
        List<Map> allMoneyTransfers = getAllMoneyTransfers();
        List<Map> pendingMoneyTransfers = new ArrayList<>();

        // Iterate each Money Transfer to check status
        for (Map moneyTransfer : allMoneyTransfers) {
            // Check if Money transfer Type is 'Regular' and not 'FulFill'
            if (moneyTransfer.get("transferType").toString().equals("Regular") || moneyTransfer.get("transferType").toString().equals("DirectDeposit")) {
                String status = moneyTransfer.get("transferStatus").toString();
                if (!(status.equals("Cancelled") || status.equals("Completed") || status.equals("PendingDirectDeposit"))) {
                    pendingMoneyTransfers.add(moneyTransfer);
                }
            }
        }
        return pendingMoneyTransfers;
    }

    /**
     * Get Map of Money Transfer for the mentioned paymentReferenceNumber
     *
     * @param paymentReferenceNumber paymentReferenceNumber
     * @return Map of Money Transfer
     * @throws Exception
     */
    public static Map getMoneyTransfer(String paymentReferenceNumber) throws Exception {
        Logger.logAction(String.format("Get Money Transfer with paymentReferenceNumber - %s", paymentReferenceNumber));

        // List of each Money Transfer stored as a Map
        List<Map> allMoneyTransfers = getAllMoneyTransfers();
        // Iterate each Money Transfer to check paymentReferenceNumber
        for (Map moneyTransfer : allMoneyTransfers) {
            if (moneyTransfer.get("paymentId").toString().equals(paymentReferenceNumber)) {
                return moneyTransfer;
            }
        }
        throw new Exception(String.format("Money Transfer with paymentReferenceNumber - %s, NOT Found", paymentReferenceNumber));
    }


    /**
     * Send number of Money Transfers
     *
     * @param numOfTransfers count of Money Transfers to send
     * @return List of paymentReferenceNumbers in Money Transfers sent
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: Send \"(.+)\" number of Money Transfers")
    public static List<String> sendMoneyTransfers(int numOfTransfers) throws Exception {
        Logger.logStep(String.format("Send '%d' Money Transfers", numOfTransfers));
        CHS_Recipient.ensureDesiredEMTContactsAvailable();
        List<Integer> givenList = Arrays.asList(0, 1, 2);
        Random rand = new Random();
        int randomIndex = givenList.get(rand.nextInt(givenList.size()));
        Logger.logComment("Random Index picked: " + randomIndex);
        Map recipient = CHS_Recipient.getGetRecipient(randomIndex);
        List<String> paymentReferenceNumbers = new ArrayList<>();

        for (int i = 0; i < numOfTransfers; i++) {
            JSONObject bodyParameters = getMoneyTransferBody(recipient, defaultAmount);
            Response response = sendMoneyTransfer(bodyParameters);
            if (response.statusCode() == 200) {
                paymentReferenceNumbers.add(response.jsonPath().getString("paymentReferenceNumber"));
            }
        }
        Logger.logComment(String.format("List of Money Transfers sent in SIT env '%s': %s", getSITEnvironment(), paymentReferenceNumbers));
        return paymentReferenceNumbers;
    }

    /**
     * Send number of Money Transfers with amount
     *
     * @param numOfTransfers count of Money Transfers to send
     * @param amount         amount for Money Transfer
     * @return List of paymentReferenceNumbers in Money Transfers sent
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: Send \"(.+)\" number of Money Transfers with amount \"(.+)\"")
    public static List<String> sendMoneyTransfers(int numOfTransfers, String amount) throws Exception {
        Logger.logStep(String.format("Send '%d' Money Transfers", numOfTransfers));
        CHS_Recipient.ensureDesiredEMTContactsAvailable();

        Map recipient = CHS_Recipient.getGetRecipient(1);
        List<String> paymentReferenceNumbers = new ArrayList<>();

        for (int i = 0; i < numOfTransfers; i++) {
            JSONObject bodyParameters = getMoneyTransferBody(recipient, amount);
            Response response = sendMoneyTransfer(bodyParameters);

            if (response.statusCode() == 200) {
                paymentReferenceNumbers.add(response.jsonPath().getString("paymentReferenceNumber"));
            }
        }
        Logger.logComment(String.format("List of Money Transfers sent in SIT env '%s': %s", getSITEnvironment(), paymentReferenceNumbers));
        return paymentReferenceNumbers;
    }

    /**
     * Send number of Money Transfers with amount
     *
     * @param numOfTransfers count of Money Transfers to send
     * @param amount         amount for Money Transfer
     * @return List of paymentReferenceNumbers in Money Transfers sent
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: Send \"(.+)\" number of Money Transfers with amount \"(.+)\" and Sender message \"(.+)\"")
    public static List<String> sendMoneyTransfers(int numOfTransfers, String amount, String message) throws Exception {
        Logger.logStep(String.format("Send '%d' Money Transfers", numOfTransfers));
        CHS_Recipient.ensureDesiredEMTContactsAvailable();

        Map recipient = CHS_Recipient.getGetRecipient(1);
        List<String> paymentReferenceNumbers = new ArrayList<>();

        for (int i = 0; i < numOfTransfers; i++) {
            JSONObject bodyParameters = getMoneyTransferBody(recipient, amount, message);
            Response response = sendMoneyTransfer(bodyParameters);

            if (response.statusCode() == 200) {
                paymentReferenceNumbers.add(response.jsonPath().getString("paymentReferenceNumber"));
            }
        }
        Logger.logComment(String.format("List of Money Transfers sent in SIT env '%s': %s", getSITEnvironment(), paymentReferenceNumbers));
        return paymentReferenceNumbers;
    }

    /**
     * Receive the Most Recent Money Transfer
     *
     * @param paymentReferenceNumber payment reference number of money transfer
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: Receive Money Transfer with Payment Reference Number \"(.+)\"")
    public static Response receiveMoneyTransfer(String paymentReferenceNumber) throws Exception {
        Response response;
        // Adding a re-try mechanism since in QA env, proper response takes time to update
        int retry = 0;
        while (true) {
            AutomationData.waitForFewSeconds();
            response = getReceiveMoneyTransfer(paymentReferenceNumber);
            if ((response.statusCode() == 200) || retry >= AutomationData.RE_TRY_3) {
                break;
            }
            retry++;
        }

        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Get Money Transfer Details for Payment Reference Number - %s. Response: %s", paymentReferenceNumber, response.prettyPrint()));
        JSONObject receiveBodyParameters = getReceiveMoneyTransferBody(response);
        return receiveMoneyTransfer(receiveBodyParameters);
    }

    /**
     * Cancel All Pending Money Requests
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Cancel all pending Money Transfers")
    public static void cancelAllPendingMoneyTransfers() throws Exception {
        Logger.logAction("Cancel all Pending Money Transfers");
        List<Map> pendingMoneyTransfers = getAllPendingMoneyTransfers();

        if (pendingMoneyTransfers.size() == 0) {
            Logger.logComment("There are NO Money Transfers to cancel");
        }
        // Iterate all pending money transfers to cancel
        for (Map moneyTransfer : pendingMoneyTransfers) {
            cancelMoneyTransfer(moneyTransfer);
        }
    }

    /**
     * Health Check Money Transfer APIs
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Health Check 'Money Transfer - Send / List / Cancel'")
    public static void healthCheckMoneyTransfer() throws Exception {
        Logger.logAction("CHS - EMT: Health Check 'Money Transfer - Send / List / Cancel'");

        /* ================= Send Money Transfer ================= */
        CHS_Recipient.ensureDesiredEMTContactsAvailable();
        Map recipient = CHS_Recipient.getGetRecipient(1);
        JSONObject bodyParameters = getMoneyTransferBody(recipient, defaultAmount);
        Response response = sendMoneyTransfer(bodyParameters);
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Send Money Transfer. Response: %s", response.prettyPrint()));
        String paymentReferenceNumber = response.jsonPath().getString("paymentReferenceNumber");
        Logger.logComment(String.format("Money Transfer Sent Payment Reference Number - %s", paymentReferenceNumber));

        /* ================= Check List Money Transfer ================= */
        response = listMoneyTransfers();
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to List Money Transfer. Response: %s", response.prettyPrint()));

        /* ================= Cancel Money Transfer ================= */
        response = cancelMoneyTransfer(getMoneyTransfer(paymentReferenceNumber));
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Cancel Money Transfer. Response: %s", response.prettyPrint()));

        /* ================= Check Money Transfer History status Cancelled ================= */
        Map moneyTransferHistory = getMoneyTransfer(paymentReferenceNumber);
        Assert.assertEquals(moneyTransferHistory.get("transferType"), "Regular", "Money Transfer type does NOT match");
        Assert.assertEquals(moneyTransferHistory.get("transferStatus"), "Cancelled", "Money Transfer status NOT Cancelled");
    }

    /**
     * EMT Resiliency Method - to Money Transfer Security Q&A Multiple times OR Receive Q&A previously failed txns based on payment refs in Data Sheet.
     * If Payment Refs are NOT in data sheet, this method will always try the Money Transfer Security Q&A path.
     * Else it will Receive all the Payment Refs security Q&A
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: Resiliency : Money Transfer Q&A Multiple Txns OR Receive Previously Failed QA Payment Refs")
    public static void chsEMTResiliencyMoneyTransferMultipleORReceivePreviouslyFailedQAPaymentRefs() throws Exception {
        SoftAssert softAssert = new SoftAssert();
        String logMessage;
        List<String> listOfPaymentRef = new ArrayList<>();
        try {
            listOfPaymentRef= AutomationData.getListOfPaymentReferenceNumbersForReceiveEMT();
        } catch (Throwable ex) {
            Logger.logComment("No Payment Reference Numbers available in Data Sheet, hence doing E2E Money Transfer Security Q&A");
        }

        // If Data Sheet does NOT have any payment reference numbers to receive, then execute the E2E Money Transfer flow for Q&A Transactions
        if (listOfPaymentRef.size() == 0) {
            int receiveCount = AutomationData.getReceiveCountForEMT();
            for (int i = 1; i <= receiveCount; i++) {
                Logger.logAction(String.format("Initiating E2E Money Transfer Send and Receive Q&A Transaction# %d", i));
                try {
                    e2eMoneyTransfer(1, defaultAmount, defaultMoneyTransferMessage);
                    logMessage = String.format("OK: Receive Q&A Transaction# %d", i);
                } catch (Throwable ex) {
                    logMessage = String.format("NOT OK: Receive Q&A Transaction# %d - Reason: %s", i, ex.getMessage());
                    Logger.logWarning(String.format("Failed Money Transfer Security Q&A for instance %d - Reason: %s", i, ex.getMessage()));
                    ex.printStackTrace();
                    softAssert.fail(String.format("Failed Money Transfer Security Q&A for instance %d - Reason: %s", i, ex.getMessage()));
                }
                BaseTest.sendPerfectoCommandToPublishOnReport(logMessage);
            }
        }
        // Else if payment reference numbers in data sheet, then use them to receive all payment references via Q&A transactions
        else {
            Response response;
            Logger.logComment(String.format("Receive Q&A for payment reference numbers: %s", listOfPaymentRef));
            AutomationData.switchCustomer(AutomationData.getAnotherCardNumberForETransfer(), AutomationData.getAnotherCardPasswordForETransfer(), AutomationData.FEATURE.ETRANSFER);
            for (String paymentRef : listOfPaymentRef) {
                try {
                    Logger.logComment(String.format("Initiating Receive Q&A for Payment Reference Number: %s", paymentRef));
                    response = receiveMoneyTransfer(paymentRef);
                    Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Receive Money Transfer. Response: %s", response.prettyPrint()));
                    logMessage = String.format("OK: Receive Q&A Payment Ref# %s", paymentRef);
                } catch (Throwable ex) {
                    storePaymentReferenceNumber(paymentRef);
                    logMessage = String.format("NOT OK: Receive Q&A Payment Ref# %s - Reason: %s", paymentRef, ex.getMessage());
                    Logger.logWarning(String.format("Failed Money Transfer Security Q&A for Payment Ref# %s - Reason: %s", paymentRef, ex.getMessage()));
                    ex.printStackTrace();
                    softAssert.fail(String.format("Failed Money Transfer Security Q&A for Payment Ref# %s - Reason: %s", paymentRef, ex.getMessage()));
                }
                BaseTest.sendPerfectoCommandToPublishOnReport(logMessage);
            }
        }

        BaseTest.sendPerfectoCommandToPublishOnReport(String.format("Failed PaymentRef: %s", getListOfStoredPaymentReferenceNumbers()));
        softAssert.assertAll();
    }

    /**
     * E2E Money Transfer with default recipient / amount / message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: E2E Money Transfer Send by Customer A and Receive by Customer B")
    public static void e2eMoneyTransferDefault() throws Exception {
        e2eMoneyTransfer(1, defaultAmount, defaultMoneyTransferMessage);
    }

    /**
     * E2E Money Transfer with default message
     *
     * @param recipientIndex - recipient Index
     * @param amount         - sender Amount
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: E2E scenarios for Money Transfer - Contact \"(.+)\", Amount \"(.+)\"")
    public static void e2eMoneyTransferWithRecipientAndAmount(int recipientIndex, String amount) throws Exception {
        e2eMoneyTransfer(recipientIndex, amount, defaultMoneyTransferMessage);
    }

    /**
     * E2E Money Transfer with Security Q&A
     *
     * @param recipientIndex - recipient Index
     * @param amount         - sender Amount
     * @param senderMessage  - sender Message
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: E2E scenarios for Money Transfer - Contact \"(.+)\", Amount \"(.+)\", Message \"(.+)\"")
    public static void e2eMoneyTransfer(int recipientIndex, String amount, String senderMessage) throws Exception {
        Logger.logStep(String.format("E2E scenarios for Money Transfer - Send / Receive / History \nwith Contact# '%d', Amount '$%s', Message '%s'", (recipientIndex + 1), amount, senderMessage));

        // Ensure Contacts are available
        AutomationData.switchCustomer(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword(), AutomationData.FEATURE.ETRANSFER);
        CHS_Recipient.ensureDesiredEMTContactsAvailable();

        /* ================= Send Money Transfer ================= */
        Logger.logAction("Customer A ==> Send Money Transfer");
        Map recipient = CHS_Recipient.getGetRecipient(recipientIndex);
        JSONObject bodyParameters = getMoneyTransferBody(recipient, amount, senderMessage);
        Response response = sendMoneyTransfer(bodyParameters);
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Send Money Transfer. Response: %s", response.prettyPrint()));
        String paymentReferenceNumber = response.jsonPath().getString("paymentReferenceNumber");
        Logger.logComment(String.format("Money Transfer Sent Payment Reference Number - %s", paymentReferenceNumber));
        storePaymentReferenceNumber(paymentReferenceNumber);

        /* ================= Receive Money Transfer ================= */
        Logger.logAction("Customer B ==> Receive Money Transfer");
        AutomationData.switchCustomer(AutomationData.getAnotherCardNumberForETransfer(), AutomationData.getAnotherCardPasswordForETransfer(), AutomationData.FEATURE.ETRANSFER);
        response = receiveMoneyTransfer(paymentReferenceNumber);
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Receive Money Transfer. Response: %s", response.prettyPrint()));
        removeStoredPaymentReferenceNumber(paymentReferenceNumber);

        /* ================= Check Sender History for Money Transfer - Receive Completed ================= */
        Logger.logAction("Customer A ==> Verify Money Transfer Sent History to check transfer type and status");
        AutomationData.switchCustomer(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword(), AutomationData.FEATURE.ETRANSFER);
        Map moneyTransferHistory = getMoneyTransfer(paymentReferenceNumber);
        Assert.assertEquals(moneyTransferHistory.get("transferType"), "Regular", "Money Transfer type does NOT match");
        Assert.assertEquals(moneyTransferHistory.get("transferStatus"), "Completed", "Money Transfer status NOT Completed");
    }

    /**
     * Get the Payment Id for a confirmation Number
     *
     * @param confirmationNumber - confirmation Number
     * @return - getPaymentId
     * @throws Exception
     */
    public static String getPaymentIdForConfirmationNumber(String confirmationNumber) throws Exception {
        List<Map> pendingMoneyTransLst = getAllPendingMoneyTransfers();
        for (Map pendingMoneyTrans : pendingMoneyTransLst) {
            if (pendingMoneyTrans.get("customerTransactionNumber").equals(confirmationNumber))
                Logger.logComment(String.format("Confirmation Number '%s' generated Payment ID '%s'", confirmationNumber,pendingMoneyTrans.get("paymentId")));
            return (String) pendingMoneyTrans.get("paymentId");
        }
        return null;
    }

    /**
     * Store payment reference numbers for Money Transfers on ThreadLocal instance
     * @param paymentRef - payment reference number to be stored
     * @throws Exception
     */
    public static void storePaymentReferenceNumber(String paymentRef) throws Exception {
        paymentReferenceNumbers.get().add(paymentRef);
    }

    /**
     * Remove a payment reference number for Money Transfers from ThreadLocal instance
     * @param paymentRef - payment reference number to be stored
     * @throws Exception
     */
    public static void removeStoredPaymentReferenceNumber(String paymentRef) throws Exception {
        paymentReferenceNumbers.get().remove(paymentRef);
    }

    /**
     * Get list of all payment reference numbers for Money Transfers saved on the ThreadLocal instance
     * @return
     * @throws Exception
     */
    public static List<String> getListOfStoredPaymentReferenceNumbers() throws Exception {
        return paymentReferenceNumbers.get();
    }
}
