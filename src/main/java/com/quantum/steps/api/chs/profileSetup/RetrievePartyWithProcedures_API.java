/**
 * Handles Channel Service API's for RetrieveParty API
 * Created by Param Pandi on 2021-07-03
 */
package com.quantum.steps.api.chs.profileSetup;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.api.chs.osfi.profileV1.BankingProfileV1;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.jodah.failsafe.Failsafe;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Michael Bujokas on Nov 4
 * Update by Ovi
 */

public class RetrievePartyWithProcedures_API extends ChannelServices_Base {

    private static final String ERROR_CODE = "status";

    /**
     * Class to hold standard request or response Key's
     */
    public static class Key {
        private static final String ID = "id";
        private static final String type = "type";
        private static final String needLegacyObjectKey = "needLegacyObjectKey";
        private static final String ECIFTYPE = "ECIF";
        private static final String OCIFTYPE = "OCIF";
    }


    /**
     * RetrievePartyRequest: this method only runs retrievePartyRequest node.
     * <p>
     * throws Exception
     */
    public static Response retrievePartyRequest() throws Exception {
        Logger.logAction("RetrieveParty API PUT call started....");
        Response response;

        RequestSpecification request = getCustomerConnectAPIRequestHeader();
        //additional headers for RetrieveParty.
        // URL to add RetrieveParty
        String url = String.format("%s%s", URL_Base_Channels, RetrieveParty.RetrievePartyBase);
        Logger.logComment(url);

        // RetrieveParty Default body
        Logger.logAction("Started getting JSON body");
        JSONObject body = new JSONObject();
        BankingProfileV1.setEcifOcifFromBankingProfileV1();

        body.put(Key.ID, getECIF());
        Logger.logComment("ECIFID is " + getECIF());
        body.put(Key.type, "ECIF");
        body.put(Key.needLegacyObjectKey, "OCIF");

        Logger.logAction(body.toString());
        Logger.logAction("Ended getting JSON body.. ");
        request.body(body.toString());
        // RetrieveParty API PUT call Initiated.
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200 || statusCode == 206) {
            Logger.logComment("RetrieveParty API Success");
        } else {
            Logger.logWarning(String.format("Unable to execute RetrieveParty API - %s", statusCode));
        }
        return response;
    }


    /**
     * RetrievePartyRequest: this method only runs retrievePartyRequest node - new logic using spreadsheet.
     * <p>
     * throws Exception
     */
    public static void retrieveParty(String user, String cardNumber) throws Exception {
        Logger.logAction("RetrieveParty API PUT call started....");
        ConcurrentHashMap<String, Response> ecifIds = getEcifIdsForCards();
        Response response = null;
        RequestSpecification request = getCustomerConnectAPIRequestHeader();
        //additional headers for RetrieveParty.
        // URL to add RetrieveParty
        String url = String.format("%s%s", URL_Base_Channels, RetrieveParty.RetrievePartyBase);
        Logger.logComment(url);

        JSONObject body = new JSONObject();
        BankingProfileV1.setEcifOcifFromBankingProfileV1(cardNumber);

        if (AutomationData.isCreditCard(cardNumber)) {
            body.put(Key.ID, getOCIF());
            Logger.logComment("OCIFID is " + getOCIF());
            body.put(Key.type, Key.OCIFTYPE);
        } else {
            body.put(Key.ID, getECIF());
            Logger.logComment("ECIFID is " + getECIF());
            body.put(Key.type, Key.ECIFTYPE);
        }

        body.put(Key.needLegacyObjectKey, Key.OCIFTYPE);

        Logger.logAction(body.toString());
        Logger.logAction("Ended getting JSON body.. ");
        request.body(body.toString());

        // RetrieveParty API PUT call Initiated.
        response = Failsafe.with(COMMON_RETRY_POLICY)
                .onSuccess(result -> Logger.logComment("retrieveParty Api Success call"))
                .onFailure(result -> Logger.logWarning("retrieveParty Api Error call"))
                .get(() -> sendRequest(request, Method.POST, url));

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("RetrieveParty API Success for user -> " + user + " - card number: " + cardNumber);
        } else {
            Logger.logWarning(String.format("Unable to execute RetrieveParty API - %s", statusCode));
        }
        ecifIds.put(user, response);
        // set upp all cards with api call responses to be used later on
        setEcifIdsForCards(ecifIds);
    }


    /**
     * Verify Customer Procedure 200 response
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - Retrieve Party")
    public static void verifyRetrievePartyResponse() throws Exception {
        Logger.logAction("verifying Retrieve Party Response");
        Response response = retrievePartyRequest();
        String ResponseStatus = response.jsonPath().getString("getInteractionRes.result.code");
        if (!response.jsonPath().getString("getInteractionRes.result.code").equals("200") &&
                !response.jsonPath().getString("getInteractionRes.result.code").equals("206")) {
            Assert.fail("Retrieve Party API code is not 200 or not 206, code is " + response.jsonPath().getString("getInteractionRes.result.code"));
        }
    }

}
