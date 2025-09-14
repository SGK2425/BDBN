/**
 * Handles Channel Service API's for EMT - Profile. Gets Profile ID's for Retail and Small Business test cards
 * For Retail - Connects to OLB DB to get profile ID. For Small Business - Gets Profile ID via System Properties
 * Created By - Roland Castelino - 16 Feb 2020
 */

package com.quantum.steps.api.chs.emt.profile;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.emt.BOS_getEMTProfile;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.db.DataBaseConnection;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.sql.ResultSet;

public class CHS_Profile extends ChannelServices_Base {

    private static final String CREDENTIAL_USER_ID = "CREDENTIAL_USER_ID";

    // Need to be initialized when their values are being set
    private static ThreadLocal<String> emtProfileID = ThreadLocal.withInitial(() -> null);

    /**
     * Set EMT profile ID
     * @throws Exception
     */
    public static void setProfileID() throws Exception {
        Logger.logAction("Setting EMT Profile ID for CHS");
        emtProfileID.set(getProfileID());
        registerForETransferIfNotRegistered();
        emtProfileID.set(getProfileID());
    }

    /**
     * Use this method to get EMT Profile ID
     * @return EMT Profile ID
     * @throws Exception
     */
    public static String getEMTProfileID() throws Exception {
        return emtProfileID.get();
    }

    /**
     * API to Get EMT Profile
     * @return response
     * @throws Exception
     */
    private static Response getEMTProfile() throws Exception {
        Logger.logAction("Get EMT Profile");
        String url;
        RequestSpecification request = getRequestHeader();

        if (AutomationData.isDebitCardRetail()) {
            // URL to get profile ID for Retail
            url = String.format("%s%s%s", URL_Base, Profile.profileRetail, getEMTProfileID());
        } else {
            // URL to get profile ID for Small Business
            url = String.format("%s%s", URL_Base, Profile.profileBase);
        }

        // Get EMT Profile
        Response response = sendRequest(request, Method.GET, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Get Profile ID Response Success");
        } else {
            Logger.logWarning(String.format("Unable to Get Profile - %s", statusCode));
        }
        return response;
    }

    /**
     * API to Add EMT Profile
     * @return response
     * @throws Exception
     */
    private static Response addProfile() throws Exception {
        Logger.logAction("Add Profile for test card");
        RequestSpecification request = getRequestHeader();

        String url = String.format("%s%s", URL_Base, Profile.profileBase);

        JSONObject bodyParameters = new JSONObject();
        String profileId = getFakeData().random().hex(32);
        String email = getFakeData().internet().emailAddress();
        if (AutomationData.isDebitCardRetail()) {
            bodyParameters.put("firstName", getFakeData().name().firstName());
            bodyParameters.put("middleName", "");
            bodyParameters.put("lastName", getFakeData().name().lastName());
            bodyParameters.put("profileId", profileId);
        } else {
            bodyParameters.put("businessName", getFakeData().company().name());
        }
        bodyParameters.put("emailAddress", email);
        bodyParameters.put("language", "en_CA");

        request.body(bodyParameters);

        // Add EMT Profile
        Response response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 201) {
            Logger.logComment("Add EMT Profile Response Success");
            registerDebitCardForEMTInOlbDB(profileId, email);
        } else {
            Logger.logWarning(String.format("Unable to Add Profile - %s", statusCode));
        }
        return response;
    }

    /**
     * API to Update EMT Profile
     * @return response
     * @throws Exception
     */
    private static Response updateProfile() throws Exception {
        Logger.logAction("Update Profile for test card");
        RequestSpecification request = getRequestHeader();

        String profileID = CHS_Profile.getEMTProfileID();

        String url = String.format("%s%s/%s", URL_Base, Profile.profileBase, profileID);

        JSONObject bodyParameters = new JSONObject();
        if (AutomationData.isDebitCardRetail()) {
            bodyParameters.put("firstName", getFakeData().name().firstName());
            bodyParameters.put("middleName", "");
            bodyParameters.put("lastName", getFakeData().name().lastName());
        } else {
            bodyParameters.put("businessName", getFakeData().company().name());
        }
        bodyParameters.put("emailAddress", getFakeData().internet().emailAddress());
        bodyParameters.put("language", "en_CA");

        request.body(bodyParameters);

        // Update EMT Profile
        Response response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Update EMT Profile Response Success");
        } else {
            Logger.logWarning(String.format("Unable to Update Profile - %s", statusCode));
        }
        return response;
    }

    /**
     * Get EMT Profile ID for Retail or Small Business card
     * @return profile ID
     * @throws Exception
     */
    public static String getProfileID() throws Exception {
        String testCard = AutomationData.getCardNumber();

        // If test card is same as current card and profile ID is not null, then we have the profile ID and hence do not need to get profile ID again.
        try {
            if (testCard.equals(AutomationData.getCurrentCard()) && (getEMTProfileID() != null)) {
                Logger.logComment(String.format("Card '%s' already has EMT profile acquired: '%s'", testCard, getEMTProfileID()));
                return getEMTProfileID();
            }
        } catch (Exception ex) {
            Logger.logComment(String.format("No EMT Profile available for card '%s' so would need to get profile.", testCard));
        }
        Logger.logComment(String.format("Getting EMT profile for Card '%s'", testCard));

        String emtProfile = "";

        // Set current test card
        AutomationData.setCurrentCard(testCard);

        Logger.logAction(String.format("Get Profile ID for Test Card: %s", testCard));

        if (AutomationData.isDebitCardRetail()) {
            // If Debit Card is Retail, we query the OLB DB to get profile ID
            Logger.logComment("Getting Profile ID for Retail");
            String query = String.format("select * from E_TRANSFER_REGISTRATION where fbc='%s'", testCard);
            emtProfile = DataBaseConnection.queryDataBaseAndGetValueOf(query, CREDENTIAL_USER_ID);
        } else if (AutomationData.isDebitCardSB()) {
            // If Debit Card is Small Business, we get Profile via CHS API
            Logger.logComment("Getting Profile ID for Small Business");
            Response response;
            response = getEMTProfile();
            emtProfile = response.jsonPath().getString("profile.profileId");
        } else {
            Logger.logWarning((String.format("Error - Unable to identify test card Retail or Small Business based on BIN number - %s", testCard)));
            throw new Exception(String.format("Error - Unable to identify test card Retail or Small Business based on BIN number - %s", testCard));
        }
        Logger.logComment(String.format("Test Card '%s' as EMT Profile ID '%s'", testCard, emtProfile));
        BOS_getEMTProfile.bosSignInAndGetEMTProfile();
        return emtProfile;
    }

    /**
     * Register debit card in OLB DB (Only for Retail)
     * @param CREDENTIAL_USER_ID - profile id
     * @param EMAIL - registered email address
     * @throws Exception
     */
    private static void registerDebitCardForEMTInOlbDB(String CREDENTIAL_USER_ID, String EMAIL) throws Exception {
        Logger.logAction("Register Card in EMT OLB DB (only for Retail)");
        String testCard = AutomationData.getCardNumber();
        if (AutomationData.isDebitCardRetail()) {
            Logger.logComment(String.format("Insert EMT Registration details in OLB DB for test card: %s", testCard));
            String query = String.format("insert into E_TRANSFER_REGISTRATION (CREDENTIAL_USER_ID, FBC, EMAIL, LANGUAGE, EMT_FLAG, WU_FLAG, CREATED_BY) values('%s', '%s', '%s', 'en', 'Y', 'N', 'IR')",
                    CREDENTIAL_USER_ID.toLowerCase(), testCard, EMAIL);
            ResultSet result = DataBaseConnection.queryDatabase(query);
            Logger.logComment(String.format("Test Debit Card '%s' is registered for EMT in OLB DB: ", testCard));
        } else {
            Logger.logWarning(String.format("Test Card '%s' is Small Business and hence need not be registered for EMT in OLB DB", testCard));
        }
    }

    /**
     * Register card for EMT is not already registered
     * @throws Exception
     */
    private static void registerForETransferIfNotRegistered() throws Exception {
        Logger.logAction("Register for EMT if Debit card not registered");
        if (!isDebitCardRegisteredForEMT()) {
            if (AutomationData.isDebitCardRetail()) {
                deRegisterDebitCardForEMT();
            }
            addProfile();
        }
    }



    /**
     * Check if Debit Card is registered for EMT
     * @return true if registered for EMT else false
     * @throws Exception
     */
    private static boolean isDebitCardRegisteredForEMT() throws Exception {
        Logger.logAction("Check if Debit Card is registered for EMT");
        if (AutomationData.isDebitCardRetail()) {
            return !getProfileID().equals("");
        } else {
            return !(getProfileID() == null);
        }
    }
    /**
     * De-Register EMT for a retail debit card
     * @throws Exception
     */
    private static void deRegisterDebitCardForEMT() throws Exception {
        String testCard = AutomationData.getCardNumber();
        try {
            if (getEMTProfileID().isEmpty()) {
                Logger.logComment(String.format("Test Card '%s' is NOT registered for EMT, hence no need to de-register. Skipping this step.", testCard));
            } else {
                if (AutomationData.isDebitCardRetail()) {
                    Logger.logComment(String.format("De-Registering EMT Profile for Test Card: %s", testCard));
                    String query = String.format("delete from E_TRANSFER_REGISTRATION where fbc='%s'", testCard);
                    int result = DataBaseConnection.updateDatabase(query);
                    Logger.logComment(String.format("Test Debit Card '%s' is de-registered from EMT", testCard));
                } else {
                    Logger.logWarning(String.format("Unable to register EMT profile in OLB DB for test card - '%s'. Can de-register only Retail cards", testCard));
                    throw new Exception(String.format("Unable to register EMT profile in OLB DB for test card - '%s'. Can de-register only Retail cards", testCard));
                }
            }
        } catch (Exception ex) {
            Logger.logComment(String.format("Test Card '%s' is NOT registered for EMT, hence no need to de-register. Skipping this step.", testCard));
            Logger.logExceptionStackTrace(ex.getStackTrace());
        }
    }

    /**
     * Get the registered EMT Email ID for a profile
     * @return EMT registered Email ID
     * @throws Exception
     */
    public static String getEMTRegisteredEmail() throws Exception {
        Logger.logAction("Get Registered EMT Email Id via API");
        String emtRegisteredEmail = getEMTProfile().jsonPath().getString("profile.emailAddress");
        Logger.logComment(String.format("EMT registered email for this profile - %s", emtRegisteredEmail));
        return emtRegisteredEmail;
    }

    /**
     * Get and Save EMT Profile ID
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Get and Save EMT Profile ID")
    public static void getAndSaveEMTProfileID() throws Exception {
        setProfileID();
    }

    /**
     * De-Register a retail Debit card for EMT
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: De-Register a retail Debit card for EMT if already registered")
    public static void deRegisterRetailDebitForEMT() throws Exception {
        Logger.logAction("De-Register for EMT -Retail Debit card");
        emtProfileID.set(getProfileID());
        if (AutomationData.isDebitCardRetail()) {
            deRegisterDebitCardForEMT();
        }
    }

    /**
     * Health Check Get EMT Profile API
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Health Check 'Get Profile'")
    public static void healthCheckGetProfile() throws Exception {
        Response response = getEMTProfile();
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Get EMT Profile. Response: %s", response.prettyPrint()));
        setProfileID();
    }
}
