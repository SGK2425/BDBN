package com.quantum.steps.api.bos.manageProfile;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.mcadmin.MCAdminApi;
import com.quantum.steps.api.olbadmin.OLBAdminApi;
import com.quantum.steps.ui.manageProfile.changePassword.ChangePasswordWeb;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.util.Random;

import static com.quantum.steps.api.bos.signIn.BOS_Authentication.*;

public class BOS_ManageProfile extends BOS_Base {
    /**
     * Api to change Password
     *
     * @param currentPassword
     * @param newPassword
     * @return
     * @throws Exception
     */
    public static Response changePassword(String currentPassword, String newPassword) throws Exception {
        Logger.logAction("BOS - Change Password");
        RequestSpecification request = getRequestHeader();

        //Set Cookies
        request.cookies(getCookies());

        String url = String.format("%s%s", URL_Base, API.changePassword);

        // Request Header
        JSONObject HdrRq = getHdrRq();
        HdrRq.put("mfaDeviceToken", getKeyValue(Key.mfaDeviceToken));

        //Request body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.currentPassword, currentPassword);
        BodyRq.put(Key.newPassword, newPassword);
        BodyRq.put(Key.repeatedNewPassword, newPassword);

        JSONObject ChangePasswordRq = new JSONObject();
        ChangePasswordRq.put(BOS_Base.HdrRq, HdrRq);
        ChangePasswordRq.put(BOS_Base.BodyRq, BodyRq);

        JSONObject body = new JSONObject();
        body.put(Node.changePassword, ChangePasswordRq);
        request.body(body);

        //Send Request to change password
        Response response = sendRequest(request, Method.POST, url);

        int responseCode = response.getStatusCode();
        Assert.assertTrue(responseCode == 200, "Unexpected Response code");
        return response;
    }

    /**
     * Method to reset Debit/Master card password and set it to default
     *
     * @throws Exception
     */
    public static Response resetPasswordToDefault() throws Exception {
        String passwords[] = {AutomationData.PASSWORD + new Random().nextInt(1000), AutomationData.PASSWORD};

        // Verify Credential and Assert
        String cardNumber = AutomationData.getCardNumber();
        Response response = bosVerifyCredential(cardNumber,AutomationData.getCardPassword());
        BOS_Base.assertBOSCallSuccess(getResponseNode(BOS_Base.Node.verifyCredential), response);

        response = bosAuthenticate(cardNumber);

        //Set New Password
        Logger.logComment(String.format("Changing password to %s", passwords[0]));
        response = changePassword("", passwords[0]);
        SoftAssert softAssert = new SoftAssert();
        if(response.asString().contains(Node.changePassword))
            softAssert.assertTrue(response.asString().contains(Node.changePassword),String.format("Change Password failed for password %s and response is %s", passwords[0],response.asString()));
        else
            Logger.logWarning("[FAILED] Error response for setting Password for "+AutomationData.getCardNumber());

        String password2 = passwords[0] + "2";
        Logger.logComment(String.format("Changing password to %s", password2));
        response = changePassword(passwords[0], password2);
        softAssert.assertTrue(response.asString().contains(Node.changePassword),String.format("Change Password failed for password %s and response is %s",password2,response.asString()));

        Logger.logComment(String.format("Changing password to %s", passwords[1]));
        response = changePassword(password2, passwords[1]);
        softAssert.assertTrue(response.asString().contains(Node.changePassword),String.format("Change Password failed for password %s and response is %s",passwords[1],response.asString()));
        AutomationData.userDetails.get().replace(AutomationData.Key.password, passwords[1]);
        Logger.logComment(String.format("Password for card %s has been reset to default %s", AutomationData.getCardNumber(), passwords[1]));

        softAssert.assertAll();
        return response;
    }

    /**
     * step to change password if ChangePassword class was used and set password (Stored it). It will set password back to data sheet password in the end.
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Profile : Change Password Use Current")
    public static void changePasswordStepUseCurrentGeneral() throws Exception {
        Logger.logStep("BOS - Manage Profile : Change Password Use Current");
        String randomPass = AutomationData.generateRandomPassword();
        String passwords[] = {ChangePasswordWeb.currentPassword.get(), randomPass, randomPass + 1,AutomationData.getLoginPassword()};
        for (int i = 0; i < passwords.length-1; i++) {
            String currentPass = passwords[i];
            String newPass = "";
            if (i == 2)
                newPass = passwords[3];
            else
                newPass = passwords[i + 1];
            Logger.logComment(String.format("Changing password from %s to %s", currentPass, newPass));
            Response response = changePassword(currentPass, newPass);
            assertBOSCallSuccess("ChangePasswordRs", response);
        }
    }

    /**
     * step to change password
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Profile : Change Password")
    public static void changePasswordStep() throws Exception {
        Logger.logStep("BOS - Manage Profile : Change Password");
        String randomPass = AutomationData.generateRandomPassword();
        String passwords[] = {AutomationData.getLoginPassword(), randomPass, randomPass + 1};
        for (int i = 0; i < passwords.length; i++) {
            String currentPass = passwords[i];
            String newPass = "";
            if (i == 2)
                newPass = passwords[0];
            else
                newPass = passwords[i + 1];
            Logger.logComment(String.format("Changing password from %s to %s", currentPass, newPass));
            Response response = changePassword(currentPass, newPass);
            assertBOSCallSuccess("ChangePasswordRs", response);
        }
    }

    /**
     * step to change password
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Profile : Change Password One Time And Save New Password to Data Object")
    public static String changePasswordOneTime() throws Exception {
        Logger.logStep("BOS - Manage Profile : Change Password One Time And Save New Password to Data Object");
        String randomNewPassword = AutomationData.generateRandomPassword();
        String currentPassword = AutomationData.getLoginPassword();
        Logger.logComment(String.format("Changing password from %s to %s", currentPassword, randomNewPassword));
        Response response = changePassword(currentPassword, randomNewPassword);
        assertBOSCallSuccess("ChangePasswordRs", response);
        AutomationData.setLoginCardDetails(AutomationData.getLoginCardNumber(), randomNewPassword);
        return randomNewPassword;
    }

    /**
     * Step to reset Debit card password to default
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Reset Debit card Password to default")
    public static void resetDebitPasswordStep() throws Exception {
        Logger.logStep("Reset Debit card password to default");
        OLBAdminApi.adminSignIn();
        OLBAdminApi.searchCard();
        OLBAdminApi.generateTemporaryPasswordForDebitCard();
        Thread.sleep(1000);
        AutomationData.userDetails.get().replace(AutomationData.Key.password, OLBAdminApi.temporaryPassword.get());
        resetPasswordToDefault();
    }

    /**
     * Step to reset Master card password to default
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Reset Master card Password to default")
    public static void resetMasterCardPasswordStep() throws Exception {
        Logger.logStep("Reset Master card password to default");
        MCAdminApi.generateTemporaryPasswordMasterCard();
        resetPasswordToDefault();
    }
}