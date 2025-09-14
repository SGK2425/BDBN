/**
 * Handles Channel Service API's for Confirm Party API
 */
package com.quantum.steps.api.chs.osfi.party;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.api.chs.osfi.customerEvent.CustomerEvent_API;
import com.quantum.steps.api.chs.osfi.customerProcedure.CustomerProcedure_API;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

/**
 * Created by Param Pandi on 2021-06-17
 */

public class ConfirmParty_API extends ChannelServices_Base {

    private static ThreadLocal<String> onGoingPromptStatus = ThreadLocal.withInitial(() -> "");

    /**
     * Setting OnGoingPromptStatus value
     *
     * @throws Exception
     */
    protected static void setOnGoingPromptStatus(String value) throws Exception {
        Logger.logComment(String.format("setOnGoingPromptStatus to: %s", value));
        onGoingPromptStatus.set(value);
    }

    /**
     * Re-setting OnGoingPromptStatus to to Empty string.
     *
     * @throws Exception
     */
    protected static void resetOnGoingPromptStatus() throws Exception {
        Logger.logComment(String.format("Re-setting ECIF set empty string"));
        onGoingPromptStatus.set("");
    }

    /**
     * Getting OnGoingPromptStatus Value at the time of execution
     *
     * @throws Exception
     */
    protected static String getOnGoingPromptStatus() throws Exception {
        return onGoingPromptStatus.get();
    }

    /**
     * Confirm Party API
     *
     * @return response
     * throws Exception
     */
    private static Response confirmPartyAPI() throws Exception {
        Logger.logAction("Confirm party API POST call started....");
        Response response;
        //getRequestHeader takes boolean as parameter,If api call needs ecif and ocif, set boolean to true.
        RequestSpecification request = getRequestHeader(true);
        //additional headers for confirm party API.
        request = additionalHeadersOSFI(request);
        // URL to add confirm party API
        String url = String.format("%s%s", URL_Base_Banking_Osft, Party.confirmBase);
        Logger.logComment(url);

        // confirm party API POST call Initiated.
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Confirm Party API Success returned 200 Status");
        } else {
            Logger.logWarning(String.format("Unable to execute Channels Confirm Party API - %s", statusCode));
        }
        return response;
    }

    /**
     * Method to verify promptExistence and confirm prompt outcome.
     *
     * @param response Response from Customer Procedure API
     *                 throws Exception
     */
    public static void confirmProcess(String card, Response response) throws Exception {
        boolean promptExistence = CustomerProcedure_API.isPromptExist();
        //Setting OnGoingPromptStatus
        setOnGoingPromptStatus("No Prompt Found");
        int counter = 0;
        while (promptExistence) {
            Logger.logComment(String.format("******  counter value is '%s'  .******", counter));
            // If promptExistence is true. Trigger Confirm API.
            Response confirmResponse = confirmPartyAPI();
            Logger.logComment(String.format("******  Card '%s' confirmed completed .******", card));
            if (confirmResponse.statusCode() == 200) {
                Logger.logComment(String.format("******  Card '%s' re-calling customer procedure after confirm call.******", card));
                CustomerProcedure_API.customerProcedureResponse();
                // prompt check --> if exists break while, else proceed to contact point update
                if (!CustomerProcedure_API.isPromptExist()) {
                    Logger.logComment(String.format("******  Card '%s' Prompt cleared after confirm call.******", card));
                    setOnGoingPromptStatus("Confirm success,Prompt Cleared");
                    break;
                }
                //After calling confirm, if we still see prompt. To clear prompt we need to call customer event api.
                Logger.logComment(String.format("******  Card '%s' Prompt didn't cleared after confirm call.Proceeding with contact point update******", card));
                promptExistence = isPromptExistsAfterCustomerEventUpdateContactPoint();
            } else {
                Logger.logComment(String.format("******  Card '%s' confirmed call failed. Proceeding with update contact point.******", card));
                promptExistence = isPromptExistsAfterCustomerEventUpdateContactPoint();
            }
            counter++;
            if (counter > 2) {
                // retry and break. log output
                setOnGoingPromptStatus(CustomerProcedure_API.getPromptOutcome() + "  Unable to clear prompts,Tried for three times");
                Logger.logWarning(String.format("Unable to clear prompt, Tried for three times - %s", card));
                break;
            }
        }
        //logging each card status into cardsPromptStatus
        CustomerProcedure_API.cardsPromptStatus.put(card, getOnGoingPromptStatus());
    }

    /**
     * customerEventUpdateContactWithPromptExistence
     * Call CustomerEvent update and re-call customer procedure for prompt existence.
     * throws Exception
     */
    private static boolean isPromptExistsAfterCustomerEventUpdateContactPoint() throws Exception {
        Logger.logComment(String.format("customerEventUpdateContact started... "));
        CustomerEvent_API.customerEventUpdateContactPoint();
        Logger.logComment(String.format("Calling Customer procedure after customer event"));
        CustomerProcedure_API.customerProcedureResponse();
        if (!CustomerProcedure_API.isPromptExist()) {
            setOnGoingPromptStatus("customerEventUpdate success, Prompt Cleared");
            return false;
        }
        return true;
    }

    /**
     * Verify Confirm Party API 200 response
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Given("CHS - Confirm Party API")
    public static void confirmParty() throws Exception {
        Logger.logAction("CHS - Confirm Party API");
        Response response = confirmPartyAPI();
        String ResponseStatus = response.jsonPath().getString("success");
        Assert.assertEquals("true", response.jsonPath().getString("success"), String.format("Issue with confirmPartyAPI, Returned success has  '%s'", ResponseStatus));
    }
}
