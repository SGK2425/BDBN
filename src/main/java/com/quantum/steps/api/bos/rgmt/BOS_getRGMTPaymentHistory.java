package com.quantum.steps.api.bos.rgmt;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class BOS_getRGMTPaymentHistory extends BOS_Base {
	
	static ThreadLocal<Response> getRGMTPaymentHistoryResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get getRGMTPaymentHistory
     *
     * @param body - getRGMTPaymentHistory request body
     * @return response
     * @throws Exception
     */
    private static Response rgmtPaymentHistory(JSONObject body) throws Exception {
        Logger.logAction("BOS - RGMT : Get RGMT Payment History");
        // URL getRGMTPaymentHistory
        String url = String.format("%s%s", URL_Base, API.getRGMTPaymentHistory);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getRGMTPaymentHistory, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getRGMTPaymentHistory
     *
     * @param whatBodyType ResponseType
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) {
        JSONObject BodyRq = new JSONObject();
        String todayDate = BaseTest.getCurrentDate();
        String startDate = BaseTest.getDateMinusByYears(2);
        switch (whatBodyType) {
            case SUCCESS:
            	BodyRq.put(Key.rgmtEndDate, todayDate);
                BodyRq.put(Key.rgmtOrderBy, "DESC");
                BodyRq.put(Key.rgmtRecipientId, "");
                BodyRq.put(Key.rgmtResultCount, "5000");
                BodyRq.put(Key.rgmtStartDate, startDate);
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
     * Step: EMT : Get RGMT Payment History
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - RGMT : Get RGMT Payment History$")
    public static Response bosGetRGMTPaymentHistory() throws Exception {
        Logger.logStep("BOS - RGMT : Get RGMT Payment History");
        Response response = rgmtPaymentHistory(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getRGMTPaymentHistory), response);
        setGetRGMTPaymentHistoryResponse(response);
        getRGMTPaymentHistoryList();
        return response;       
    }

    /**
     * Set RGMT Payment History Response globally so it can be used later
     *
     * @param response original response whenever the getRGMTPaymentHistory API call is being made
     * @throws Exception
     */
    public static void setGetRGMTPaymentHistoryResponse(Response response) {
    	getRGMTPaymentHistoryResponse.set(response);
    }

    /**
     * Get RGMT Payment History Response globally so it can be used later
     *
     * @return original response whenever the getRGMTPaymentHistory API call is being made
     * @throws Exception
     */
    public static Response getRGMTPaymentHistoryResponse() {
        return getRGMTPaymentHistoryResponse.get();
    }

    /**
     * Get RGMT Payment History 
     *
     * @return List<Map> of Recipient Info
     * @throws Exception
     */
    public static List<Map> getRGMTPaymentHistoryList() throws Exception {
        Assert.assertNotNull(getRGMTPaymentHistoryResponse(), String.format("Get RGMT Payment History Response is null"));
        List<Map> requiredHistoryList = new ArrayList<>();
        Map<String,String> txData = new HashMap<>();
        List<Map> historyList = getRGMTPaymentHistoryResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getRGMTPaymentHistory), BodyRs, Key.rgmtTransactionDetails));
        for (int i = 0; i <  historyList.size(); i++) {
            Map recipientInformation = (Map) historyList.get(i).get(BOS_Base.Key.rgmtRecipientInformation);
            String firstName = (String) recipientInformation.get(BOS_Base.Key.rgmtHistoryFirstName);
            String lastName = (String) recipientInformation.get(BOS_Base.Key.rgmtHistoryLastName);
            String status = historyList.get(i).get(BOS_Base.Key.rgmtStatus).toString();
            String transactionDate = historyList.get(i).get(BOS_Base.Key.rgmtTransactionDate).toString();
            Map wirePayment = (Map) historyList.get(i).get(BOS_Base.Key.rgmtWirePayment);
            Float remittanceAmountFloat = (Float) wirePayment.get(BOS_Base.Key.rgmtRemittanceAmount);
            String remittanceAmount = String.valueOf(remittanceAmountFloat);
            String remittanceAmountCurrencyCode = (String) wirePayment.get(BOS_Base.Key.rgmtRemittanceAmountCurrencyCode);
            Float transactionAmountFloat = (Float) wirePayment.get(BOS_Base.Key.rgmtTransactionAmount);
            String transactionAmount = String.valueOf(transactionAmountFloat);
            String transactionAmountCurrencyCode = (String) wirePayment.get(BOS_Base.Key.rgmtTansactionAmountCurrencyCode);
            txData = new HashMap<>();
            txData.put(BOS_Base.Key.rgmtFirstName, firstName);
            txData.put(BOS_Base.Key.rgmtLastName, lastName);
            txData.put(BOS_Base.Key.rgmtStatus, status);
            txData.put(BOS_Base.Key.rgmtTransactionDate, transactionDate);
            txData.put(BOS_Base.Key.rgmtRemittanceAmount, remittanceAmount);
            txData.put(BOS_Base.Key.rgmtRemittanceAmountCurrencyCode, remittanceAmountCurrencyCode);
            txData.put(BOS_Base.Key.rgmtTransactionAmount, transactionAmount);
            txData.put(BOS_Base.Key.rgmtTansactionAmountCurrencyCode, transactionAmountCurrencyCode);
            requiredHistoryList.add(txData);
            Logger.logComment("firstName: " + firstName);
            Logger.logComment("lastName: " + lastName);
            Logger.logComment("status: " + status);
            Logger.logComment("transactionDate: " + transactionDate);
            Logger.logComment("remittanceAmount: " + remittanceAmount);
            Logger.logComment("remittanceAmountCurrencyCode: " + remittanceAmountCurrencyCode);
            Logger.logComment("transactionAmount: " + transactionAmount);
            Logger.logComment("transactionAmountCurrencyCode: " + transactionAmountCurrencyCode);
        }
        Logger.logComment("HistoryList: " + requiredHistoryList);
        return requiredHistoryList;
   }
}