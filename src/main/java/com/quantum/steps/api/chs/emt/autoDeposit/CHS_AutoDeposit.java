/**
 * Handles Channel Service API's for EMT - Auto Deposit - list / delete / add / update
 * Created By - Roland Castelino - 16 Feb 2020
 */
package com.quantum.steps.api.chs.emt.autoDeposit;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.api.chs.emt.profile.CHS_Profile;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.commons.lang.RandomStringUtils;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Created by roland.castelino on 2018-03-31
 */

public class CHS_AutoDeposit extends ChannelServices_Base {

    /**
     * API to add auto deposit registrations
     *
     * @param email email to use for auto deposit registration.
     * @return response
     * @throws Exception
     */
    private static Response addAutoDepositRegistration(String email) throws Exception {
        Logger.logAction("Add Auto Deposit Registration");
        Response response;
        RequestSpecification request = getRequestHeader();

        String profileID = CHS_Profile.getEMTProfileID();

        // URL to add auto deposit registrations
        String url = String.format("%s%s%s", URL_Base, AutoDeposit.addAutoDeposit, profileID);
        Logger.logComment(url);

        JSONObject parameters = new JSONObject();
        parameters.put("profileId", profileID);
        parameters.put("registeredLegalName", getFakeData().name().name());
        if (AutomationData.isDebitCardRetail()) {
            parameters.put("retailFirstName", getFakeData().name().firstName());
            parameters.put("retailMiddleName", "");
            parameters.put("retailLastName", getFakeData().name().lastName());
        } else {
            parameters.put("businessTradeName", getFakeData().company().name());
        }
        parameters.put("transitNumber", getFakeData().number().digits(4));
        parameters.put("accountNumber", getFakeData().number().digits(7));
        parameters.put("autoDepositType", "Email");
        parameters.put("autoDepositTypeValue", email);
        parameters.put("language", "en_ca");
        request.body(parameters);
        request.header("x-api-key", XAPIKEY);
        // Add Auto Deposit Registration
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 201) {
            Logger.logComment("Auto Deposit Registration Success");
        } else {
            Logger.logWarning(String.format("Unable to List Auto Deposit Registrations - %s", statusCode));
        }

        return response;
    }

    /**
     * API to list all auto deposit registrations
     *
     * @return response
     * @throws Exception
     */
    public static Response listAutoDepositRegistration() throws Exception {
        Logger.logAction("List all Auto Deposit Registrations");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to list auto deposit registrations
        String url = String.format("%s%s?profileId=%s", URL_Base, AutoDeposit.autoDepositBase, CHS_Profile.getEMTProfileID());
        Logger.logComment(url);

        request.header("x-api-key", XAPIKEY);

        // List Auto Deposit Registrations
        request.header("x-api-key", XAPIKEY);
        response = sendRequest(request, Method.GET, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("List Auto Deposit Registrations Success");
        } else {
            Logger.logWarning(String.format("Unable to List Auto Deposit Registrations - %s", statusCode));
        }
        return response;
    }

    /**
     * API to update auto deposit registration
     *
     * @param autoDepositId - auto deposit registration id
     * @return - response
     * @throws Exception
     */
    private static Response updateAutoDepositRegistration(String autoDepositId) throws Exception {
        Logger.logAction("Update AutoDeposit Registration");
        Response response;

        RequestSpecification request = getRequestHeader();

        String profileID = CHS_Profile.getEMTProfileID();

        // URL to update Auto Deposit Registration
        String url = String.format("%s%s/%s", URL_Base, AutoDeposit.autoDepositBase, autoDepositId);
        Logger.logComment(url);

        // Body to update Auto Deposit Registration
        JSONObject parameters = new JSONObject();
        parameters.put("profileId", profileID);
        parameters.put("registeredLegalName", getFakeData().name().name());
        parameters.put("transitNumber", getFakeData().number().digits(4));
        parameters.put("accountNumber", getFakeData().number().digits(7));
        if (AutomationData.isDebitCardRetail()) {
            parameters.put("retailFirstName", getFakeData().name().firstName());
            parameters.put("retailLastName", getFakeData().name().lastName());
        } else {
            parameters.put("businessTradeName", getFakeData().company().name());
        }

        request.body(parameters);
        request.header("x-api-key", XAPIKEY);
        // Update Auto Deposit Registration
        response = sendRequest(request, Method.PUT, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 204) {
            Logger.logComment("Update Auto Deposit Registration Success");
        } else {
            Logger.logWarning(String.format("Unable to Update Auto Deposit Registration - %s", statusCode));
        }
        return response;
    }


    /**
     * API to delete auto deposit registration
     *
     * @param autoDepositID auto deposit registration ID to delete
     * @return response
     * @throws Exception
     */
    private static Response deleteAutoDepositRegistration(String autoDepositID) throws Exception {
        Logger.logAction(String.format("Deleting Auto Deposit Registration ID: %s", autoDepositID));

        // URL to delete auto deposit registration
        String url = String.format("%s%s%s?profileId=%s", URL_Base, AutoDeposit.autoDepositBase, autoDepositID, CHS_Profile.getEMTProfileID());
        Logger.logComment(url);

        RequestSpecification request = getRequestHeader();
        request.header("x-api-key", XAPIKEY);
        // Delete Auto Deposit Registration
        Response response = sendRequest(request, Method.DELETE, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 204) {
            Logger.logComment(String.format("Delete Auto Deposit Registration Success - %s", autoDepositID));
        } else {
            Logger.logWarning(String.format("Unable to Delete Auto Deposit Registration - %s", autoDepositID));
        }
        return response;
    }

    /**
     * Add multiple Auto Deposit registrations
     *
     * @param index number of AD registrations to add
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Add \"(.+)\" Auto Deposit Registration")
    public static void addAutoDepositRegistrations(int index) throws Exception {
        Logger.logAction(String.format("Add '%d' auto deposit registrations", index));
        Response response;
        for (int i = 1; i <= index; i++) {
            String email = String.format("%s@gmail.com", RandomStringUtils.randomAlphanumeric(8).toLowerCase());
            response = addAutoDepositRegistration(email);

            if (response.getStatusCode() != 201) {
                throw new Exception(String.format("Unable to add auto deposit number or index '%d'.\nResponse: %s", i, response.prettyPrint()));
            } else {
                Logger.logComment(String.format("%d Auto Deposit Registration added with ID: %s", i, response.jsonPath().getString("autoDepositId")));
            }
        }
    }

    /**
     * Verify 5 Auto Deposit registrations is the Max allowed limit
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Verify Max Auto Deposit Registrations that can be added is 5")
    public static void verifyMax5AutoDepositAllowed() throws Exception {
        Logger.logAction("Verify Max 5 Auto Deposit threshold error");
        Response response = listAutoDepositRegistration();
        String maxAutoDepositRegistrations = response.jsonPath().getString("maxAutoDepositRegistrations");
        Assert.assertEquals("5", response.jsonPath().getString("maxAutoDepositRegistrations"), String.format("Max Auto Deposit registration is NOT 5. It is '%s'", maxAutoDepositRegistrations));
    }

    /**
     * Get all auto deposit registration ID's
     *
     * @return list of all auto deposit registration ID's
     * @throws Exception
     */
    private static List<String> getAllAutoDepositRegistrationIDs() throws Exception {
        Logger.logAction("Get all AutoDeposit Registration ID's");
        List<Map> allAutoDeposits = getAllAutoDepositRegistrations();
        List<String> allAutoDepositIDs = new ArrayList<>();

        for (Map autoDeposit : allAutoDeposits) {
            allAutoDepositIDs.add(autoDeposit.get("autoDepositId").toString());
        }
        return allAutoDepositIDs;
    }

    /**
     * Get all auto deposit registration ID's that are not registered
     *
     * @return list of all auto deposit registration ID's
     * @throws Exception
     */
    private static List<String> getAllNonRegisteredAutoDepositRegistrationIDs() throws Exception {
        Logger.logAction("Get all AutoDeposit Registration ID's");
        List<Map> allAutoDeposits = getAllAutoDepositRegistrations();
        List<String> allAutoDepositIDs = new ArrayList<>();
        for (Map autoDeposit : allAutoDeposits) {
            if (!autoDeposit.get("autoDepositStatus").equals("Active")) {
                Logger.logComment(String.format("Deleting Auto Deposit '%s'", autoDeposit));
                allAutoDepositIDs.add(autoDeposit.get("autoDepositId").toString());
            }
        }
        return allAutoDepositIDs;
    }

    /**
     * Get all Auto Deposit Registrations
     *
     * @return map of all auto deposit registrations
     * @throws Exception
     */
    private static List<Map> getAllAutoDepositRegistrations() throws Exception {
        Logger.logAction("Get all AutoDeposit Registrations");
        Response response = listAutoDepositRegistration();
        List<Map> allAutoDeposits = response.jsonPath().getList("autoDepositRegistrationList");
        if (allAutoDeposits.isEmpty()) {
            Logger.logComment("There are NO auto deposit registrations for this profile");
        } else {
            Logger.logComment(String.format("There are '%d' auto deposit registrations for this profile", allAutoDeposits.size()));
        }
        return allAutoDeposits;
    }

    /**
     * Delete all auto deposit registrations
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Delete all AutoDeposit Registrations")
    public static void deleteAllAutoDepositRegistrations() throws Exception {
        Logger.logAction("Deleting all Auto Deposit Registrations");
        List<String> allAutoDepositIDs = getAllAutoDepositRegistrationIDs();
        for (String autoDepositID : allAutoDepositIDs) {
            deleteAutoDepositRegistration(autoDepositID);
        }
    }

    /**
     * Delete all Non Registered auto deposit registrations
     *
     * @throws Exception
     */

    public static void deleteAllNonRegisteredAutoDepositRegistrations() throws Exception {
        Logger.logAction("Deleting all Non Registered Auto Deposit Registrations");
        List<String> allAutoDepositIDs = getAllNonRegisteredAutoDepositRegistrationIDs();
        for (String autoDepositID : allAutoDepositIDs) {
            if (autoDepositID.trim().length() > 0)
                Logger.logComment(String.format("Deleting the auto Deposit ID: '%s'", autoDepositID));
            deleteAutoDepositRegistration(autoDepositID);
        }
    }

    /**
     * Pre Condition / Setup method: Delete all auto deposit registrations
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Setup: Delete all AutoDeposit Registrations")
    public static void deleteAllAutoDepositRegistrationsPreCondition() throws Exception {
        deleteAllAutoDepositRegistrations();
    }

    /**
     * Pre Condition / Setup method: Delete all non-registered auto deposit registrations
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Setup: Delete all non-registered AutoDeposit Registrations")
    public static void deleteAllNonRegisteredAutoDepositRegistrationsPreCondition() throws Exception {
        deleteAllNonRegisteredAutoDepositRegistrations();
    }

    /**
     * Verify number of auto deposit registrations
     *
     * @param index number of AD registrations expected
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Verify \"(.+)\" Auto Deposit Registrations are available")
    public static void verifyNumberOfADRegistrations(int index) throws Exception {
        Logger.logAction(String.format("Verify '%d' number of Auto Deposit registrations are available", index));
        List<String> autoDepositList = getAllAutoDepositRegistrationIDs();
        Assert.assertEquals(index, autoDepositList.size(),
                String.format("Number of Auto Deposit Registrations for profile '%s' do NOT match. Expected '%d', available '%d'", CHS_Profile.getEMTProfileID(), index, autoDepositList.size()));
    }

    /**
     * Health Check AutoDeposit APIs
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Health Check 'AutoDeposit - List / Add / Update / Delete'")
    public static void healthCheckAutoDeposit() throws Exception {

        // List Auto Deposit Registrations
        Response response = listAutoDepositRegistration();
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to List AutoDeposit Registrations. Response: %s", response.prettyPrint()));

        // Add Auto Deposit Registration Recipient
        response = addAutoDepositRegistration(getFakeData().internet().emailAddress());
        Assert.assertEquals(response.statusCode(), 201, String.format("Error - Unable to Add AutoDeposit Registration. Response: %s", response.prettyPrint()));
        String autoDepositId = response.jsonPath().getString("autoDepositId");

        // Update Auto Deposit Registration
        response = updateAutoDepositRegistration(autoDepositId);
        Assert.assertEquals(response.statusCode(), 204, String.format("Error - Unable to Update Auto Deposit Registration. Response: %s", response.prettyPrint()));

        // Delete Auto Deposit Registration
        response = deleteAutoDepositRegistration(autoDepositId);
        Assert.assertEquals(response.statusCode(), 204, String.format("Error - Unable to Delete Auto Deposit Registration. Response: %s", response.prettyPrint()));
    }
}
