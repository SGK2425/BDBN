package com.quantum.steps.api.bos.profileReview;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class BOS_GetProfileInfo extends BOS_Base {

    private static String profileInfo = getSchemaPathWithFileName("getProfileInfo.json");
    private static ThreadLocal<Response> profileInfoResponse = new ThreadLocal<>();

    /**
     * Set ProfileInf Response globally so it can be used later
     *
     * @param response Verify getprofileInfo response
     * @throws Exception
     */
    public static void setProfileInfoResponse(Response response) {
        profileInfoResponse.set(response);
    }

    /**
     * Get ProfileInfo Response globally so it can be used later
     *
     * @return getprofileInfo response
     * @throws Exception
     */
    public static Response getProfileInfoResponse() {
        return profileInfoResponse.get();
    }

    /**
     * Get Customer profileInfo -> Primary Address
     *
     * @return MAP of custProfileInfo Information List
     * @throws Exception
     */
    public static Map getPrimaryAddress() throws Exception {
        Assert.assertNotNull(getProfileInfoResponse(), String.format("Get Customer Profile Response is null"));
        Map primaryAddress = getProfileInfoResponse().jsonPath().get(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.primaryAddress));
        return primaryAddress;
    }

    /**
     * Get Customer profileInfo -> physicalAddress
     *
     * @return MAP of custProfileInfo->physicalAddress Information List
     * @throws Exception
     */
    public static Map getPhysicalAddress() throws Exception {
        Assert.assertNotNull(getProfileInfoResponse(), String.format("Get Customer Profile Response is null"));
        Map physicalAddress = getProfileInfoResponse().jsonPath().get(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.physicalAddress));
        return physicalAddress;
    }

    /**
     * Get Customer profileInfo -> ServicePreferences
     *
     * @return List<Map < String, String>> of custProfileInfo
     * @throws Exception
     */
    public static List<Map<String, Object>> getServicePreferences() throws Exception {
        Assert.assertNotNull(getProfileInfoResponse(), String.format("Get Customer Profile Response is null"));
        List<Map<String, Object>> servicePreferences = getProfileInfoResponse().jsonPath().getList(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, BOS_Base.Key.servicePreferences));
        return servicePreferences;
    }

    /**
     * Get Customer profileInfo -> getNameInfo
     *
     * @return MAP of custProfileInfo
     * @throws Exception
     */
    public static Map getNameInfo() throws Exception {
        Assert.assertNotNull(getProfileInfoResponse(), String.format("Get Customer Profile Response is null"));
        Map nameInfo = (Map) getProfileInfoResponse().jsonPath().get(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.nameInfo));
        return nameInfo;
    }

    /**
     * Get Customer profileInfo -> getEmailInfo
     *
     * @return MAP of custProfileInfo
     * @throws Exception
     */
    public static Map getEmailInfo() throws Exception {
        Assert.assertNotNull(getProfileInfoResponse(), String.format("Get Customer Profile Response is null"));
        Map emailInfo = (Map) getProfileInfoResponse().jsonPath().get(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.emailInfo));
        return emailInfo;
    }

    /**
     * Get Customer profileInfo -> getOccupationInfo
     *
     * @return MAP of custProfileInfo
     * @throws Exception
     */
    public static Map getOccupationInfo() throws Exception {
        Assert.assertNotNull(getProfileInfoResponse(), String.format("Get Customer Profile Response is null"));
        Map emailInfo = (Map) getProfileInfoResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.occupationDetails));
        return emailInfo;
    }

    /**
     * Get Customer profileInfo -> getOccupationList
     *
     * @return List<Map < String, String>> of custProfileInfo
     * @throws Exception
     */
    public static List<Map<String, String>> getOccupationList() throws Exception {
        Assert.assertNotNull(getProfileInfoResponse(), String.format("Get Customer Profile Response is null"));
        List<Map<String, String>> occupationList = BOS_GetProfileInfo.getProfileInfoResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, BOS_Base.Key.occupations));
        return occupationList;
    }

    /**
     * Get Customer profileInfo -> getEmploymentList
     *
     * @return List<Map < String, String>> of custProfileInfo
     * @throws Exception
     */
    public static List<Map<String, String>> getEmploymentList() throws Exception {
        Assert.assertNotNull(getProfileInfoResponse(), String.format("Get Customer Profile Response is null"));
        List<Map<String, String>> employmentList = BOS_GetProfileInfo.getProfileInfoResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, BOS_Base.Key.employmentStatusList));
        return employmentList;
    }

    /**
     * Get Customer profileInfo -> updatableAccountList
     *
     * @return MAP of bodyRs -> updatableAccountList
     * @throws Exception
     */
    public static List<Map> getUpdatableAccountList() throws Exception {
        Assert.assertNotNull(getProfileInfoResponse(), String.format("Get Customer Profile Response is null"));
        List<Map> updatableAccountList = new ArrayList<>();
        List<Map> accountList = getProfileInfoResponse().jsonPath().get(String.format("%s.%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, "updatableAccountList.flatten()", "accountGroup.flatten()", "account.flatten()"));
        accountList.forEach(account -> {
            if (account.get(BOS_Base.Key.nonMatchingStatementAddress).equals(true)) {
                Logger.logComment("Matching records: " + account);
                updatableAccountList.add(account);
            }
        });
        return updatableAccountList;
    }

    /**
     * call to profile
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    public static Response getProfileInfo(JSONObject body) throws Exception {
        // URL to profile
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.getProfileInfo);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.getProfileInfo, reqHdr, body);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }


    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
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
     * API call to get address from profile Info. Used in UI to get address in different tests
     *
     * @return
     */
    public static HashMap getAddressFromProfileInfo(String whichAddress) throws Exception {
        HashMap address = new HashMap();
        JSONObject body = new JSONObject();
        try {
            switch (whichAddress) {
                case "primaryAddress": {
                    address = (HashMap) getProfileInfo(body).jsonPath()
                            .getMap(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.primaryAddress));
                    break;
                }

                case "physicalAddress": {
                    address = (HashMap) getProfileInfo(body).jsonPath()
                            .getMap(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.physicalAddress));
                    if (address == null)
                        address = (HashMap) getProfileInfo(body).jsonPath()
                                .getMap(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.primaryAddress));
                    break;
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return address;
    }

    /**
     * Extract Phone info from Profile in a hashmap to be used in execution data
     *
     * @return HashMap
     * @throws Exception
     */
    public static HashMap getPhonesFromProfileInfo() throws Exception {
        HashMap phones = new HashMap();
        JSONObject body = new JSONObject();
        try {
            phones.put(Key.cellPhone, (HashMap) getProfileInfo(body).jsonPath()
                    .getMap(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.cellPhone)));
            phones.put(Key.homePhone, (HashMap) getProfileInfo(body).jsonPath()
                    .getMap(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.homePhone)));
            phones.put(Key.businessPhone, (HashMap) getProfileInfo(body).jsonPath()
                    .getMap(String.format("%s.%s.%s.%s", getResponseNode(Node.getProfileInfo), BodyRs, Key.custProfileInfo, Key.businessPhone)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return phones;
    }

    /**
     * Step: Get Profile Info (both debit and credit card) Success message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Get Profile Info - Success message$")
    public void bosGetProfileInfo() throws Exception {
        Logger.logStep("BOS - Profile Info - Credit and debit");
        Response response = getProfileInfo(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.getProfileInfo), response);
        // validate schema
        File responseSchema = new File(profileInfo);
        assertStrictJSONSchema(response, responseSchema, API.getProfileInfo);
        //Setting response to setProfileInfoResponse
        setProfileInfoResponse(response);
    }


    /**
     * Step: Get Profile Info (both debit and credit card) Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Get Profile Info - Unknown message$")
    public void bosGetProfileInfoUnknownMessage() throws Exception {
        Logger.logStep("BOS - Profile Review - Bank Init Profile View Unknown message");
        Response response = getProfileInfo(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.getProfileInfo);
    }
}
