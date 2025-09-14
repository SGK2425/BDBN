/**
 * Handles Channel Service API's for EMT - Money Request - get / fulfill / cancel / send / list
 * Created By - Roland Castelino - 25th Feb 2020
 */
package com.quantum.steps.api.chs.emt.moneyRequest;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.emt.BOS_getEMTProfile;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer;
import com.quantum.steps.api.chs.emt.profile.CHS_Profile;
import com.quantum.steps.api.chs.emt.recipient.CHS_Recipient;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.*;

public class CHS_MoneyRequest extends ChannelServices_Base {

    public static final String defaultAmount = "0.41";
    public static final String defaultMoneyRequestMessage = "Sent Money Request via API script";
    static final String defaultCancelMoneyRequestMessage = "Cancelled Money Request via API script";
    static final String defaultSenderName = "API Sender";

    /**
     * API to list Money Requests (history)
     * @return response
     * @throws Exception
     */
    private static Response listMoneyRequests() throws Exception {
        Logger.logAction("List Money Requests");
        Response response;
        RequestSpecification request = getRequestHeader();

        String profileID = CHS_Profile.getEMTProfileID();

        // URL to list money requests from history
        String url = String.format("%s%s%s", URL_Base, MoneyRequest.moneyRequestList, profileID);
        Logger.logComment(url);
        request.header("x-api-key", XAPIKEY);
        // List Money Requests
        response = sendRequest(request, Method.GET, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("List Money Request Success");
        } else {
            Logger.logWarning(String.format("Unable to List Money Requests - %s", statusCode));
        }
        return response;
    }

    /**
     * API to Cancel Money Request
     * @param moneyRequestReferenceNumber Money Request Reference Number
     * @return response
     * @throws Exception
     */
    private static Response cancelMoneyRequest(String moneyRequestReferenceNumber) throws Exception {
        Logger.logAction(String.format("Cancel Money Request Reference Number: %s", moneyRequestReferenceNumber));
        Response response;
        RequestSpecification request = getRequestHeader();
        request.header("x-api-key", XAPIKEY);
        String profileID = CHS_Profile.getEMTProfileID();

        // URL to cancel money requests from history
        String url = String.format("%s%s%s?profileId=%s", URL_Base, MoneyRequest.moneyRequestBase, moneyRequestReferenceNumber, profileID);
        Logger.logComment(url);

        // Body to cancel Money Request
        JSONObject parameters = new JSONObject();
        parameters.put("profileId", profileID);
        parameters.put("moneyRequestReferenceNumber", moneyRequestReferenceNumber);
        parameters.put("memoText", defaultCancelMoneyRequestMessage);
        request.body(parameters);

        // Cancel Money Request
        response = sendRequest(request, Method.PUT, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Cancel Money Request Success");
        } else {
            Logger.logWarning(String.format("Unable to Cancel Money Request - %s", statusCode));
        }
        return response;
    }

    /**
     * API to Send Money Request
     * @param bodyParameters body parameters
     * @return response
     * @throws Exception
     */
    private static Response sendMoneyRequest(JSONObject bodyParameters) throws Exception {
        Logger.logAction("Send Money Request");

        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to send money request
        String url = String.format("%s%s", URL_Base, MoneyRequest.moneyRequestBase);
        Logger.logComment(url);
        request.header("x-api-key", XAPIKEY);
        request.body(bodyParameters);

        // Send Money Request
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Money Request Send Success");
        } else {
            Logger.logWarning(String.format("Unable to Send Money Request - %s", statusCode));
        }
        return response;
    }

    /**
     * API to Get Money Request Details
     * @param paymentRequestReferenceNumber money request reference number
     * @return response
     * @throws Exception
     */
    private static Response getReceiveMoneyRequest(String paymentRequestReferenceNumber) throws Exception {
        Logger.logAction("Get Money Request Details");
        Response response;
        RequestSpecification request = getRequestHeader();

        String profileId = CHS_Profile.getEMTProfileID();

        // URL to Get Money Request Details
        String url = String.format("%s%s%s?profileId=%s", URL_Base, MoneyRequest.moneyRequestBase, paymentRequestReferenceNumber, profileId);
        Logger.logComment(url);

        // Get Money Request Details
        response = sendRequest(request, Method.GET, url);
        request.header("x-api-key", XAPIKEY);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Get Money Request Details Success");
        } else {
            Logger.logWarning(String.format("Unable to Get Money Request Details - %s", statusCode));
        }
        return response;
    }

    /**
     * API FulFill Money Request
     * @param bodyParameters JSONObject of body parameters
     * @return response
     * @throws Exception
     */
    private static Response fulFillMoneyRequest(JSONObject bodyParameters) throws Exception {
        Logger.logAction("FulFill Money Request");
        Response response;
        RequestSpecification request = getRequestHeader();

        String paymentRequestReferenceNumber = bodyParameters.get("paymentRequestReferenceNumber").toString();
        request.header("x-api-key", XAPIKEY);
        // URL to FulFill Money Request
        String url = String.format("%s%s%s", URL_Base, MoneyRequest.moneyRequestBase, paymentRequestReferenceNumber);
        Logger.logComment(url);

        // Body to FulFill Money Request
        request.body(bodyParameters);

        // FulFill Money Request
        response = sendRequest(request, Method.PUT, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("FulFill Money Request Success");
        } else {
            Logger.logWarning(String.format("Unable to FulFill Money Request - %s", statusCode));
        }

        return response;
    }

    /**
     * Get Money Request Body
     * @param recipient recipient Map / block
     * @param amount amount of transfer
     * @return Money Transfer Body
     * @throws Exception
     */
    private static JSONObject getMoneyRequestBody(Map recipient, String amount) throws Exception {
        String recipientId = CHS_Recipient.getRecipientId(recipient);
        return getMoneyRequestBody(recipientId, defaultSenderName, amount, defaultMoneyRequestMessage);
    }

    /**
     * Get Money Request Body
     * @param recipient recipient Map / block
     * @param amount amount of transfer
     * @param message message to send
     * @return Money Transfer Body
     * @throws Exception
     */
    private static JSONObject getMoneyRequestBody(Map recipient, String amount, String message) throws Exception {
        String recipientId = CHS_Recipient.getRecipientId(recipient);
        return getMoneyRequestBody(recipientId, defaultSenderName, amount, message);
    }

    /**
     * Get Money Request Body
     * @param recipientId recipientID
     * @param accountHolderName accountHolderName
     * @param amount amount
     * @param message message
     * @return Money Transfer Body
     * @throws Exception
     */
    private static JSONObject getMoneyRequestBody(String recipientId, String accountHolderName, String amount, String message) throws Exception {

        String profileID = CHS_Profile.getEMTProfileID();
        String senderAccountNumber = BOS_getEMTProfile.getAnAccountToCredit();
        String transitNumber = testData.getTransitNumber(senderAccountNumber);
        String accountNumber = testData.getAccountNumber(senderAccountNumber);

        long expiryDate = getExpiryDateAfterDays(defaultExpireDays);

        JSONObject bodyParameters = new JSONObject();
        bodyParameters.put("profileId", profileID);
        bodyParameters.put("recipientId", recipientId);
        bodyParameters.put("accountHolderName", accountHolderName);
        bodyParameters.put("transitNumber", transitNumber);
        bodyParameters.put("accountNumber", accountNumber);
        bodyParameters.put("moneyRequestAmount", amount);
        bodyParameters.put("currency", defaultCurrency);
        bodyParameters.put("expiryTimestamp", expiryDate);
        bodyParameters.put("memoText", message);
        bodyParameters.put("isFulfillAmountEditable", false);
        return bodyParameters;
    }

    /**
     * Get FulFill Money Request Body
     * @param requestDetailsResponse Response from getMoneyRequest API
     * @return FulFill Money Request Body
     * @throws Exception
     */
    private static JSONObject getFulFillMoneyRequestBody(Response requestDetailsResponse) throws Exception {

        String profileID = CHS_Profile.getEMTProfileID();
        String fulFillerAccountNumber = BOS_getEMTProfile.getAnAccountToDebit();
        String transitNumber = testData.getTransitNumber(fulFillerAccountNumber);
        String accountNumber = testData.getAccountNumber(fulFillerAccountNumber);

        JSONObject bodyParameters = new JSONObject();
        bodyParameters.put("profileId", profileID);
        bodyParameters.put("paymentRequestReferenceNumber", requestDetailsResponse.jsonPath().getString("paymentRequestReferenceNumber"));
        bodyParameters.put("senderName", defaultSenderName);
        bodyParameters.put("recipientName", requestDetailsResponse.jsonPath().getString("requestorName"));
        bodyParameters.put("recipientEmail", requestDetailsResponse.jsonPath().getString("requestorEmail"));
        bodyParameters.put("transitNumber", transitNumber);
        bodyParameters.put("accountNumber", accountNumber);
        bodyParameters.put("transactionAmount", requestDetailsResponse.jsonPath().getString("requestAmount"));
        bodyParameters.put("currency", defaultCurrency);
        bodyParameters.put("expiryDate", requestDetailsResponse.jsonPath().getString("expiryDate"));
        bodyParameters.put("memoText", requestDetailsResponse.jsonPath().getString("memoText"));
        bodyParameters.put("tbsRegisterDate", requestDetailsResponse.jsonPath().getString("expiryDate") );
        bodyParameters.put("authenticationMethod", "PASSWORD");

        return bodyParameters;
    }

    /**
     * Get all Money Requests as a List
     * @return List of Map of each Money Request
     * @throws Exception
     */
    public static List<Map> getAllMoneyRequests() throws Exception {
        Logger.logAction("Get all Money Requests");
        Response response = listMoneyRequests();
        List<Map> allMoneyRequests = response.jsonPath().getList("moneyRequestList");
        return allMoneyRequests;
    }

    /**
     * Get list of all Pending Money Requests
     * @return List of Map of all Pending Money Requests
     * @throws Exception
     */
    private static List<Map> getAllPendingMoneyRequests() throws Exception {
        Logger.logAction("Getting all Pending Money Requests");

        // List of each Money Request stored as a Map
        List<Map> allMoneyRequests = getAllMoneyRequests();
        List<Map> pendingMoneyRequests = new ArrayList<>();

        // Iterate each Money Request to check status
        for (Map moneyRequest : allMoneyRequests) {
            String status = moneyRequest.get("moneyRequestStatus").toString();
            if (status.equals("AVAILABLE") || status.equals("NOTIFICATION_FAILED")) {
                pendingMoneyRequests.add(moneyRequest);
            }
        }
        return pendingMoneyRequests;
    }

    /**
     * Get List of all Money Request Reference Numbers
     * @return List of all Money Request Reference Numbers
     * @throws Exception
     */
    public static List<String> getAllMoneyRequestReferenceNumbers() throws Exception {
        Logger.logAction("Get all Money Request Reference Numbers");
        Response response = listMoneyRequests();
        List<String> allMoneyRequests = response.jsonPath().getList("moneyRequestList.moneyRequestReferenceNumber");
        return allMoneyRequests;
    }

    /**
     * Get list of all Pending Money Request Reference Numbers
     * @return List of all Pending Money Request Reference Numbers
     * @throws Exception
     */
    private static List<String> getAllPendingMoneyRequestReferenceNumbers() throws Exception {
        Logger.logAction("Getting all Pending Money Request Reference Numbers");

        // List of each Money Request stored as a Map
        List<Map> allMoneyRequests = getAllMoneyRequests();
        List<String> pendingMoneyRequests = new ArrayList<>();

        // Iterate each Money Request to check status
        for (Map moneyRequest : allMoneyRequests) {
            String status = moneyRequest.get("moneyRequestStatus").toString();
            if (status.equals("AVAILABLE") || status.equals("NOTIFICATION_FAILED")) {
                pendingMoneyRequests.add(moneyRequest.get("moneyRequestReferenceNumber").toString());
            }
        }
        return pendingMoneyRequests;
    }

    /**
     * Get list of all Pending Money Request Reference Numbers
     * @return List of all Pending Money Request Reference Numbers
     * @throws Exception
     */
    private static List<String> getAllPendingMoneyRequestBeforeHoursReferenceNumbers(int hour) throws Exception {
        Logger.logAction(String.format("Getting all Pending Money Request Reference Numbers Before hour: %d", hour));

        // List of each Money Request stored as a Map
        List<Map> allMoneyRequests = getAllMoneyRequests();
        List<String> pendingMoneyRequestsBeforeHours = new ArrayList<>();

        // Iterate each Money Request to check status and timestamp
        for (Map moneyRequest : allMoneyRequests) {
            String moneyRequestDate = moneyRequest.get("moneyRequestDate").toString();
            String status = moneyRequest.get("moneyRequestStatus").toString();
            if ((status.equals("AVAILABLE") || status.equals("NOTIFICATION_FAILED"))
                    && isTimeStampBeforeHour(moneyRequestDate, hour)) {
                pendingMoneyRequestsBeforeHours.add(moneyRequest.get("moneyRequestReferenceNumber").toString());
            }

        }
        return pendingMoneyRequestsBeforeHours;
    }

    /**
     * Get Map of Money Request for the mentioned moneyRequestReferenceNumber
     * @param moneyRequestReferenceNumber moneyRequestReferenceNumber
     * @return Map of Money Request
     * @throws Exception
     */
    public static Map getMoneyRequest(String moneyRequestReferenceNumber) throws Exception {
        Logger.logAction(String.format("Get Money Request with moneyRequestReferenceNumber - %s", moneyRequestReferenceNumber));

        // List of each Money Request stored as a Map
        List<Map> allMoneyTransfers = getAllMoneyRequests();
        // Iterate each Money Request to check paymentReferenceNumber
        for (Map moneyTransfer : allMoneyTransfers) {
            if (moneyTransfer.get("moneyRequestReferenceNumber").toString().equals(moneyRequestReferenceNumber)) {
                return moneyTransfer;
            }
        }
        throw new Exception(String.format("Money Request with moneyRequestReferenceNumber - %s, NOT Found", moneyRequestReferenceNumber));
    }

    /**
     *  Get the Payment Request Id for a confirmation Number
     * @param confirmationNumber - confirmation Number
     * @return - paymentRequestId
     * @throws Exception
     */
    public static String getPaymentRequestIdForConfirmationNumber(String confirmationNumber) throws Exception{
        List<Map> pendingMoneyRequestLst = getAllPendingMoneyRequests();
        for (Map pendingMoneyReq : pendingMoneyRequestLst) {
            if (pendingMoneyReq.get("confirmationNumber").equals(confirmationNumber)) {
                Logger.logComment(String.format("Payment Request Id : '%s'", pendingMoneyReq.get("moneyRequestReferenceNumber")));
                return (String) pendingMoneyReq.get("moneyRequestReferenceNumber");
            }
        }
        return null;
    }

    /**
     * Cancel All Pending Money Requests
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT:  Cancel all pending Money Requests")
    public static void cancelAllPendingMoneyRequests() throws Exception {
        Logger.logAction("Cancel all Pending Money Requests");
        List<String> pendingMoneyRequests = getAllPendingMoneyRequestReferenceNumbers();

        if (pendingMoneyRequests.size() == 0) {
            Logger.logComment("There are NO Money Requests to cancel");
        }
        // Iterate all pending money requests to cancel
        for (String moneyRequest : pendingMoneyRequests) {
            cancelMoneyRequest(moneyRequest);
        }
    }

    /**
     * Cancel All Pending Money Requests that were initiated before the specified number of hours
     * @param hour number of hours prior to which all money requests are to be cancelled.
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Setup: Cancel pending Money Requests that were initiated before \"(.+)\" hours")
    public static void cancelMoneyRequestsBeforeHours(int hour) throws Exception {
        Logger.logAction(String.format("Cancel all Pending Money Requests that were before hour: %d", hour));
        List<String> pendingMoneyRequestsBeforeHours = getAllPendingMoneyRequestBeforeHoursReferenceNumbers(hour);

        if (pendingMoneyRequestsBeforeHours.size() == 0) {
            Logger.logComment(String.format("There are NO Money Requests active that were before '%d' hours that need to be cancelled", hour));
        }

        // Iterate all pending money requests to cancel
        for (String moneyRequest : pendingMoneyRequestsBeforeHours) {
            cancelMoneyRequest(moneyRequest);
        }
    }

    /**
     * Send Number of Money Requests with defaults
     * @param numOfRequests count of money requests to generate
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: Send \"(.+)\" number of Money Requests")
    public static List<String> sendMoneyRequests(int numOfRequests) throws Exception {
        Logger.logStep(String.format("Send '%d' Money Requests", numOfRequests));
        CHS_Recipient.ensureDesiredEMTContactsAvailable();
        List<Integer> givenList = Arrays.asList(0, 1, 2);
        Random rand = new Random();
        int randomIndex = givenList.get(rand.nextInt(givenList.size()));
        Logger.logComment("Random Index picked: " + randomIndex);
        Map recipient = CHS_Recipient.getGetRecipient(randomIndex);
        List<String> moneyRequestReferenceNumbers = new ArrayList<>();

        for (int i = 0; i < numOfRequests; i++) {
            JSONObject bodyParameters = getMoneyRequestBody(recipient, defaultAmount);
            Response response = sendMoneyRequest(bodyParameters);

            if (response.statusCode() == 200) {
                moneyRequestReferenceNumbers.add(response.jsonPath().getString("moneyRequestReferenceNumber"));
            }
        }
        Logger.logComment(String.format("List of Money Requests sent in SIT env '%s': %s", getSITEnvironment(), moneyRequestReferenceNumbers));

        return moneyRequestReferenceNumbers;
    }

    /**
     * Send Number of Money Requests with amount
     * @param numOfRequests count of money requests to generate
     * @param amount amount of request
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: Send \"(.+)\" number of Money Requests for amount \"(.+)\"")
    public static List<String> sendMoneyRequests(int numOfRequests, String amount) throws Exception {
        Logger.logStep(String.format("Send '%d' Money Requests", numOfRequests));
        CHS_Recipient.ensureDesiredEMTContactsAvailable();

        Map recipient = CHS_Recipient.getGetRecipient(1);
        List<String> moneyRequestReferenceNumbers = new ArrayList<>();

        for (int i = 0; i < numOfRequests; i++) {
            JSONObject bodyParameters = getMoneyRequestBody(recipient, amount);
            Response response = sendMoneyRequest(bodyParameters);

            if (response.statusCode() == 200) {
                moneyRequestReferenceNumbers.add(response.jsonPath().getString("moneyRequestReferenceNumber"));
            }
        }
        Logger.logComment(String.format("List of Money Requests sent in SIT env '%s': %s", getSITEnvironment(), moneyRequestReferenceNumbers));

        return moneyRequestReferenceNumbers;
    }

    /**
     * Send Number of Money Requests with amount and message
     * @param numOfRequests count of money requests to generate
     * @param amount amount of request
     * @param message message of request
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: Send \"(.+)\" number of Money Requests for amount \"(.+)\" and Requestor message \"(.+)\"")
    public static void sendMoneyRequests(int numOfRequests, String amount, String message) throws Exception {
        Logger.logStep(String.format("Send '%d' Money Requests", numOfRequests));
        CHS_Recipient.ensureDesiredEMTContactsAvailable();

        Map recipient = CHS_Recipient.getGetRecipient(1);
        List<String> moneyRequestReferenceNumbers = new ArrayList<>();

        for (int i = 0; i < numOfRequests; i++) {
            JSONObject bodyParameters = getMoneyRequestBody(recipient, amount, message);
            Response response = sendMoneyRequest(bodyParameters);

            if (response.statusCode() == 200) {
                moneyRequestReferenceNumbers.add(response.jsonPath().getString("moneyRequestReferenceNumber"));
            }
        }
        Logger.logComment(String.format("List of Money Requests sent in SIT env '%s': %s", getSITEnvironment(), moneyRequestReferenceNumbers));
    }

    /**
     * FulFill the Most Recent Money Request
     * @param requestReferenceNumber reference number of money request
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: FulFill Money Request with Request Reference Number \"(.+)\"")
    public static Response fulFillMoneyRequest(String requestReferenceNumber) throws Exception {
        Response response;
        // Adding a re-try mechanism since in QA env, proper response takes time to update
        int retry = 0;
        while (true) {
            AutomationData.waitForFewSeconds();
            response = getReceiveMoneyRequest(requestReferenceNumber);
            if ((response.statusCode() == 200) || retry >= AutomationData.RE_TRY_3) {
                break;
            }
            retry++;
        }

        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Get Money Request Details for Request Reference Number - %s. Response: %s", requestReferenceNumber, response.prettyPrint()));
        JSONObject fulFillBodyParameters = getFulFillMoneyRequestBody(response);
        return  fulFillMoneyRequest(fulFillBodyParameters);
    }

    /**
     * Health Check Money Request APIs
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Health Check 'Money Request - Send / List / Cancel'")
    public static void healthCheckMoneyRequest() throws Exception {
        Logger.logAction("CHS - EMT: Health Check 'Money Request - Send / List / Cancel'");

        /* ================= Send Money Request ================= */
        CHS_Recipient.ensureDesiredEMTContactsAvailable();
        Map recipient = CHS_Recipient.getGetRecipient(1);
        JSONObject bodyParameters = getMoneyRequestBody(recipient, defaultAmount);
        Response response = sendMoneyRequest(bodyParameters);
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Send Money Request. Response: %s", response.prettyPrint()));
        String moneyRequestReferenceNumber = response.jsonPath().getString("moneyRequestReferenceNumber");

        /* ================= List Money Requests ================= */
        response = listMoneyRequests();
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to List Money Request. Response: %s", response.prettyPrint()));

        /* ================= Cancel Money Request ================= */
        response = cancelMoneyRequest(moneyRequestReferenceNumber);
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Cancel Money Request. Response: %s", response.prettyPrint()));

        /* ================= Check Requester History for Money Request - Cancelled ================= */
        Map moneyRequestHistory = getMoneyRequest(moneyRequestReferenceNumber);
        String status = moneyRequestHistory.get("moneyRequestStatus").toString();
        if (status.equals("CANCELLED")) {
            Logger.logComment(String.format("Money Request '%s' Status is '%s'", moneyRequestReferenceNumber, status));
        } else {
            Logger.logWarning(String.format("History status for Cancel Money Request Failed. Money Request '%s' Status is '%s'", moneyRequestReferenceNumber, status));
            throw new Exception(String.format("History status for Cancel Money Request Failed. Money Request '%s' Status is '%s'", moneyRequestReferenceNumber, status));
        }
    }

    /**
     * E2E Money Request with default recipient / amount / message
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: E2E Money Request by Customer A and FulFill by Customer B")
    public static void e2eMoneyRequestDefault() throws Exception {
        e2eMoneyRequest(1, defaultAmount, defaultMoneyRequestMessage);
    }

    /**
     * E2E Money Request with default message
     * @param recipientIndex - recipient Index
     * @param amount - request Amount
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: E2E scenarios for Money Request - Contact \"(.+)\", Amount \"(.+)\"")
    public static void e2eMoneyRequestWithRecipientAndAmount(int recipientIndex, String amount) throws Exception {
        e2eMoneyRequest(recipientIndex, amount, defaultMoneyRequestMessage);
    }

    /**
     * E2E Money Request
     * @param recipientIndex - recipient Index
     * @param amount - request Amount
     * @param requesterMessage - requester  Message
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: E2E scenarios for Money Request - Contact \"(.+)\", Amount \"(.+)\", Message \"(.+)\"")
    public static void e2eMoneyRequest(int recipientIndex, String amount, String requesterMessage) throws Exception {
        Logger.logStep(String.format("E2E scenarios for Money Request - Request Money / FulFill / History \nwith Contact# '%d', Amount '$%s', Message '%s'", (recipientIndex + 1), amount, requesterMessage));

        // Ensure Contacts are available
        AutomationData.switchCustomer(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword(), AutomationData.FEATURE.ETRANSFER);
        CHS_Recipient.ensureDesiredEMTContactsAvailable();

        /* ================= Send Money Request ================= */
        Logger.logAction("Customer A ==> Send Money Request");
        Map recipient = CHS_Recipient.getGetRecipient(recipientIndex);
        JSONObject bodyParameters = getMoneyRequestBody(recipient, amount, requesterMessage);
        Response response = sendMoneyRequest(bodyParameters);
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Send Money Request. Response: %s", response.prettyPrint()));
        String moneyRequestReferenceNumber = response.jsonPath().getString("moneyRequestReferenceNumber");
        Logger.logComment(String.format("Money Request Sent Reference Number - %s", moneyRequestReferenceNumber));

        /* ================= FulFill Money Request ================= */
        Logger.logAction("Customer B ==> FulFill Money Request");
        AutomationData.switchCustomer(AutomationData.getAnotherCardNumberForETransfer(), AutomationData.getAnotherCardPasswordForETransfer(), AutomationData.FEATURE.ETRANSFER);
        response = fulFillMoneyRequest(moneyRequestReferenceNumber);
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to FulFill Money Request. Response: %s", response.prettyPrint()));
        String paymentReferenceNumber = response.jsonPath().getString("paymentReferenceNumber");

        /* ================= Check FulFiller History for FulFilled Money Request - FulFill Completed ================= */
        Logger.logAction("Customer B ==> Verify Money Sent History to check transfer type and status");
        AutomationData.waitForFewSeconds();
        Map moneyTransferHistory = CHS_MoneyTransfer.getMoneyTransfer(paymentReferenceNumber);
        Assert.assertEquals(moneyTransferHistory.get("transferType"), "Fulfill", "Money Transfer type does NOT match");
        String status = moneyTransferHistory.get("transferStatus").toString();

        // Status can be 'Completed' if eTransferDeposit in SIT env, else 'PaymentRequested'
        if (status.equals("Completed") || status.equals("PaymentRequested")) {
            Logger.logComment(String.format("Money Transfer (Fulfill) '%s' Status is '%s'", paymentReferenceNumber, status));
        } else {
            Logger.logWarning(String.format("History status for Money Transfer (Fulfill) Failed. Money Transfer '%s' Status is '%s'", paymentReferenceNumber, status));
            throw new Exception(String.format("History status for Money Transfer (Fulfill) Failed. Money Transfer '%s' Status is '%s'", paymentReferenceNumber, status));
        }

        /* ================= Check Requester History for Money Request - Deposited Completed OR Fulfilled ================= */
        Logger.logAction("Customer A ==> Verify Money Requested History for Money Request status");
        AutomationData.switchCustomer(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword(), AutomationData.FEATURE.ETRANSFER);
        Map moneyRequestHistory = getMoneyRequest(moneyRequestReferenceNumber);
        status = moneyRequestHistory.get("moneyRequestStatus").toString();

        // Status can be 'DEPOSIT_COMPLETE' if eTransferDeposit in SIT env, else 'FULFILLED'
        if (status.equals("DEPOSIT_COMPLETE") || status.equals("FULFILLED")) {
            Logger.logComment(String.format("Money Request '%s' Status is '%s'", moneyRequestReferenceNumber, status));
        } else {
            Logger.logWarning(String.format("History status for FulFill Failed. Money Request '%s' Status is '%s'", moneyRequestReferenceNumber, status));
            throw new Exception(String.format("History status for FulFill Failed. Money Request '%s' Status is '%s'", moneyRequestReferenceNumber, status));
        }
    }
}
