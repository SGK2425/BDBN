package com.quantum.steps.api.bos.accountTransfers;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static com.quantum.steps.AutomationData.RE_TRY_3;

public class BOS_GetTransferHistory extends BOS_Base {

    static ThreadLocal<Response> transferHistoryResponse = new ThreadLocal<>();
    static ThreadLocal<Integer> randomTxnIndex = ThreadLocal.withInitial(() -> 0);

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get transfer history
     *
     * @return response
     * @throws Exception
     */
    private static Response getTransferHistory(JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - Get Transfer History");
        // URL to get transfer history
        String url = String.format("%s%s", URL_Base, API.getTransferHistory);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        // Request Body
        RequestSpecification request = requestBuilder(Node.getTransferHistory, HdrRq, BodyRq);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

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
     * Step: Account Transfers : Get Transfer History
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Get Transfer History")
    public static Response bosGetTransferHistory() throws Exception {
        Logger.logStep("BOS - Account Transfers : Get Transfer History");
        Response response = null;
        //Retry till success - Max retryCount
        for (int i = 0; i < RE_TRY_3; i++) {
            response = getTransferHistory(getBody(ResponseType.SUCCESS));
            String callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", getResponseNode(Node.getTransferHistory), HdrRs));
            if (callStatus.trim().equalsIgnoreCase(Success)) {
                break;
            }
            Logger.logWarning(String.format("BOS - Account Transfers : Get Transfer History Retrying '%s' time", i));
        }
        assertBOSCallSuccess(getResponseNode(Node.getTransferHistory), response);
        setTransferHistoryResponse(response);
        return response;
    }


    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * To Check if Account Transfer History is empty
     *
     * @return true if empty, else false
     * @throws Exception
     */
    public static boolean isTransferHistoryEmpty() throws Exception {
        Response transferHistory = getTransferHistoryResponse();
        List<Map> transferHistoryList = transferHistory.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getTransferHistory), BodyRs, Key.transferHistoryList));
        Logger.logComment(String.format("Account Transfer History has '%d' number of transactions", transferHistoryList.size()));
        return (transferHistoryList.size() == 0);
    }

    /**
     * Get Transfer History Response globally
     *
     * @throws Exception
     */
    public static Response getTransferHistoryResponse() {
        return transferHistoryResponse.get();
    }

    /**
     * Set Transfer History Response globally, so it can be used later
     *
     * @param value original Transfer History response whenever the exchange rate API call is being made
     * @throws Exception
     */
    public static void setTransferHistoryResponse(Response value) {
        transferHistoryResponse.set(value);
    }

    /**
     * To get random transaction of Transfer History Transactions
     *
     * @return true if empty, else false
     * @throws Exception
     */
    public static Map<Object, Object> getARandomTransferHistoryTransaction() throws Exception {
        Response transferHistory = getTransferHistoryResponse();
        Random random = new Random();
        List<Map<Object, Object>> transferHistoryList = transferHistory.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getTransferHistory), BodyRs, Key.transferHistoryList));
        transferHistoryList = filteredTransaction(transferHistoryList);
        Logger.logComment(String.format("Account Transfer History has '%d' number of transactions", transferHistoryList.size()));
        int randomIndex, max = 100;
        if (transferHistoryList.size() < 100) max = transferHistoryList.size();
        randomIndex = random.nextInt(max);
        while (randomTxnIndex.get() == randomIndex && transferHistoryList.get(randomIndex).get(Key.referenceNumber).equals("SYS")) {
            randomIndex = random.nextInt(max);
        }
        randomTxnIndex.set(randomIndex);
        Logger.logComment(String.format("Random Account Transfer Transaction has '%d' been selected with details '%s'", randomIndex, transferHistoryList.get(randomIndex)));
        return transferHistoryList.get(randomIndex);
    }

    /**
     * To get random transaction of Transfer History Transactions
     *
     * @return transaction  Map
     * @throws Exception
     */
    public static Map<Object, Object> getSysTransferHistoryTransaction() throws Exception {
        Response transferHistory = getTransferHistoryResponse();
        List<Map<Object, Object>> transferHistoryList = transferHistory.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getTransferHistory), BodyRs, Key.transferHistoryList));
        transferHistoryList = filteredTransaction(transferHistoryList);
        Logger.logComment(String.format("Account Transfer History has '%d' number of transactions", transferHistoryList.size()));
        boolean sysTransFound = false;
        int max = 100;
        if (transferHistoryList.size() < 100) max = transferHistoryList.size();
        for (int i = 0; i < max; i++) {
            String referenceNumber = (String) transferHistoryList.get(i).get(Key.referenceNumber);
            if (referenceNumber.equalsIgnoreCase("SYS")) {
                Logger.logComment(String.format("Sys Account Transfer Transaction has '%d' been selected with details '%s'", i, transferHistoryList.get(i)));
                return transferHistoryList.get(i);
            }
        }
        /* The below transaction will schedule an invalid amount future dated transaction for the card
        So the next day data is available for the SYS error condition.
        If transaction already exists then it will skip this schedule */
        if (!sysTransFound) {
            Logger.logComment(String.format("Sys Account Transfer Transaction has not been found will schedule one for next day"));
            BOS_TransferV02.bosTransferV02InvalidTransferForNextDay();
        }
        return null;
    }


    /**
     * Filter Transaction History Response to just add 6 months older transactions
     *
     * @return List of Filtered transactions
     */
    private static List<Map<Object, Object>> filteredTransaction(List<Map<Object, Object>> transferHistoryList) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        Calendar filterDate = Calendar.getInstance();
        filterDate.add(Calendar.MONTH, -6);
        Date expectedFilterDate = filterDate.getTime();
        List<Map<Object, Object>> filteredResponse = new ArrayList<>();
        transferHistoryList.forEach(x -> {
            LocalDate transferDateToDate = LocalDate.parse((String) x.get(Key.transferDate), dtf);
            Date actualTransferDate = Date.from(transferDateToDate
                    .atStartOfDay(AutomationData.DefaultTimeZoneId)
                    .toInstant());
            if (actualTransferDate.after(expectedFilterDate)) {
                filteredResponse.add(x);
            }
        });
        return filteredResponse;
    }
}
