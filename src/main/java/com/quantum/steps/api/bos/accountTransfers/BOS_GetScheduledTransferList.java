package com.quantum.steps.api.bos.accountTransfers;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.List;
import java.util.Map;

import static com.quantum.steps.AutomationData.RE_TRY_3;

public class BOS_GetScheduledTransferList extends BOS_Base {

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */
    /**
     * BOS API get scheduled transfer list
     *
     * @return response
     * @throws Exception
     */
    private static Response getScheduledTransferList(JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - Get Scheduled Transfer List");

        // URL to get scheduled transfer list
        String url = String.format("%s%s", URL_Base, API.getScheduledTransferList);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.getScheduledTransferList, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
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
     * Step: Account Transfers : Get Scheduled Transfer List
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Get Scheduled Transfer List")
    public static Response bosGetScheduledTransferList() throws Exception {
        Response response=null;
        Logger.logStep("BOS - Account Transfers : Get Scheduled Transfer List");
        //Retry till success - Max retryCount
        for (int i =0 ; i<RE_TRY_3;i++) {
            response = getScheduledTransferList(getBody(ResponseType.SUCCESS));
            String callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", getResponseNode(Node.getScheduledTransferList), HdrRs));
            if (callStatus.trim().equalsIgnoreCase(Success)) {
                break;
            }
            Logger.logWarning(String.format("BOS - Account Transfers : Get Scheduled Transfer List Retrying '%s' time",i));
        }
        assertBOSCallSuccess(getResponseNode(Node.getScheduledTransferList), response);
        return response;
    }

    /**
     * NOTE: Use this method with Caution, since it will add transactions to your test card
     * Pre-Condition: BOS - Make few scheduled accounts transfer if scheduled history is empty
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("BOS - Pre-Condition: Make few Scheduled Account Transfers if Upcoming Transfer History is Empty")
    public void bosMakeFewUpcomingTransfersIfUpcomingTransferHistoryEmpty() throws Exception {
        Logger.logAction("BOS - Make few scheduled accounts transfer if scheduled history is empty");
        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        if (isScheduledTransferHistoryEmpty()) {
            Logger.logComment(String.format("No scheduled transactions, so creating '%d' new scheduled transfers", add3Transactions));
            BOS_InitTransfer.bosInitTransfer();
            for (int i = 0; i < add3Transactions; i++) {
                BOS_TransferV02.bosTransferV02DefaultRecurring();
            }
        }
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Get Scheduled Transfer with requested Instruction Id
     * @param instructionId Instruction Id of transfer
     * @return Map of scheduled transfer matching instruction Id
     * @throws Exception
     */
    public static Map getScheduledTransferWithInstructionId(String instructionId) throws Exception {
        List<Map> listOfScheduledTransfers = getListOfScheduledTransfers();
        for (Map scheduledTransfer: listOfScheduledTransfers) {
            if (scheduledTransfer.get(Key.instructionId).equals(instructionId)) {
                return scheduledTransfer;
            }
        }
        throw new Exception(String.format("Scheduled Transfer with Instruction Id '%s' NOT found", instructionId));
    }

    /**
     * Get list of scheduled transfers (each transfer is a Map)
     * @return list of scheduled transfers (each transfer is a Map)
     * @throws Exception
     */
    public static List<Map> getListOfScheduledTransfers() throws Exception {
        Response response = bosGetScheduledTransferList();
        List<Map> listOfScheduledTransfers = response.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getScheduledTransferList), BodyRs, "scheduledTransferList"));
        return listOfScheduledTransfers;
    }

    /**
     * To Check if Scheduled Account Transfer History is empty
     * @return true if empty, else false
     * @throws Exception
     */
    public static boolean isScheduledTransferHistoryEmpty() throws Exception {
        List<Map> scheduledTransferHistoryList = getListOfScheduledTransfers();
        Logger.logComment(String.format("Scheduled Account Transfer History has '%d' number of transactions", scheduledTransferHistoryList.size()));
        return (scheduledTransferHistoryList.size() == 0);
    }

}
