package com.quantum.steps.api.rsa;

import com.google.common.base.Joiner;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.listeners.ProxyListener;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.API_Base;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import cucumber.api.java.en.Given;
import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.commons.io.IOUtils;
import org.junit.Assert;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class RSAApi extends API_Base {
    //(TODO: baseURL to be parameterized for flexibility to access across env)
    private static String baseURL = "https://api.vme.sk.secure.channels.qa2.osft.qa-ext.bmogc.net";
    private static String endPoint = "/AdaptiveAuthentication/services/AdaptiveAuthentication";
    private static final String xmlBody = getXMLPath("rsa", "mfaEnroll.xml");

    public enum BodyType {
        DEBITDELETE,
        DEBITVERIFY,
        CREDITDELETE,
        CREDITVERIFY,
        DEBITLOCK,
        DEBITUNLOCK,
        CREDITLOCK,
        CREDITUNLOCK
    }

    /**
     *  RSA uses SOAP api's to make requests
     *  card status supported : UnEnroll (Delete), Enroll (Verify), Lock, UnLock
     *  cards supported : debit and credit cards
     */
    public static void setCardStatus(BodyType whatBody) throws Exception {
        String url = String.format("%s%s", baseURL, endPoint);
        Logger.logComment(url);
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = getHeader();
        Map getCardDetails = getCardType(whatBody);
        String card = AutomationData.getCardNumber();
        String body = getBody().
                replace("{CARD_NUMBER}", card).
                replace("{STATUS}", getCardDetails.get("cardStatus").toString()).
                replace("{CARD_TYPE}", getCardDetails.get("cardType").toString());
        request.body(body);
        Response response = sendRequest(request, Method.POST, url, false);
        Assert.assertEquals(String.format("%s failed - status code %s", baseURL + endPoint, response.getStatusCode()), response.getStatusCode(), 200);
        Logger.logComment("Response code : " + response.getStatusCode());
    }

    private static RequestSpecification getHeader() {
        RequestSpecification request = given();
        request.header("Content-Type", "text/xml");
        request.header("Accept", "*/*");
        request.header("Accept-Encoding","gzip, deflate, br");
        request.header("Connection", "keep-alive");
        request.header("Cookie","7516a5d64d334e89d43d051426769a09=dea4d9d7aa177961cd5e2e569d56a2ff; JSESSIONID=0000ommgDLnu4z_siBuMNxyMnsS:1a27v438r");
        return request;
    }

    /*
     *  Body will be read from mfaEnroll.xml file
     */
    private static String getBody() throws IOException {
        FileInputStream fileInputStream = new FileInputStream(new File(xmlBody));
        return IOUtils.toString(fileInputStream, "UTF-8");
    }

    /*
     *   BMO_OLB for olb cards
     *   BMO_MC for MC cards
     *   card status supported : UnEnroll (Delete), Enroll (Verify), Lock, UnLock
     */
    private static Map getCardType(BodyType bodyType) {
        Map cardType = new HashMap();
        switch (bodyType) {
            case DEBITDELETE:
                cardType.put("cardType", "BMO_OLB");
                cardType.put("cardStatus", "DELETE");
                break;
            case DEBITVERIFY:
                cardType.put("cardType", "BMO_OLB");
                cardType.put("cardStatus", "VERIFIED");
                break;
            case DEBITLOCK:
                cardType.put("cardType", "BMO_OLB");
                cardType.put("cardStatus", "LOCKOUT");
                break;
            case DEBITUNLOCK:
                cardType.put("cardType", "BMO_OLB");
                cardType.put("cardStatus", "UNLOCKED");
                break;
            case CREDITDELETE:
                cardType.put("cardType", "BMO_MC");
                cardType.put("cardStatus", "DELETE");
                break;
            case CREDITVERIFY:
                cardType.put("cardType", "BMO_MC");
                cardType.put("cardStatus", "VERIFIED");
                break;
            case CREDITLOCK:
                cardType.put("cardType", "BMO_MC");
                cardType.put("cardStatus", "LOCKOUT");
                break;
            case CREDITUNLOCK:
                cardType.put("cardType", "BMO_MC");
                cardType.put("cardStatus", "UNLOCKED");
                break;
        }
        return cardType;
    }

    private static String getXMLPath(String SoapApiFolder, String xmlFileName) {
        final String modulePath = System.getProperty("user.dir");
        final String soapPath = Joiner.on(File.separator)
                .join(modulePath, "src", "main", "java", "com", "quantum", "steps", "api", SoapApiFolder);
        return Joiner.on(File.separator).join(soapPath, xmlFileName);
    }

    @QAFTestStep
    @Given("RSA Api - Set the card status to UnEnrolled")
    public void setCardToUnEnrolled() throws Exception {
        Logger.logStep("Set Card status to Delete");
        RSAApi.setCardStatus(RSAApi.BodyType.DEBITDELETE);
    }

    @QAFTestStep
    @Given("RSA Api - Set the card status to Deleted and Unlocked")
    public void setCardToDeletedAndUnlocked() throws Exception {
        Logger.logStep("Set Card status to Delete and Unlocked");
        RSAApi.setCardStatus(RSAApi.BodyType.DEBITDELETE);
        RSAApi.setCardStatus(RSAApi.BodyType.DEBITUNLOCK);
    }

    @QAFTestStep
    @Given("RSA Api - Set the card status to Locked")
    public void setCardToLocked() throws Exception {
        Logger.logStep("Set Card status to Locked");
        RSAApi.setCardStatus(BodyType.DEBITLOCK);
    }

    @QAFTestStep
    @Given("RSA Api - Set the card status to Unlocked")
    public void setCardToUnlocked() throws Exception {
        Logger.logStep("Set Card status to Unlocked");
        RSAApi.setCardStatus(BodyType.DEBITUNLOCK);
    }

    @QAFTestStep
    @Given("RSA Api - Set the card status to Verified")
    public void setCardToVerified() throws Exception {
        Logger.logStep("Set Card status to Verified");
        RSAApi.setCardStatus(BodyType.DEBITLOCK);
        RSAApi.setCardStatus(BodyType.DEBITUNLOCK);
        BOS_Authentication.loginAndSaveSecurityQuestions();
    }
}
