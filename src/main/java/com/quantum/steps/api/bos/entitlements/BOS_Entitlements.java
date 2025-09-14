package com.quantum.steps.api.bos.entitlements;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.io.File;
import java.util.List;
import java.util.Map;

public class BOS_Entitlements extends BOS_Base {
    private static final String entitlements = getSchemaPath("entitlements", "entitlements.json");
    private static final String error401entitlements = getSchemaPath("entitlements", "error401entitlements.json");
    private static final String error400entitlements = getSchemaPath("entitlements", "error400entitlements.json");
    private static final String errorUnknownEntitlements = getSchemaPath("entitlements", "errorUnknownEntitlements.json");
    static ThreadLocal<Response> entitlementResponse = new ThreadLocal<>();

    public enum AccountType {
        bankAccounts,
        loanAccounts,
        creditCardAccounts
    }

    /**
     * Call to Entitlements
     *
     * @param reqBody - request json body
     * @return
     * @throws Exception
     */


    private static Response entitlements(JSONObject reqBody) throws Exception {
        // URL to entitlements
        String url = String.format("%s%s", URL_Base, API.entitlements);
        Logger.logComment(url);
        Response response;
        RequestSpecification request = getRequestHeader();
        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.entitlements, reqHdr, reqBody);
        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                break;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                // force error
                BodyRq = null;
                break;
            default:
                break;

        }
        return BodyRq;
    }

    /**
     * Step: Entitlements
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Entitlements - Bank Entitlements Success message$")
    public static void bosEntitlementsSuccessMessage() throws Exception {
        Logger.logStep("Entitlements - Bank Entitlements Success message");
        Response response = entitlements(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.entitlements), response);
        setEntitlementResponse(response);
        //  validate schema
        //  File responseSchema = new File(entitlements);
        //  assertStrictJSONSchema(response, responseSchema, API.entitlements);
    }


    /**
     * Step: Entitlements Unknown Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Entitlements - Bank Entitlements Unknown message$")
    public void bosEntitlementsUnknownMessage() throws Exception {
        Logger.logStep("BOS - Entitlements - Bank Entitlements Unknown message");
        Response response = entitlements(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(errorUnknownEntitlements);
        assertStrictJSONSchema(response, errorUnknownSchema, API.entitlements);
    }

    /**
     * Set Entitlement Response globally so it can be used later
     *
     * @param response original Entitlement response
     * @throws Exception
     */
    public static void setEntitlementResponse(Response response) {
        entitlementResponse.set(response);
    }

    /**
     * Get Entitlement Response globally so it can be used later
     *
     * @return original Entitlement response
     * @throws Exception
     */
    public static Response getEntitlementResponse() {
        return entitlementResponse.get();
    }

    /**
     * Step: Check Entitlements for the getKeyValueForAcctTypeAndAcctNum for any account type
     *
     * @param accountType - For account Type it needs to check
     * @param accountNumber - Account Number for the type it needs to check
     * @throws Exception
     */
    public static boolean getKeyValueForAcctTypeAndAcctNum(AccountType accountType, String accountNumber, String bosKey) throws Exception {
        List<Map> accountMapList = getEntitlementResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, accountType));
        for (Map accountMap : accountMapList) {
            String actualAccountNumber = (String) accountMap.get(Key.accountNumber);
            actualAccountNumber = actualAccountNumber.replace("-","");
            if (actualAccountNumber.equals(accountNumber)) {
                Assert.assertTrue(accountMap.containsKey(bosKey),String.format("'%s' Key not seen for the '%s' account Type for object '%s', check the property",bosKey,accountType,accountMap));
                return (boolean) accountMap.get(bosKey);
            }
        }
        return false;
    }

    /**
     * Step: Get accountNumber with specific property set to True/False
     *
     * @param accountType - For account Type it needs to check
     * @param bosKey - Property bosKey in the API like (allowBillPaymentsMakePaymentAsFromAccount)
     * @param bosKeyValue - Boolean - true/false
     * @throws Exception
     */
    public static String getAcctNumberBasedOnAccountTypeAndKey(AccountType accountType, String bosKey, Boolean bosKeyValue) throws Exception {
        List<Map> accountMapList = getEntitlementResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, accountType));
        for (Map accountMap : accountMapList) {
            if (accountMap.containsKey(bosKey))
                Logger.logComment(String.format("'%s' bosKey not seen for the '%s' account Type for object '%s', check the property",bosKey,accountType,accountMap));
            String actualAccountNumber = (String) accountMap.get(BOS_Base.Key.accountNumber);
            actualAccountNumber = actualAccountNumber.replaceAll("[\\s-]+", "");
            if ((boolean) accountMap.get(bosKey) == bosKeyValue ) {
                return actualAccountNumber;
            }
        }
        return null;
    }

    /**
     * Step: Get accountNumber for specific account Type and index
     *
     * @param accountType - For account Type it needs to check
     * @param index
     * @throws Exception
     */
    public static String getAcctNumberBasedIndex(AccountType accountType , int index) throws Exception {
        List<Map> accountMapList = getEntitlementResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, accountType));
        return (String) accountMapList.get(index).get(Key.accountNumber);
    }

}
