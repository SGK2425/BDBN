package com.quantum.steps.api.bos.rgmt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.simple.JSONObject;
import org.testng.Assert;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
public class BOS_getRecipient extends BOS_Base {

    static ThreadLocal<Response> rgmtRecipientResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get getRecipient
     *
     * @param body - getRecipient request body
     * @return response
     * @throws Exception
     */
    private static Response getRecipient(JSONObject body) throws Exception {
        Logger.logAction("BOS - RMGT : Get RGMT Recipient List");
        // URL getRGMTRecipient
        String url = String.format("%s%s", URL_Base, API.getRecipient);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getRGMTRecipient, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getRecipient
     *
     * @param whatBodyType - Response Type
     * @param whatBodyType ResponseType
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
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
     * Step: Get RGMT Recipient
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - RMGT : Get RGMT Recipient List")
    public static Response bosGetRGMTRecipientList() throws Exception {
        Logger.logStep("BOS - RMGT : Get RGMT Recipient List");
        Response response = getRecipient(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getRGMTRecipient), response);
        setRecipientResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Get RGMT Recipient Response globally so it can be used later
     *
     * @param response original getRecipient response
     * @throws Exception
     */
    public static void setRecipientResponse(Response response) {
        rgmtRecipientResponse.set(response);
    }

    /**
     * Get RGMT Recipient  Response globally so it can be used later
     *
     * @return original getRecipient response
     * @throws Exception
     */
    public static Response getRecipientResponse() {
        return rgmtRecipientResponse.get();
    }

    /**
     * Get Recipient 
     *
     * @return List<Map> of Recipient Info
     * @throws Exception
     */
    public static List<Map> getRGMTRecipient() throws Exception {
        Assert.assertNotNull(getRecipientResponse(), String.format("Get RGMT Recipient Response is null"));
        List<Map> recipientList = getRecipientResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getRGMTRecipient), BodyRs, Key.rgmtRecipients));
        Logger.logComment("recipientList: " + recipientList);
        return recipientList;
    }

    /**
     * Get Recipient 
     *
     * @return List<Map> of Recipient Detail
     * @throws Exception
     */
    public static List<Map> getRGMTRecipientDetail() throws Exception {
        Assert.assertNotNull(getRecipientResponse(), String.format("Get RGMT Recipient Response is null"));
        List<Map> requiredRecepientDetail = new ArrayList<>();
        Map<String,String> txData = new HashMap<>();
        List<Map> recipientDetail = getRecipientResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getRGMTRecipient), BodyRs, Key.rgmtRecipients));
        for (Map map : recipientDetail) {
            Map recipient = (Map) map.get(Key.rgmtRecipient);
            String firstName = (String) recipient.get(Key.rgmtHistoryFirstName);
            String lastName = (String) recipient.get(Key.rgmtHistoryLastName);
            String middleName = null;
            if(recipient.get(Key.rgmtMiddleName) != null) {
                middleName = (String) recipient.get(Key.rgmtMiddleName);
            }
            Map recipientAddressInfo = (Map) recipient.get(Key.rgmtRecipientAddressInfo);
            String countryCode = (String) recipientAddressInfo.get(Key.rgmtCountryCode);
            Map recipientBankInfo = (Map) recipient.get(Key.rgmtRecipientBankInfo);
            String bankName = (String) recipientBankInfo.get(Key.rgmtBankName);
            txData = new HashMap<>();
            txData.put("firstName", firstName);
            txData.put("lastName", lastName);
            if(middleName != null && !middleName.isEmpty())
                txData.put("middleName", middleName);
            txData.put("countryCode", countryCode);
            txData.put("bankName", bankName);
            requiredRecepientDetail.add(txData);
        }
        Logger.logComment("requiredRecepientDetail: " + requiredRecepientDetail);
        return requiredRecepientDetail;
    }
}