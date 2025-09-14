/**
 * Holds Methods for BOS API's - EMT- addEMTRecipientNonOTP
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

public class BOS_addEMTRecipientNonOTP extends BOS_Base {

    static ThreadLocal<Response> addEMTRecipientNonOTPResponse = new ThreadLocal<>();
    private static final String addEMTRecipientNonOTP = getSchemaPathWithFileName("addEMTRecipientNonOTP.json");

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get addEMTRecipientNonOTP
     *
     * @return response
     * @throws Exception
     */
    private static Response addEMTRecipientNonOTP(JSONObject body) throws Exception {
        Logger.logAction("BOS - Add EMT Recipient Non OTP");
        // URL addEMTAutoDepositRegistration
        String url = String.format("%s%s", URL_Base, API.addEMTRecipientNonOTP);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.addEMTRecipient, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - addEMTRecipientNonOTP
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                Faker faker = AutomationData.getFakeData();
                BodyRq.put(Key.recipientName,faker.name().fullName());
                BodyRq.put(Key.recipientEmail,faker.internet().emailAddress());
                BodyRq.put(Key.recipientLang,"EN");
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
     * Add Recipient EMT Malicious Error Messages - English/French Locale
     *
     * @return JSONObject body
     * @throws Exception
     */
    private static String addRecipientMaliciousTextErrorMessage() {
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
     * Step: EMT : Add EMT Recipient Non OTP
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Add EMT Recipient Non OTP")
    public static Response bosAddEMTRecipientNonOTP() throws Exception {
        Logger.logStep("BOS - EMT : Add EMT Recipient Non OTP");
        Response response = addEMTRecipientNonOTP(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.addEMTRecipientNonOTP), response);
        setAddEMTRecipientNonOTPResponse(response);
        // validate schema
        File responseSchema = new File(addEMTRecipientNonOTP);
        assertStrictJSONSchema(response, responseSchema, addEMTRecipientNonOTP);
        return response;
    }

    /**
     * Step: BOS - EMT : Check Add EMT Recipient Error with Malicious Text
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Check Add EMT Recipient Error with Malicious Text")
    public static void bosCheckAddEMTRecipientWithMaliciousText() throws Exception {
        Logger.logStep("BOS - EMT : Check Add EMT Recipient Error with Malicious Text");
        List<String> maliciousFieldsNotWorking = new ArrayList<>();
        BOS_Base.maliciousMemoTextList.forEach(maliciousText -> {
            try {
                Logger.logComment(String.format("Validating Malicious Text '%s' on 'Recipient Email' field on send EMT",maliciousText));
                Response response = addEMTRecipientNonOTP(getBodyCustomBody(maliciousText));
                assertBOSCall(getResponseNode(Node.addEMTRecipientNonOTP), response, Error);
                assertErrorMsgInErrorList(getResponseNode(Node.addEMTRecipientNonOTP), response, "Recipient Email","EMT/AR/BOS/recipientEmail/invalid",
                        addRecipientMaliciousTextErrorMessage() );
            } catch (Throwable e) {
                Logger.logWarning(String.format("'%s' malicious text is not generating an exception in Add EMT recipient",maliciousText));
                maliciousFieldsNotWorking.add(maliciousText);
                e.printStackTrace();
            }
        });
        Assert.assertTrue(maliciousFieldsNotWorking.isEmpty(),String.format("%s texts did not generate an exception for field '%s' on Sent EMT Flow",maliciousFieldsNotWorking,"Recipient Email"));
    }


    /**
     * Step: EMT : Add EMT Recipient Non OTP - Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Add EMT Recipient Non OTP - Unknown Error")
    public static Response bosAddEMTRecipientNonOTPUnknownError() throws Exception {
        Logger.logStep("BOS - EMT : Add EMT Recipient Non OTP - Unknown Error");
        // Initiate addEMTRecipientNonOTP Request with No Body
        Response response = addEMTRecipientNonOTP(getBody(ResponseType.UNKNOWN));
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
     * Set Add EMT Recipient Non OTP Response globally so it can be used later
     *
     * @param response original response whenever the addEMTRecipientNonOTP API call is being made
     * @throws Exception
     */
    public static void setAddEMTRecipientNonOTPResponse(Response response) {
        addEMTRecipientNonOTPResponse.set(response);
    }

    /**
     * Get Add EMT Recipient Non OTP Response globally so it can be used later
     *
     * @return original response whenever the addEMTRecipientNonOTP API call is being made
     * @throws Exception
     */
    public static Response getAddEMTRecipientNonOTPResponse() {
        return addEMTRecipientNonOTPResponse.get();
    }

}
