package com.quantum.steps.api.bos.accountTransfers;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class BOS_CancelScheduledTransfer extends BOS_Base {

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Cancel Scheduled Transfer
     *
     * @return response
     * @throws Exception
     */
    private static Response cancelScheduledTransfer(JSONObject body) throws Exception {
        Logger.logAction("BOS - Cancel Scheduled Transfer");

        // URL to Cancel Scheduled Transfer
        String url = String.format("%s%s", URL_Base, API.cancelScheduledTransfer);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = body;

        RequestSpecification request = requestBuilder(Node.cancelScheduledTransfer, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                // Get the instructionId of 1st scheduled transfer in history list
                List<Map> listOfScheduledTransfers = BOS_GetScheduledTransferList.getListOfScheduledTransfers();
                Assert.assertTrue(listOfScheduledTransfers.size() > 0, "No Scheduled transactions available, hence cannot cancel anything");
                BodyRq.put(Key.instructionId, listOfScheduledTransfers.get(0).get(Key.instructionId));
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
     * Step: Account Transfers : Cancel Scheduled Transfer - Success
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Cancel Scheduled Transfer")
    public static Response bosCancelScheduledTransfer() throws Exception {
        Logger.logStep("BOS - Account Transfers : Cancel Scheduled Transfer");
        // Initiate Cancel Scheduled Transfer Request
        Response response = cancelScheduledTransfer(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.cancelScheduledTransfer), response);
        return response;
    }

    /**
     * Step: Account Transfers : Cancel All Scheduled Transfers Created in Session
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Cancel All Scheduled Transfers Created in Session")
    public static void bosCancelAllScheduledTransfersCreatedInSession() throws Exception {
        Logger.logStep("BOS - Account Transfers : Cancel All Scheduled Transfers Created in Session");
        // Initiate Cancel Scheduled Transfer Request
        List<String> listOfScheduledTransfers = BOS_TransferV02.getRecurringInstructionIdsCreatedInSession();
        Logger.logComment(String.format("Cancelling these Scheduled Transfers with Instruction Id: %s", listOfScheduledTransfers));
        for (String instructionId : listOfScheduledTransfers) {
            JSONObject body = new JSONObject();
            body.put(Key.instructionId, instructionId);
            Response response = cancelScheduledTransfer(body);
            assertBOSCallSuccess(getResponseNode(Node.cancelScheduledTransfer), response);
        }
    }



    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Account Transfers : Cancel Scheduled Transfers - Cleanup For UI Automation
     *
     * @throws Exception
     */
    public static void cancelAllDefaultScheduledTransfers() throws Exception {
        Logger.logStep("BOS - Account Transfers : Cancel All Default Scheduled Transfers - Cleanup For UI Automation");
        // Initiate Cancel Scheduled Transfer Request
        List<Map> listOfScheduledTransfers = BOS_GetScheduledTransferList.getListOfScheduledTransfers();
        for (Map scheduledTransfer : listOfScheduledTransfers) {
            Map recurringInstruction = (Map) scheduledTransfer.get(Key.recurringInstruction);
            if ((scheduledTransfer.get(Key.transferAmount).equals(AutomationData.defaultUpcomingTransferDetails.get(Key.amount))) &&
                    (recurringInstruction.get(Key.frequency).equals(AutomationData.defaultUpcomingTransferDetails.get(Key.frequency))) &&
                    (recurringInstruction.get(Key.numberOfOccurances).equals(AutomationData.defaultUpcomingTransferDetails.get(Key.numberOfOccurances))) &&
                    (recurringInstruction.get(Key.endingType).equals(AutomationData.defaultUpcomingTransferDetails.get(Key.endingType)))) {
                Logger.logComment(String.format("Found matching transaction instructionId '%s' with default details '%s'", scheduledTransfer.get(Key.instructionId), AutomationData.defaultUpcomingTransferDetails));
                JSONObject body = new JSONObject();
                body.put(Key.instructionId, scheduledTransfer.get(Key.instructionId));
                Response response = cancelScheduledTransfer(body);
                assertBOSCallSuccess(getResponseNode(Node.cancelScheduledTransfer), response);
            }
        }
    }

    /**
     * Step: Account Transfers : Cancel A Specific Instruction ID passed to it
     *
     * @throws Exception
     */
    public static void bosCancelAScheduledTransfers(String instructionID) throws Exception {
        Logger.logStep("BOS - Account Transfers : Cancel All Scheduled Transfers Created in Session");
        // Initiate Cancel Scheduled Transfer Request
        Logger.logComment(String.format("Cancelling this Scheduled Transfer with Instruction Id: %s", instructionID));
        JSONObject body = new JSONObject();
        body.put(Key.instructionId, instructionID);
        Response response = cancelScheduledTransfer(body);
        assertBOSCallSuccess(getResponseNode(Node.cancelScheduledTransfer), response);
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Account Transfers : Cancel Scheduled Transfers - Cleanup For UI Automation
     *
     * @param frequency - Frequency for which cancel needs to run in combination with Amount
     * Frequency Value to be used from the LocaleWeb.Frequency (Applicable from the UI) - Like Once
     * @throws Exception
     */
    public static void cancelAllDefaultScheduledTransfers(String frequency) throws Exception {
        Logger.logStep("BOS - Account Transfers : Cancel Scheduled Transfers with Frequency - Cleanup For UI Automation");
        // Initiate Cancel Scheduled Transfer Request
        List<Map> listOfScheduledTransfers = BOS_GetScheduledTransferList.getListOfScheduledTransfers();
        String apiFreq = "";
        //Get API corresponding value from UI to be used in the BOS Response
        //"SemiYearly" --> LocaleWeb.Frequency.freqEvery6Months
        //Language independent API response
        for (Map.Entry<String, String> entry : AutomationData.mapOfApiValueAndTableFrequencies.entrySet()) {
            if (frequency.equals(entry.getValue())) {
                apiFreq = entry.getKey();
            }
        }
        for (Map scheduledTransfer : listOfScheduledTransfers) {
            Map recurringInstruction = (Map) scheduledTransfer.get(Key.recurringInstruction);
            String bosFreq="";
            //If not recurring then type is set to Once
            //This block is need if we need to cancel scheduled one time transfer
            if (frequency.equals(LocaleWeb.Frequency.freqOnce)) {
                bosFreq = (String)scheduledTransfer.get(Key.type);
            } else {
                bosFreq = (String)recurringInstruction.get(Key.frequency);
            }
            if (bosFreq.equals(apiFreq)) {
                Logger.logComment(String.format("Found matching transaction instructionId '%s' with frequency '%s'", scheduledTransfer.get(Key.instructionId),frequency));
                JSONObject body = new JSONObject();
                body.put(Key.instructionId, scheduledTransfer.get(Key.instructionId));
                Response response = cancelScheduledTransfer(body);
                assertBOSCallSuccess(getResponseNode(Node.cancelScheduledTransfer), response);
            }
        }
    }


}
