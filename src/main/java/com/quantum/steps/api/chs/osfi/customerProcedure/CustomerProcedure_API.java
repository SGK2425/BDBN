/**
 * Handles Channel Service API's for Customer Procedure API
 * Created by Param Pandi on 2018-05-25
 */
package com.quantum.steps.api.chs.osfi.customerProcedure;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.ChannelServices_Base;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Param Pandi on 2018-05-25
 */

public class CustomerProcedure_API extends ChannelServices_Base {

    public static Map<String, String> cardsPromptStatus = new HashMap<>();
    private static ThreadLocal<String> promptOutcome = ThreadLocal.withInitial(() -> "");
    private static ThreadLocal<Response> customerProcedureResponse = new ThreadLocal<>();

    /**
     * Setting promptOutcome value from CustomerProcedure API response
     *
     * @throws Exception
     */
    protected static void setPromptOutcome(String Value) throws Exception {
        Logger.logComment(String.format("promptOutcome set to: %s", Value));
        promptOutcome.set(Value);
    }

    /**
     * Getting promptOutcome value from CustomerProcedure API response
     *
     * @throws Exception
     */
    public static String getPromptOutcome() throws Exception {
        return promptOutcome.get();
    }

    /**
     * Re-setting promptOutcome to Empty String.
     *
     * @throws Exception
     */
    public static void resetPromptOutcome(String Value) throws Exception {
        Logger.logComment(String.format("Re-setting promptOutcome to empty string"));
        promptOutcome.set("");
    }

    /**
     * Setting CustomerProcedure response for further usage
     *
     * @throws Exception
     */
    protected static void setCustomerProcedureResponse(Response value) throws Exception {
        Logger.logComment(String.format("Setting response of CustomerProcedure"));
        customerProcedureResponse.set(value);
    }

    /**
     * Getting CustomerProcedure response at the time of execution
     *
     * @throws Exception
     */
    protected static Response getCustomerProcedureResponse() throws Exception {
        return customerProcedureResponse.get();
    }

    /**
     * Re-setting CustomerProcedure to null.
     *
     * @throws Exception
     */
    protected static void resetCustomerProcedureResponse() throws Exception {
        Logger.logComment(String.format("Re-setting CustomerProcedure"));
        customerProcedureResponse.set(null);
    }

    /**
     * CustomerProcedure_API
     *
     * @return response
     * @throws Exception
     */
    private static Response customerProcedureAPI() throws Exception {
        Logger.logAction("CustomerProcedure API POST call started....");
        Response response;
        //getRequestHeader takes boolean as parameter,If api call needs ecif and ocif, set boolean to true.
        RequestSpecification request = getRequestHeader(false);
        //additional headers for customer procedure api.
        request = additionalHeadersOSFI(request);
        // URL to add customerProcedureAPI
        String url = String.format("%s%s", URL_Base_Banking_Osft, CustomerProcedure.CustomerProcedureBase);
        Logger.logComment(url);

        // CustomerProcedure Default body
        request.body("{\"interactionPoint\": \"DEFAULT\"}");

        // CustomerProcedure API POST call Initiated.
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Customer Procedure API Success");
        } else {
            Logger.logWarning(String.format("Unable to execute Channels Customer Procedure API - %s", statusCode));
        }
        return response;
    }

    /**
     * Invoking customer procedure API
     *
     * @return returning Custom Procedure Response
     * @throws Exception
     */
    public static Response customerProcedureResponse() throws Exception {
        //Re-setting customerProcedureResponse to null.

        Logger.logAction("verifying CustomerProcedure Response About to Hit Customer procedure");
        Response response = customerProcedureAPI();
        Logger.logAction("***** Getting response from customer procedure...");
        //Setting response to local thread for later usage
        if (response.statusCode() == 200) {
            resetCustomerProcedureResponse();
            setCustomerProcedureResponse(response);
        }
        return response;
    }

    /**
     * Verify Prompt exist for given card. If prompt exist we return true and save the prompt name in "setPromptOutcome"
     * Can easily consumption prompt name in future if need.. by calling "getPromptOutcome"
     *
     * @throws Exception
     * @return  isPromptExist returns true if we find prompt, return false we there is not prompt
     */
    public static boolean isPromptExist() throws Exception {
        Logger.logAction("Verifying Prompt exist or not for given card.");
        //We need to find Procedure Index, where Procedure ID is "PROFILE_REFRESH"
        //Under "PROFILE_REFRESH" We have prompts details.
        List<Map> procedureCount = getCustomerProcedureResponse().jsonPath().getList("procedures");
        for (int i = 0; i < procedureCount.size(); i++) {
            if (getCustomerProcedureResponse().jsonPath().getString(String.format("procedures[%d].procedureId", i)).equalsIgnoreCase("PROFILE_REFRESH") &&
                    getCustomerProcedureResponse().jsonPath().getString(String.format("procedures[%d].outcomes", i)) != null) {
                //By now we should have prompt available to consume
                resetPromptOutcome("");
                String promptOutcome = getCustomerProcedureResponse().jsonPath().getString("procedures[" + i + "].outcomes[0].outcome");
                Logger.logAction("Prompt Found......" + promptOutcome);
                setPromptOutcome(promptOutcome);
                return true;
            }
        }
        return false;
    }

    /**
     * Verify Customer Procedure 200 response
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - Customer Procedure")
    public static void verifyCustomerProcedureResponse() throws Exception {
        Logger.logAction("verifying CustomerProcedure Response About to Hit Customer procedure");
        Response response = customerProcedureAPI();
        String ResponseStatus = response.jsonPath().getString("result.code");
        String message = response.jsonPath().getString("result.messages[0]");
        String Success = response.jsonPath().getString("result.status");
        Assert.assertEquals("200", response.jsonPath().getString("result.code"), String.format("Customer Procedure API status is not 200, Returned status is  '%s'", ResponseStatus));
        Assert.assertEquals("Request Successfully Processed", response.jsonPath().getString("result.messages[0]"), String.format("Expected Status Message: Request Successfully Processed, but Status message is   '%s'", message));
        Assert.assertEquals("Success", response.jsonPath().getString("result.status"), String.format("Expected Status Message: Success, but Status message is   '%s'", Success));
    }
}
