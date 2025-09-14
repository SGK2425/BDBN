package com.quantum.steps.api.bos.accountTransfers;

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

import java.text.SimpleDateFormat;
import java.util.*;

public class BOS_TransferV02 extends BOS_Base {

    static ThreadLocal<List<String>> transferRefNumbersCreatedInSession = ThreadLocal.withInitial(ArrayList::new);
    static ThreadLocal<List<String>> recurringInstructionIdsCreatedInSession = ThreadLocal.withInitial(ArrayList::new);

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */
    /**
     * BOS API transfer V02
     *
     * @return response
     * @throws Exception
     */
    private static Response transferV02(JSONObject body) throws Exception {
        Logger.logAction("BOS - TransferV02");

        // URL to transferV02
        String url = String.format("%s%s", URL_Base, API.transferV02);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = body;

        RequestSpecification request = requestBuilder(Node.transferV02, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for One time Account Transfer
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
                accountsFrom = BOS_InitTransfer.getAccountsWithCondition(Key.fromList, CAD, "BANK_ACCOUNT");
                accountsTo = BOS_InitTransfer.getAccountsWithCondition(Key.toList, CAD, "BANK_ACCOUNT");

                // Assert that accounts are available
                Assert.assertTrue(accountsFrom.size() > 1, "Need at least 2 Accounts available to Transfer From: CAD BANK_ACCOUNT");
                Assert.assertTrue(accountsTo.size() > 1, "Need at least 2 Accounts available to Transfer To: CAD CREDIT_CARD");

                BodyRq.put(Key.accountFrom, accountsFrom.get(0).get(Key.index));
                BodyRq.put(Key.accountTo, accountsTo.get(1).get(Key.index));
                BodyRq.put(Key.amount, defaultAmount);
                BodyRq.put(Key.rscType, "Once");
                BodyRq.put(Key.transferDate, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));

                return BodyRq;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                break;
            default:
                break;
        }
        return null;
    }

    /**
     * Body for One time Future Dated Account Transfer with Invalid Amount to create a SYS Transfer.
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBodyOnceFutureDatedInvalidAmount() throws Exception {
        JSONObject BodyRq = new JSONObject();
        List<Map> accountsFrom;
        List<Map> accountsTo;
        // Get Accounts for Transfers
        accountsFrom = BOS_InitTransfer.getAccountsWithCondition(Key.fromList, CAD, "BANK_ACCOUNT");
        accountsTo = BOS_InitTransfer.getAccountsWithCondition(Key.toList, CAD, "BANK_ACCOUNT");
        // Assert that accounts are available
        Assert.assertTrue(accountsFrom.size() > 1, "Need at least 2 Accounts available to Transfer From: CAD BANK_ACCOUNT");
        Assert.assertTrue(accountsTo.size() > 1, "Need at least 2 Accounts available to Transfer To: CAD CREDIT_CARD");
        Double amount = Double.parseDouble((String) accountsFrom.get(0).get(Key.funds));
        amount = amount + 1000;
        BodyRq.put(Key.accountFrom, accountsFrom.get(0).get(Key.index));
        BodyRq.put(Key.accountTo, accountsTo.get(1).get(Key.index));
        BodyRq.put(Key.amount, amount);
        BodyRq.put(Key.rscType, "Once");
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DATE,1);
        BodyRq.put(Key.transferDate, new SimpleDateFormat("yyyy-MM-dd").format(c.getTime()));
        return BodyRq;
    }

    /**
     * Body for Recurring (Scheduled) Account Transfer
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
                accountsFrom = BOS_InitTransfer.getAccountsWithCondition(Key.fromList, CAD, "BANK_ACCOUNT");
                accountsTo = BOS_InitTransfer.getAccountsWithCondition(Key.toList, CAD, "BANK_ACCOUNT");

                // Assert that accounts are available
                Assert.assertTrue(accountsFrom.size() > 1, "Need at least 2 Accounts available to Transfer From: CAD BANK_ACCOUNT");
                Assert.assertTrue(accountsTo.size() > 1, "Need at least 2 Accounts available to Transfer To: CAD CREDIT_CARD");

                // Success body will be based of AutomationData.defaultUpcomingTransferDetails
                BodyRq.put(Key.accountFrom, accountsFrom.get(0).get(Key.index));
                BodyRq.put(Key.accountTo, accountsTo.get(1).get(Key.index));
                BodyRq.put(Key.amount, AutomationData.defaultUpcomingTransferDetails.get(Key.amount));
                BodyRq.put(Key.rscType, "Recurring");
                BodyRq.put(Key.transferDate, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));

                JSONObject recurringInstruction = new JSONObject();
                recurringInstruction.put(Key.frequency, AutomationData.defaultUpcomingTransferDetails.get(Key.frequency));
                recurringInstruction.put(Key.endingType, AutomationData.defaultUpcomingTransferDetails.get(Key.endingType));
                recurringInstruction.put(Key.numberOfOccurances, AutomationData.defaultUpcomingTransferDetails.get(Key.numberOfOccurances));

                Calendar cal = Calendar.getInstance();
                cal.add(Calendar.DATE, 10);
                recurringInstruction.put("startDate", new SimpleDateFormat("yyyy-MM-dd").format(cal.getTime()));

                BodyRq.put("recurringInstruction", recurringInstruction);

                return BodyRq;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                break;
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
     * Step: Account Transfers : Transfer V02 - Success
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Transfer V02")
    public static Response bosTransferV02() throws Exception {
        Logger.logStep("BOS - Account Transfers : Transfer V02");
        // Initiate transferV02 Request
        Response response = bosTransferV02(getBodyOnce(ResponseType.SUCCESS));
        return response;
    }

    /**
     * Step: Account Transfers : Transfer V02 - Default Recurring Transfer
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Transfer V02 - Default Recurring Transfer")
    public static Response bosTransferV02DefaultRecurring() throws Exception {
        Logger.logStep("BOS - Account Transfers : Transfer V02 - Default Recurring Transfer");
        // Initiate transferV02 Request
        Response response = bosTransferV02Recurring(getBodyRecurring(ResponseType.SUCCESS));
        return response;
    }

    /**
     * Step: Account Transfers : Transfer V02 - Schedule an Invalid Transfer for next day
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Transfer V02 - Schedule an Invalid Transfer for next day")
    public static Response bosTransferV02InvalidTransferForNextDay() throws Exception {
        Logger.logStep("BOS - Account Transfers : Transfer V02 - Schedule an Invalid Transfer for next day");
        // Initiate Future dated transferV02 Request
        Response response = transferV02(getBodyOnceFutureDatedInvalidAmount());
        assertBOSCallSuccess(getResponseNode(Node.transferV02), response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Core method to send Success BOS API one time transfer with body
     * @param body body for one time transfer
     * @return response
     * @throws Exception
     */
    public static Response bosTransferV02(JSONObject body) throws Exception {
        Response response = transferV02(body);
        assertBOSCallSuccess(getResponseNode(Node.transferV02), response);

        // Get the reference number of transfer and add to ThreadLocal list of reference numbers
        String referenceNumber = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.transferV02), BodyRs, Key.referenceNumber));
        addRefNumberCreatedInSession(referenceNumber);
        return response;
    }

    /**
     * Core method to send Success BOS API recurring transfer with body
     * @param body body with recurring instructions
     * @return response
     * @throws Exception
     */
    public static Response  bosTransferV02Recurring(JSONObject body) throws Exception {
        Response response = transferV02(body);
        assertBOSCallSuccess(getResponseNode(Node.transferV02), response);
        // Get the instruction id of recurring transfer and add to ThreadLocal list of instruction ids
        String instructionId = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(Node.transferV02), BodyRs, Key.recurringInstruction, Key.instructionId));
        addRecurringInstructionIdsCreatedInSession(instructionId);
        return response;
    }

    /**
     * Add a transfer reference number created in session
     *
     * @param referenceNumber transfer reference number
     * @throws Exception
     */
    public static void addRefNumberCreatedInSession(String referenceNumber) throws Exception {
        transferRefNumbersCreatedInSession.get().add(referenceNumber);
    }

    /**
     * Get list of transfer reference numbers created in session
     *
     * @return list of transfer reference numbers created in session
     * @throws Exception
     */
    public static List<String> getTransferRefNumbersCreatedInSession() throws Exception {
        return transferRefNumbersCreatedInSession.get();
    }

    /**
     * Add a recurring transfer instruction id created in session
     *
     * @param instructionId recurring transfer instruction id
     * @throws Exception
     */
    public static void addRecurringInstructionIdsCreatedInSession(String instructionId) throws Exception {
        recurringInstructionIdsCreatedInSession.get().add(instructionId);
        Logger.logComment(String.format("Instruction Id's added in session: %s", getRecurringInstructionIdsCreatedInSession()));
    }

    /**
     * Get list of recurring transfer instruction id created in session
     *
     * @return list of recurring transfer instruction id created in session
     * @throws Exception
     */
    public static List<String> getRecurringInstructionIdsCreatedInSession() throws Exception {
        return recurringInstructionIdsCreatedInSession.get();
    }
}