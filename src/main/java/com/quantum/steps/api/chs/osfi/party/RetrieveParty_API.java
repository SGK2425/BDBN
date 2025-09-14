/**
 * Handles Channel Service API's for Retrieve Party API
 */
package com.quantum.steps.api.chs.osfi.party;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.ChannelServices_Base;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

/**
 * Created by Param Pandi on 2021-06-17
 */

public class RetrieveParty_API extends ChannelServices_Base {
    /**
     * Retrieve Party API
     * @return response
     * @throws Exception
     */
    private static Response retrievePartyAPI() throws Exception {
        Logger.logAction("Retrieve Party API GET call started....");
        Response response;
        //getRequestHeader takes boolean as parameter,If api call needs ecif and ocif, set boolean to true.
        RequestSpecification request = getRequestHeader(false);
        //additional headers for Party API.
        request = additionalHeadersOSFI(request);
        // URL to add Retrieve Party API
        String url = String.format("%s%s", URL_Base_OSFI, Party.retrieveBase);
        Logger.logComment(url);

        // Retrieve Party API GET call Initiated.
        response = sendRequest(request, Method.GET, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Retrieve Party API Success");
        } else {
            Logger.logWarning(String.format("Unable to execute Channels Retrieve Party API - %s", statusCode));
        }
        return response;
    }


    /**
     * Verify Retrieve Party API 200 response
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - Retreive Party API")
    public static void verifyPartyResponse() throws Exception {
        Logger.logAction("CHS - Retreive Party API Response");
        Response response = retrievePartyAPI();
        Assert.assertNotNull(response.jsonPath().getString("retrievePartyResponseOLB.ecifId"), "ECIFID is Null");
    }
}
