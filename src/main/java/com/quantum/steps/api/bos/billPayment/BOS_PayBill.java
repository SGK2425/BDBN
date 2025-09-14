/**
 * Holds Methods for BOS API's - Bill Payments- Pay Bill
 * Created by Vivek Gupta on 2021-04-28
 */
package com.quantum.steps.api.bos.billPayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

public class BOS_PayBill extends BOS_Base {


    static ThreadLocal<List<String>> payBillRefNumbersCreatedInSession = ThreadLocal.withInitial(ArrayList::new);
    static ThreadLocal<List<String>> schRecurringReferIdsCreatedInSession = ThreadLocal.withInitial(ArrayList::new);
    static ThreadLocal<List<Map>> paymentResponseListCreatedInSession = ThreadLocal.withInitial(ArrayList::new);
    static ThreadLocal<List<Map>> billPaymentAccountListCreatedInSession = ThreadLocal.withInitial(ArrayList::new);

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Pay Bill
     *
     * @return response
     * @throws Exception
     */
    private static Response payBill(JSONObject body) throws Exception {
        Logger.logAction("BOS - Pay Bill");

        // URL to Pay Bill
        String url = String.format("%s%s", URL_Base, API.payBill);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = body;

        RequestSpecification request = requestBuilder(Node.payBill, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for One time Pay Bill
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBodyOnce(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        List<Map> accountsFrom;
        List<Map> accountsTo;
        switch (whatBodyType) {
            case SUCCESS:
                // Get Accounts for Transfers
                accountsFrom = BOS_InitPayBill.getAccountsWithCondition(Key.fromAccountList, CAD, "BANK_ACCOUNT");
                // Assert that accounts are available
                Assert.assertTrue(accountsFrom.size() >= 1, "Need at least 1 Account available to Transfer From: CAD BANK_ACCOUNT");
                int index = 0;
                boolean accountNonZeroBalance = false;
                for (Map accountFrom : accountsFrom) {
                    BigDecimal balance = new BigDecimal((String) accountFrom.get(Key.balance));
                    if (balance.compareTo(BigDecimal.ZERO) > 0) {
                        accountNonZeroBalance = true;
                        break;
                    }
                    Logger.logComment(String.format("'%s' Account has zero balance", accountFrom.get(Key.number)));
                    index++;
                }
                Assert.assertTrue(accountNonZeroBalance, "No non zero BANK_ACCOUNT found for the logged in card");
                JSONObject billPaymentEntry = new JSONObject();
                billPaymentEntry.put(Key.accountFromIndex, accountsFrom.get(index).get(Key.accountFromIndex));
                billPaymentEntry.put(Key.amount, AutomationData.getAmount());
                billPaymentEntry.put(Key.payeeId, AutomationData.getBillerID());
                billPaymentEntry.put(Key.payeeAccountNumber, AutomationData.getBillerAccountNumber());
                billPaymentEntry.put(Key.type, "Once");
                TimeZone.setDefault(AutomationData.DefaultTimeZone);
                billPaymentEntry.put(Key.paymentDate, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
                BodyRq.put(Key.billPaymentEntries, Arrays.asList(billPaymentEntry));
                BodyRq.put(Key.transactionToken, BOS_InitPayBill.getTransactionToken());
                return BodyRq;
            default:
                break;
        }
        return null;
    }

    /**
     * Body for Recurring (Scheduled) Bill Payment
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBodyRecurring(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        List<Map> accountsFrom;
        List<Map> accountsTo;
        switch (whatBodyType) {
            case SUCCESS:
                // Get Accounts for Transfers
                accountsFrom = BOS_InitPayBill.getAccountsWithCondition(Key.fromAccountList, CAD, "BANK_ACCOUNT");
                // Assert that accounts are available
                Assert.assertTrue(accountsFrom.size() >= 1, "Need at least 1 Account available to Transfer From: CAD BANK_ACCOUNT");
                int index = 0;
                boolean accountNonZeroBalance = false;
                for (Map accountFrom : accountsFrom) {
                    BigDecimal balance = new BigDecimal((String) accountFrom.get(Key.balance));
                    if (balance.compareTo(BigDecimal.ZERO) > 0) {
                        accountNonZeroBalance = true;
                        break;
                    }
                    Logger.logComment(String.format("'%s' Account has zero balance", accountFrom.get(Key.number)));
                    index++;
                }
                Assert.assertTrue(accountNonZeroBalance, "No non zero BANK_ACCOUNT found for the logged in card");
                JSONObject billPaymentEntry = new JSONObject();
                billPaymentEntry.put(Key.accountFromIndex, accountsFrom.get(index).get(Key.accountFromIndex));
                billPaymentEntry.put(Key.amount, AutomationData.getAmount());
                billPaymentEntry.put(Key.payeeId, AutomationData.getBillerID());
                billPaymentEntry.put(Key.payeeAccountNumber, AutomationData.getBillerAccountNumber());
                billPaymentEntry.put(Key.type, "Recurring");
                TimeZone.setDefault(AutomationData.DefaultTimeZone);
                Calendar cal = Calendar.getInstance();
                cal.add(Calendar.DATE, 10);
                Logger.logComment(String.format("Scheduling payment for the '%s' Date", cal.getTime()));
                billPaymentEntry.put(Key.paymentDate, new SimpleDateFormat("yyyy-MM-dd").format(cal.getTime()));
                JSONObject recurringInstruction = new JSONObject();
                recurringInstruction.put(Key.frequency, AutomationData.defaultUpcomingTransferDetails.get(Key.frequency));
                recurringInstruction.put(Key.endingType, AutomationData.defaultUpcomingTransferDetails.get(Key.endingType));
                recurringInstruction.put(Key.numberOfOccurances, AutomationData.defaultUpcomingTransferDetails.get(Key.numberOfOccurances));
                recurringInstruction.put(Key.startDate, new SimpleDateFormat("yyyy-MM-dd").format(cal.getTime()));
                billPaymentEntry.put(Key.recurringInstruction, recurringInstruction);
                BodyRq.put(Key.billPaymentEntries, Arrays.asList(billPaymentEntry));
                BodyRq.put(Key.transactionToken, BOS_InitPayBill.getTransactionToken());
                return BodyRq;
            default:
                break;
        }
        return null;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Pay Bill : Pay Bill - One time(today) - Success
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Pay Bill : One time Bill Pay")
    public static Response bosPayBill() throws Exception {
        Logger.logStep("BOS - Pay Bill : One Time Bill pay");
        // BOS One Time Pay Bill
        Response response = bosOneTimePayBill(getBodyOnce(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.payBill), response);
        return response;
    }

    /**
     * Step: Pay Bill : Pay Bill - Recurring (future date) - Success
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Pay Bill : Scheduled Recurring Bill Payment")
    public static Response bosScheduledRecurringBillPayment() throws Exception {
        Logger.logStep("BOS - Bill Payment : Scheduled Recurring Bill Payment");
        // Initiate Pay Bill (Recurring)
        Response response = bosScheduledRecurringBillPayment(getBodyRecurring(ResponseType.SUCCESS));
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Core method to send Success BOS API one time transfer with body
     *
     * @param body body for one time transfer
     * @return response
     * @throws Exception
     */
    public static Response bosOneTimePayBill(JSONObject body) throws Exception {
        Response response = payBill(body);
        assertBOSCallSuccess(getResponseNode(Node.payBill), response);
        List<String> referenceNumberLst = response.jsonPath().getList(String.format("%s.%s.%s.%s", getResponseNode(Node.payBill), BodyRs, Key.paymentResponseList, Key.referenceNumber));
        List<Map> billPaymentResponseLst = response.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.payBill), BodyRs, BOS_Base.Key.paymentResponseList));
        List<Map> billPaymentAccountList = response.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.payBill), BodyRs, BOS_Base.Key.billPaymentAccountList));
        for (String referenceNumber : referenceNumberLst) {
            Assert.assertTrue(referenceNumber.length() > 0,String.format("Reference Number generated for One Time Transfer blank in response '%s'",response));
            Logger.logComment("Reference Number generated for One Time Transfer " + referenceNumber);
            addPayBillRefNumberCreatedInSession(referenceNumber);
        }
        setPaymentResponseListCreatedInSession(billPaymentResponseLst);
        setBillPaymentAccountListCreatedInSession(billPaymentAccountList);
        return response;
    }

    /**
     * Core method to send Success BOS API scheduled recurring Bill Payment with body
     *
     * @param body body with recurring instructions
     * @return response
     * @throws Exception
     */
    public static Response bosScheduledRecurringBillPayment(JSONObject body) throws Exception {
        Response response = payBill(body);
        assertBOSCallSuccess(getResponseNode(Node.payBill), response);
        // Get the instruction id of recurring transfer and add to ThreadLocal list of instruction ids
        List<String> referenceNumberLst = response.jsonPath().getList(String.format("%s.%s.%s.%s", getResponseNode(Node.payBill), BodyRs, Key.paymentResponseList, Key.referenceNumber));
        List<Map> billPaymentResponseLst = response.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.payBill), BodyRs, BOS_Base.Key.paymentResponseList));
        List<Map> billPaymentAccountList = response.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.payBill), BodyRs, BOS_Base.Key.billPaymentAccountList));
        for (String referenceNumber : referenceNumberLst) {
            Assert.assertTrue(referenceNumber!="",String.format("Reference Number is blank for response '%s'",response.body().prettyPrint()));
            Logger.logComment("Reference Number generated for Scheduled Reoccurring Transfer " + referenceNumber);
            addSchRecurringReferIdsCreatedInSession(referenceNumber);
        }
        setPaymentResponseListCreatedInSession(billPaymentResponseLst);
        setBillPaymentAccountListCreatedInSession(billPaymentAccountList);
        return response;
    }

    /**
     * Add a PayBill reference number created in session
     *
     * @param referenceNumber transfer reference number
     * @throws Exception
     */
    public static void addPayBillRefNumberCreatedInSession(String referenceNumber) throws Exception {
        payBillRefNumbersCreatedInSession.get().add(referenceNumber);
    }

    /**
     * Get list of Pay Bill reference numbers created in session
     *
     * @return list of transfer reference numbers created in session
     * @throws Exception
     */
    public static List<String> getPayBillRefNumbersCreatedInSession() throws Exception {
        return payBillRefNumbersCreatedInSession.get();
    }

    /**
     * Add a List of Scheduled recurring Pay Bill Reference ID created in session
     *
     * @param instructionId recurring transfer instruction id
     * @throws Exception
     */
    public static void addSchRecurringReferIdsCreatedInSession(String instructionId) throws Exception {
        schRecurringReferIdsCreatedInSession.get().add(instructionId);
        Logger.logComment(String.format("Instruction Id's added in session: %s", getSchRecurringReferIdsCreatedInSession()));
    }

    /**
     * Get List of Scheduled recurring Pay Bill Reference ID created in session
     *
     * @return list of recurring transfer instruction id created in session
     * @throws Exception
     */
    public static List<String> getSchRecurringReferIdsCreatedInSession() throws Exception {
        return schRecurringReferIdsCreatedInSession.get();
    }

    /**
     * Get List<Map> of Payment Response created in the Session
     *
     * @return list of Payment Response created in the session
     * @throws Exception
     */
    public static List<Map> getPaymentResponseListCreatedInSession() {
        return paymentResponseListCreatedInSession.get();
    }

    /**
     * Set List<Map> of Payment Response created in the Session
     *
     * @param paymentResponseMap - List of Payment Map from Pay Bill API
     *                           Called in bosOneTimePayBill & bosScheduledRecurringBillPayment
     * @throws Exception
     */
    public static void setPaymentResponseListCreatedInSession(List<Map> paymentResponseMap) {
        paymentResponseListCreatedInSession.set(paymentResponseMap);
    }

    /**
     * Get List<Map> of Payment Account List created in the Session
     *
     * @return - List of Payment Account List from Pay Bill API
     * @throws Exception
     */
    public static List<Map> getBillPaymentAccountListCreatedInSession() {
        return billPaymentAccountListCreatedInSession.get();
    }

    /**
     * Set List<Map> of Payment Account List created in the Session
     *
     * @param - List of Payment Account List from Pay Bill API
     *          Called in bosOneTimePayBill & bosScheduledRecurringBillPayment
     * @throws Exception
     */
    public static void setBillPaymentAccountListCreatedInSession(List<Map> billPaymentAccountLst) {
        billPaymentAccountListCreatedInSession.set(billPaymentAccountLst);
    }


}
