package com.quantum.steps.api.bos.profileReview;

import com.github.javafaker.Faker;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.chs.osfi.customerEvent.CustomerEvent_API;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.commons.math3.analysis.function.Add;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.File;
import java.util.Locale;


public class BOS_ValidatePostalAddress extends BOS_Base {

    private static String validatePostalAddress = getSchemaPathWithFileName("validatePostalAddress.json");
    private static String validatePostalAddress401ErrorCode = getSchemaPathWithFileName("validatePostalAddress401ErrorCode.json");


    /**
     * Class to hold newAddress values
     */
    public static class NewAddress {
        //TODO: Faker is not giving valid address which we cant use in this validatePostalAddress. Because of canada post validation.
        public String postal = "M2H1A1";
        public String streetName = "Pineway blvd";
        public String streetNumber = "24";
        public String apartmentSuit = "";
        public String city = "Toronto";
        public String province = "ON";
        public String deliveryModeType = "GD";
        public String emailAddress = AutomationData.getFakeData().internet().emailAddress();
        public boolean physicalAddress = true;
        public boolean ruralAddress = true;
        public boolean foreign = true;
        public boolean valid = true;


        //homeTelephoneNumber
        public String homeTelephoneNumberAreaCode = AutomationData.getFakeData().phoneNumber().subscriberNumber();
        public String homeTelephoneNumberCountryCode = "1";
        public String homeTelephoneNumberExtension = AutomationData.getFakeData().phoneNumber().extension();
        public String homeTelephoneNumberLocalNumber = "5295533";

        //businessTelephoneNumber
        public String businessTelephoneNumberAreaCode = "905";
        public String businessTelephoneNumberCountryCode = "1";
        public String businessTelephoneNumberExtension = "23";
        public String businessTelephoneNumberLocalNumber = "5295533";

        //mobileTelephoneNumber
        public String mobileTelephoneNumberAreaCode = "647";
        public String mobileTelephoneNumberCountryCode = "1";
        public String mobileTelephoneNumberExtension = "23";
        public String mobileTelephoneNumberLocalNumber = "5295533";

    }

    /**
     * validatePostalAddress Check
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    private Response getValidatePostalAddress(JSONObject body) throws Exception {
        // URL to profile
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.validatePostalAddress);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.validatePostalAddress, reqHdr, body);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }


    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        //newAddressFields class holds values of newAddress. Can be change in future.
        NewAddress newAddressFields = new NewAddress();
        //Creating JSONObject for newAddress and Other Child Objects
        JSONObject newAddress = new JSONObject();
        JSONObject homeTelephoneNumber = new JSONObject();
        JSONObject businessTelephoneNumber = new JSONObject();
        JSONObject mobileTelephoneNumber = new JSONObject();
        JSONObject faxTelephoneNumber = new JSONObject();
        // BodyRq returns the final JSON object.
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                newAddress.put(Key.building, "");
                newAddress.put(Key.home, true);
                newAddress.put(Key.inCareOf, "");
                newAddress.put(Key.postal, newAddressFields.postal);
                newAddress.put(Key.statement, false);
                newAddress.put(Key.streetName, newAddressFields.streetName);
                newAddress.put(Key.streetNumber, newAddressFields.streetNumber);
                newAddress.put(Key.city, newAddressFields.city);
                newAddress.put(Key.province, newAddressFields.province);
                newAddress.put(Key.geographicArea, "");
                newAddress.put(Key.apartmentSuiteType, "");
                newAddress.put(Key.apartmentSuiteNumber, "");
                newAddress.put(Key.deliveryModeType, newAddressFields.deliveryModeType);
                newAddress.put(Key.deliveryModeName, "");
                newAddress.put(Key.deliveryInstallationType, "");
                newAddress.put(Key.deliveryInstallationQualifier, "");
                newAddress.put(Key.deliveryInstallationName, "");
                newAddress.put(Key.deliveryModeIndicator, "");
                newAddress.put(Key.deliveryInstallationIndicator, "");
                newAddress.put(Key.extraDeliveryInfo, "");
                newAddress.put(Key.functionTitleInfo, "");
                newAddress.put(Key.floor, "2");
                newAddress.put(Key.country, "");
                newAddress.put(Key.description, "");
                newAddress.put(Key.postalManagementVerificationCodeOcif, "");
                newAddress.put(Key.emailAddress, newAddressFields.emailAddress);
                newAddress.put(Key.physicalAddress, newAddressFields.physicalAddress);
                newAddress.put(Key.ruralAddress, newAddressFields.ruralAddress);
                newAddress.put(Key.foreign, newAddressFields.foreign);
                newAddress.put(Key.valid, newAddressFields.valid);

                // Adding child object to homeTelephoneNumber
                homeTelephoneNumber.put(Key.areaCode, newAddressFields.homeTelephoneNumberAreaCode);
                homeTelephoneNumber.put(Key.extension, newAddressFields.homeTelephoneNumberExtension);
                homeTelephoneNumber.put(Key.localNumber, newAddressFields.homeTelephoneNumberLocalNumber);
                homeTelephoneNumber.put(Key.countryCode, newAddressFields.homeTelephoneNumberCountryCode);
                // Adding child object to businessTelephoneNumber
                businessTelephoneNumber.put(Key.areaCode, newAddressFields.businessTelephoneNumberAreaCode);
                businessTelephoneNumber.put(Key.extension, newAddressFields.businessTelephoneNumberExtension);
                businessTelephoneNumber.put(Key.localNumber, newAddressFields.businessTelephoneNumberLocalNumber);
                businessTelephoneNumber.put(Key.countryCode, newAddressFields.businessTelephoneNumberCountryCode);
                // Adding child object to mobileTelephoneNumber
                mobileTelephoneNumber.put(Key.areaCode, newAddressFields.mobileTelephoneNumberAreaCode);
                mobileTelephoneNumber.put(Key.extension, newAddressFields.mobileTelephoneNumberExtension);
                mobileTelephoneNumber.put(Key.localNumber, newAddressFields.mobileTelephoneNumberLocalNumber);
                mobileTelephoneNumber.put(Key.countryCode, newAddressFields.mobileTelephoneNumberCountryCode);
                // Adding child object to faxTelephoneNumber
                faxTelephoneNumber.put(Key.areaCode, "");
                faxTelephoneNumber.put(Key.extension, "");
                faxTelephoneNumber.put(Key.localNumber, "");
                faxTelephoneNumber.put(Key.countryCode, "");
                //Adding child objects to newAddress [homeTelephoneNumber,businessTelephoneNumber,mobileTelephoneNumber,faxTelephoneNumber]
                newAddress.put(Node.homeTelephoneNumber, homeTelephoneNumber);
                newAddress.put(Node.businessTelephoneNumber, businessTelephoneNumber);
                newAddress.put(Node.mobileTelephoneNumber, mobileTelephoneNumber);
                newAddress.put(Node.faxTelephoneNumber, faxTelephoneNumber);
                //Adding all objects from newAddress into BodyRq.
                BodyRq.put(Node.newAddress, newAddress);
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
     * Step: validatePostalAddress check Success message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - ValidatePostalAddress - Success message$")
    public void bosValidatePostalAddress() throws Exception {
        Logger.logStep("BOS - ValidatePostalAddress - Success message");
        Response response = getValidatePostalAddress(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.validatePostalAddress), response);
        // validate schema
        File responseSchema = new File(validatePostalAddress);
        assertStrictJSONSchema(response, responseSchema, API.validatePostalAddress);
    }

    /**
     * Step:validatePostalAddress check ERROR401 Schema
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - ValidatePostalAddress - ERROR401 Schema$")
    public void bosValidatePostalAddressError401Schema() throws Exception {
        Logger.logStep("BOS - ValidatePostalAddress - ERROR401 Schema");
        Response response = getValidatePostalAddress(getBody(ResponseType.ERROR401));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.validatePostalAddress), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(validatePostalAddress401ErrorCode);
        assertStrictJSONSchema(response, errorUnknownSchema, API.validatePostalAddress);
    }

    /**
     * Step:validatePostalAddress check Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - ValidatePostalAddress - Unknown message$")
    public void bosValidatePostalAddressUnknownMessage() throws Exception {
        Logger.logStep("BOS - ValidatePostalAddress - Unknown message");
        Response response = getValidatePostalAddress(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.validatePostalAddress);
    }

}
