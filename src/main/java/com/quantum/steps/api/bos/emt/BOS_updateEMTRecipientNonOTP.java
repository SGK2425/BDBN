/**
 * Holds Methods for BOS API's - EMT- updateEMTRecipientNonOTP
 * Created by Vivek Gupta on 2021-09-14
 */
package com.quantum.steps.api.bos.emt;

import com.github.javafaker.Faker;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class BOS_updateEMTRecipientNonOTP extends BOS_Base {

    static ThreadLocal<Response> updateEMTRecipientNonOTPResponse = new ThreadLocal<>();
    private static final String updateEMTRecipientNonOTP = getSchemaPathWithFileName("updateEMTRecipientNonOTP.json");

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get updateEMTRecipientNonOTP
     *
     * @return response
     * @throws Exception
     */
    private static Response updateEMTRecipientNonOTP(JSONObject body) throws Exception {
        Logger.logAction("BOS - Update EMT Recipient Non OTP");
        // URL updateEMTRecipientNonOTP
        String url = String.format("%s%s", URL_Base, API.updateEMTRecipientNonOTP);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.updateEMTRecipient, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - updateEMTRecipientNonOTP
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                Response addEMTNonOTPResponse = BOS_addEMTRecipientNonOTP.getAddEMTRecipientNonOTPResponse();
                Assert.assertNotNull(addEMTNonOTPResponse,String.format("'%s' Add EMT Recipient Non OTP Response",addEMTNonOTPResponse));
                //Get the recipient ID for the Add EMT Recipient
                String recipientID = addEMTNonOTPResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.addEMTRecipientNonOTP), BodyRs, Key.recipientId));
                Faker faker = AutomationData.getFakeData();
                BodyRq.put(Key.recipientName,faker.name().fullName());
                BodyRq.put(Key.recipientEmail,faker.internet().emailAddress());
                BodyRq.put(Key.recipientLang,"EN");
                BodyRq.put(Key.recipientId,recipientID);
                return BodyRq;
            case UNKNOWN:
                break;
            default:
                break;
        }
        return null;
    }

    /**
     * Get Custom Body with some recipient Email Text
     *
     * @param memoText -  Custom Memo Text
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBodyCustomBody(String memoText) throws Exception {
        JSONObject defaultBody = getBody(ResponseType.SUCCESS);
        defaultBody.put(Key.recipientEmail,memoText);
        return defaultBody;
    }

    /**
     * Update Recipient EMT Malicious Error Messages - English/French Locale
     *
     * @return JSONObject body
     * @throws Exception
     */
    private static String updateRecipientEMTMaliciousTextErrorMessage() {
        if (LocaleBase.isEnglish()) {
            return "Recipient Email is invalid. Please verify and re-enter.";
        } else {
            return "Recipient Email est erronï¿½. Veuillez le vï¿½rifier et recommencer.";
        }
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: EMT : Update EMT Recipient Non OTP
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Update EMT Recipient Non OTP")
    public static Response bosUpdateEMTRecipientNonOTP() throws Exception {
        Logger.logStep("BOS - EMT : Update EMT Recipient Non OTP");
        Response response = updateEMTRecipientNonOTP(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.updateEMTRecipientNonOTP), response);
        setUpdateEMTRecipientNonOTPResponse(response);
        // validate schema
        File responseSchema = new File(updateEMTRecipientNonOTP);
        assertStrictJSONSchema(response, responseSchema, updateEMTRecipientNonOTP);
        return response;
    }

    /**
     * Step: BOS - EMT : Check Update EMT Recipient Error with Malicious Text
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Check Update EMT Recipient Error with Malicious Text")
    public static void bosCheckUpdateEMTRecipientWithMaliciousText() throws Exception {
        Logger.logStep("BOS - EMT : Check Update EMT Recipient Error with Malicious Text");
        List<String> maliciousFieldsNotWorking = new ArrayList<>();
        BOS_Base.maliciousMemoTextList.forEach(maliciousText -> {
            try {
                Logger.logComment(String.format("Validating Malicious Text '%s' on 'Recipient Email' field on Update Recipient EMT",maliciousText));
                Response response = updateEMTRecipientNonOTP(getBodyCustomBody(maliciousText));
                assertBOSCall(getResponseNode(Node.updateEMTRecipientNonOTP), response, Error);
                assertErrorMsgInErrorList(getResponseNode(Node.updateEMTRecipientNonOTP), response, "Recipient Email","EMT/ER/BOS/recipientEmail/invalid",
                        updateRecipientEMTMaliciousTextErrorMessage());
            } catch (Throwable e) {
                Logger.logWarning(String.format("'%s' malicious text is not generating an exception in Update Recipient EMT",maliciousText));
                maliciousFieldsNotWorking.add(maliciousText);
                e.printStackTrace();
            }
        });
        Assert.assertTrue(maliciousFieldsNotWorking.isEmpty(),String.format("%s texts did not generate an exception for field '%s' on Sent EMT Flow",maliciousFieldsNotWorking,"Recipient Email"));
    }


    /**
     * Step: EMT : Update EMT Recipient Non OTP - Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Update EMT Recipient Non OTP - Unknown Error")
    public static Response bosUpdateEMTRecipientNonOTPUnknownError() throws Exception {
        Logger.logStep("BOS - EMT : Update EMT Recipient Non OTP - Unknown Error");
        // Initiate updateEMTRecipientNonOTP Request with No Body
        Response response = updateEMTRecipientNonOTP(getBody(ResponseType.UNKNOWN));
        assertBOSCall(getResponseNode(Node.unKnown), response, Error);
        // validate schema
        File responseSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, responseSchema, bosErrorUnknown);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Update EMT Recipient Non OTP Response globally so it can be used later
     *
     * @param response original response whenever the updateEMTRecipientNonOTP API call is being made
     * @throws Exception
     */
    public static void setUpdateEMTRecipientNonOTPResponse(Response response) {
        updateEMTRecipientNonOTPResponse.set(response);
    }

    /**
     * Get Update EMT Recipient Non OTP Response globally so it can be used later
     *
     * @return original response whenever the updateEMTRecipientNonOTP API call is being made
     * @throws Exception
     */
    public static Response getUpdateEMTRecipientNonOTPResponse() {
        return updateEMTRecipientNonOTPResponse.get();
    }

}
