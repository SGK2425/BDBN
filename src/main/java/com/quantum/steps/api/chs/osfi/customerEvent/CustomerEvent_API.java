/**
 * Handles Channel Service API's for customerEvent API
 * Created by Param Pandi on 2021-07-03
 */
package com.quantum.steps.api.chs.osfi.customerEvent;
import com.github.javafaker.Faker;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.ChannelServices_Base;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.Locale;

/**
 * Created by Param Pandi on 2021-07-03
 */

public class CustomerEvent_API extends ChannelServices_Base {
    private static ThreadLocal<Boolean> isSecondaryAddressNeeded = ThreadLocal.withInitial(() -> false);

    /**
     * Setting isSecondaryAddressNeeded value
     *
     * throws Exception
     */
    protected static void setIsSecondaryAddressNeeded(boolean Value) throws Exception {
        Logger.logComment(String.format("promptOutcome set to: %s", Value));
        isSecondaryAddressNeeded.set(Value);
    }

    /**
     * Getting isSecondaryAddressNeeded value
     *
     * throws Exception
     */
    public static boolean getIsSecondaryAddressNeeded() throws Exception {
        return isSecondaryAddressNeeded.get();
    }

    /**
     * Class to hold Node names per API call
     */
    public static class Node {
        //updateBMOPartyPrivacyPreferenceRequest
        public static final String updateBMOPartyPrivacyPreferenceRequest = "updateBMOPartyPrivacyPreferenceRequest";
        public static final String preferencesInfo = "preferencesInfo";
        public static final String contactPreferences = "contactPreferences";
        public static final String availability = "availability";
        public static final String number = "number";

        //updateContactPointsRequest
        public static final String updateContactPointsRequest = "updateContactPointsRequest";
        public static final String accountList = "accountList";
        public static final String addressInfo = "addressInfo";
        public static final String emailInfo = "emailInfo";
        public static final String phoneInfo = "emailInfo";
        public static final String requestControl = "emailInfo";

        //updatePartyRequest
        public static final String updatePartyRequest = "updatePartyRequest";
        public static final String lobInfo = "updatePartyRequest";
        //intendedNatureOfBusinessTypeInfo
        public static final String nameInfo = "nameInfo";
        public static final String occupationInfo = "occupationInfo";
        public static final String partyType = "partyType";
        public static final String intendedNatureOfBusinessTypeInfo = "intendedNatureOfBusinessTypeInfo";
    }

    /**
     * Class to hold standard request or response Key's
     */
    public static class Key {
        //contactPreferences-availability
        public static final String afternoon = "afternoon";
        public static final String evening = "evening";
        public static final String morning = "morning";

        //contactPreferences-number
        public static final String areaCode = "areaCode";
        public static final String countryCode = "countryCode";
        public static final String extension = "extension";
        public static final String fullPhoneNumber = "fullPhoneNumber";
        public static final String localNumber = "localNumber";

        //contactPreferences
        public static final String preferred = "preferred";
        public static final String type = "type";

        //updateContactPointsRequest-emailInfo
        public static final String emailAddress = "emailAddress";

        //updateContactPointsRequest-addressInfo
        public static final String addressType = "addressType";
        public static final String addressTypeOcif = "addressTypeOcif";
        public static final String building = "building";
        public static final String city = "city";
        public static final String countryCodeOcif = "countryCodeOcif";
        public static final String deliveryInstallationIdentifier = "deliveryInstallationIdentifier";
        public static final String deliveryInstallationName = "deliveryInstallationName";
        public static final String deliveryInstallationType = "deliveryInstallationType";
        public static final String deliveryMode = "deliveryMode";
        public static final String deliveryModeIdentifier = "deliveryModeIdentifier";
        public static final String floor = "floor";
        public static final String lastVerifiedDate = "lastVerifiedDate";
        public static final String lastVerifiedUser = "lastVerifiedUser";
        public static final String lineOne = "lineOne";
        public static final String lineThree = "lineThree";
        public static final String lineTwo = "lineTwo";
        public static final String postalAreaCode = "postalAreaCode";
        public static final String postalManagementVerificationCode = "postalManagementVerificationCode";
        public static final String postalManagementVerificationCodeOcif = "postalManagementVerificationCodeOcif";
        public static final String provinceStateCode = "provinceStateCode";
        public static final String provinceStateCodeOcif = "provinceStateCodeOcif";
        public static final String streetName = "streetName";
        public static final String streetNumber = "streetNumber";
        public static final String undeliveredReasonType = "undeliveredReasonType";
        public static final String undeliveredReasonTypeOcif = "undeliveredReasonTypeOcif";
        public static final String unitDesignator = "unitDesignator";
        public static final String unitDesignatorOcif = "unitDesignatorOcif";
        public static final String unitNumber = "unitNumber";
        public static final String validIndicator = "validIndicator";
        public static final String phoneNumber = "phoneNumber";
        public static final String phoneType = "phoneType";
        public static final String phoneTypeOcif = "phoneTypeOcif";
        public static final String deleteNonMatchingStatementAddress = "deleteNonMatchingStatementAddress";
        public static final String updateArrangementOnly = "updateArrangementOnly";

        //updateContactPointsRequest-accountList
        public static final String accountHostSystem = "accountHostSystem";
        public static final String accountNumber = "accountNumber";
        public static final String nonMatchingStatementAddress = "nonMatchingStatementAddress";
        //updatePartyRequest-lobInfo
        public static final String intentType = "intentType";
        //updatePartyRequest-nameInfo
        public static final String givenName = "givenName";
        public static final String lastName = "lastName";
        public static final String nameType = "nameType";
        public static final String nameTypeOcif = "nameTypeOcif";
        public static final String title = "title";
        public static final String titleOcif = "titleOcif";
        //updatePartyRequest-occupationInfo
        public static final String businessForSelf = "businessForSelf";
        public static final String employerName = "employerName";
        public static final String employmentStartDate = "employmentStartDate";
        public static final String employmentType = "employmentType";
        public static final String employmentTypeOcif = "employmentTypeOcif";
        public static final String occupationType = "occupationType";
        public static final String occupationTypeOcif = "occupationTypeOcif";
        public static final String ordinalityType = "ordinalityType";
        public static final String partyType = "partyType";

    }

    /**
     * Class to hold contactPreferences values
     */
    public static class contactPreferencesValue {
        //contactPreferences-availability
        public static boolean afternoon = false;
        public static boolean evening = false;
        public static boolean morning = false;

        //contactPreferences-number
        public static String areaCode = "905";
        public static String countryCode = "1";
        public static String extension = "23";
        public static String fullPhoneNumber = "19055295533";
        public static String localNumber = "5295533";
        //contactPreferences
        public static boolean preferred = true;
        public static String type = "businessPhone";
    }

    /**
     * customerEventupdateContactPointsRequest: this method only runs updatePartyRequest node. Address is not part of this method.
     *
     * throws Exception
     */
    private static Response customerEventupdateContactPointsRequest() throws Exception {
        Logger.logAction("CustomerEvent API PUT call started....");
        Response response;
        //getRequestHeader takes boolean as parameter,If api call needs ecif and ocif, set boolean to true.
        RequestSpecification request = getRequestHeader(true);
        //additional headers for CustomerEvent.
        request = additionalHeadersOSFI(request);
        // URL to add CustomerEvent
        String url = String.format("%s%s", URL_Base_Banking_Osft, CustomerEvent.CustomerEventBase);
        Logger.logComment(url);

        // customerEvent Default body
        Logger.logAction("Started getting JSON body");
        JSONObject body = new JSONObject();

        /*Commenting JSON body "updateBMOPartyPrivacyPreferenceRequest" and "updateContactPointsRequest" detailed Description below.
        // To clear OSFI Prompt we don't need to update physical address and preference. updateContactPointsRequestNodes body should be
        // fine to clear OSFI prompts. For real address and preference update we can use updateBMOPartyPrivacyPreferenceRequest and updateContactPointsRequest

        //updateBMOPartyPrivacyPreferenceRequest
        body.put(Node.updateBMOPartyPrivacyPreferenceRequest, updateBMOPartyPrivacyPreferenceRequestNodes());

        //updateContactPointsRequest
        body.put(Node.updateContactPointsRequest, updateContactPointsRequestNodes());
         */

        //updatePartyRequest
        body.put(Node.updatePartyRequest, updatePartyRequestNodes(false));

        Logger.logAction(body.toString());
        Logger.logAction("Ended getting JSON body.. ");
        request.body(body.toString());
        // customerEvent API PUT call Initiated.
        response = sendRequest(request, Method.PUT, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("CustomerEvent API Success");
        } else {
            Logger.logWarning(String.format("Unable to execute Channels CustomerEvent API - %s", statusCode));
        }
        return response;
    }

    /**
     * Invoking customer Event API
     *
     * @return returning Custom Event Response
     * throws Exception
     */
    public static Response customerEventUpdateContactPoint() throws Exception {
        Logger.logAction("customerEventAddressUpdate");
        Response response = customerEventupdateContactPointsRequest();
        Logger.logAction("***** Getting response from customerEventupdateContactPointsRequest...");
        return response;
    }

    /**
     * Verify customerEventupdateContactPointsRequest and returns 200 response
     *
     * throws Exception
     */
    @QAFTestStep
    @Given("Customer Event address update")
    public void test() throws Exception {
        Logger.logAction("BOS - Verify Credential");
        Response response = customerEventUpdateContactPoint();
        Assert.assertEquals(200, response.getStatusCode(), String.format("Customer Event API status is not 200, Returned status is  '%s'", response.statusCode()));
    }

    /**
     * Getting json node from updateBMOPartyPrivacyPreferenceRequestNodes
     *
     * throws Exception
     */
    private static Object updateBMOPartyPrivacyPreferenceRequestNodes() throws Exception {
        Logger.logAction("Getting child nodes of updateBMOPartyPrivacyPreferenceRequestNodes.. ");
        //This method return JSON Object, under nodes of updateBMOPartyPrivacyPreferenceRequest
        //updateBMOPartyPrivacyPreferenceRequest
        //preferencesInfo
        //contactPreferences: [availability,numbers,etc] Three times for businessPhone,homePhone,mobilePhone
        JSONArray contactPreferencesArray = new JSONArray();
        //businessPhone
        contactPreferencesArray.put(genericContactPreferenceRequest("businessPhone"));
        // homePhone
        contactPreferencesArray.put(genericContactPreferenceRequest("homePhone"));
        // mobilePhone
        contactPreferencesArray.put(genericContactPreferenceRequest("mobilePhone"));
        //Adding contactPreferencesArray into contactPreferences
        JSONObject contactPreferences = new JSONObject();
        contactPreferences.put(Node.contactPreferences, contactPreferencesArray);
        //Adding contactPreferences into preferencesInfo
        JSONObject preferencesInfo = new JSONObject();
        preferencesInfo.put(Node.preferencesInfo, contactPreferences);
        Logger.logAction("Completed getting child nodes of updateBMOPartyPrivacyPreferenceRequestNodes..");
        return preferencesInfo;
    }

    /**
     * Getting json node from genericContactPreferenceRequest
     * @Parameter Type is combination of businessPhone,homePhone,mobilePhone- Based on the type value this method will form JSON Object.
     * throws Exception
     */
    private static Object genericContactPreferenceRequest(String type) throws Exception {
        Logger.logAction(" getting child nodes of updateBMOPartyPrivacyPreferenceRequestNodes..");
        Faker AddressInfo = new Faker(new Locale("en-CA"));
        switch (type) {
            case "businessPhone":
                contactPreferencesValue.afternoon = false;
                contactPreferencesValue.evening = false;
                contactPreferencesValue.morning = true;
                contactPreferencesValue.areaCode = "905";
                contactPreferencesValue.countryCode = "1";
                contactPreferencesValue.extension = "23";
                contactPreferencesValue.fullPhoneNumber = AddressInfo.phoneNumber().phoneNumber();
                contactPreferencesValue.localNumber = "5295533";
                contactPreferencesValue.type = "businessPhone";
                break;
            case "homePhone":
                contactPreferencesValue.afternoon = false;
                contactPreferencesValue.evening = false;
                contactPreferencesValue.morning = true;
                contactPreferencesValue.areaCode = "416";
                contactPreferencesValue.countryCode = "1";
                contactPreferencesValue.extension = "456";
                contactPreferencesValue.fullPhoneNumber = AddressInfo.phoneNumber().subscriberNumber();
                contactPreferencesValue.localNumber = "5496014";
                contactPreferencesValue.type = "homePhone";
                break;
            case "mobilePhone":
                contactPreferencesValue.afternoon = false;
                contactPreferencesValue.evening = false;
                contactPreferencesValue.morning = true;
                contactPreferencesValue.areaCode = AddressInfo.phoneNumber().cellPhone().strip();
                contactPreferencesValue.countryCode = "1";
                contactPreferencesValue.extension = AddressInfo.phoneNumber().extension();
                contactPreferencesValue.fullPhoneNumber = AddressInfo.phoneNumber().cellPhone();
                contactPreferencesValue.localNumber = "5298997";
                contactPreferencesValue.type = "mobilePhone";
                break;
        }
        JSONObject availability = new JSONObject();
        availability.put(Key.afternoon, contactPreferencesValue.afternoon);
        availability.put(Key.evening, contactPreferencesValue.evening);
        availability.put(Key.morning, contactPreferencesValue.morning);

        JSONObject number = new JSONObject();
        number.put(Key.areaCode, contactPreferencesValue.areaCode);
        number.put(Key.countryCode, contactPreferencesValue.countryCode);
        number.put(Key.extension, contactPreferencesValue.extension);
        number.put(Key.fullPhoneNumber, contactPreferencesValue.fullPhoneNumber);
        number.put(Key.localNumber, contactPreferencesValue.localNumber);

        JSONObject contactPreferences = new JSONObject();
        contactPreferences.put(Node.availability, availability);
        contactPreferences.put(Node.number, number);
        contactPreferences.put(Key.preferred, contactPreferencesValue.preferred);
        contactPreferences.put(Key.type, contactPreferencesValue.type);

        Logger.logAction("Completed getting child nodes of updateBMOPartyPrivacyPreferenceRequestNodes..");
        return contactPreferences;
    }

    /**
     * Getting json node from updateContactPointsRequestNodes
     *
     * throws Exception
     */

    private static Object updateContactPointsRequestNodes() throws Exception {
        //For updateContactPointsRequestNodes process we need valid account to process.Below method will get latest accountnumber
        String accountNumber = ChannelServices_Base.getAccountNumberFromBankingProfileV1();
        //This method return JSON Object of child object in updateContactPointsRequest
        //accountList
        //addressInfo
        //emailInfo
        //phoneInfo
        //requestControl
        // Holds all child nodes of ContactPointsRequest and return back to main method.
        JSONObject ContactPointsRequestNodes = new JSONObject();

        //accountList
        JSONObject accountListNodes = new JSONObject();
        accountListNodes.put(Key.accountHostSystem, "MECH");
        accountListNodes.put(Key.accountNumber, accountNumber);
        accountListNodes.put(Key.nonMatchingStatementAddress, false);

        //Adding accountListNodes object into JSONArray.
        JSONArray accountListArray = new JSONArray();
        accountListArray.put(accountListNodes);
        //emailInfo
        JSONObject emailInfoNodes = new JSONObject();
        emailInfoNodes.put(Key.emailAddress, "test@gmail.com");

        //addressInfo -Primary and Secondary
        JSONArray addressInfoArray = new JSONArray();
        addressInfoArray.put(addressInfoPrimary());
        //We have a control to skip or add secondary in primary.By default secondary is false.
        if (getIsSecondaryAddressNeeded()) {
            addressInfoArray.put(addressInfoSecondary());
        }
        //requestControl
        JSONObject requestControl = new JSONObject();
        requestControl.put(Key.deleteNonMatchingStatementAddress, false);
        requestControl.put(Key.updateArrangementOnly, false);

        //Adding all child nodes to ContactPointsRequestNodes
        ContactPointsRequestNodes.put(Node.accountList, accountListArray);
        ContactPointsRequestNodes.put(Node.addressInfo, addressInfoArray);
        ContactPointsRequestNodes.put(Node.emailInfo, emailInfoNodes);
        ContactPointsRequestNodes.put(Node.phoneInfo, phoneInfoNodes());
        ContactPointsRequestNodes.put(Node.requestControl, requestControl);

        return ContactPointsRequestNodes;
    }

    /**
     * Getting json node from addressInfoPrimary
     *
     * throws Exception
     */
    private static Object addressInfoPrimary() throws Exception {
        Faker AddressInfo = new Faker(new Locale("en-CA"));
        JSONObject addressInfo = new JSONObject();
        String postalcode = AddressInfo.address().zipCode();
        addressInfo.put(Key.addressType, "100000");
        addressInfo.put(Key.building, "");
        addressInfo.put(Key.city, AddressInfo.address().city());
        addressInfo.put(Key.countryCodeOcif, "CA");
        addressInfo.put(Key.deliveryInstallationIdentifier, "");
        addressInfo.put(Key.deliveryInstallationName, "");
        addressInfo.put(Key.deliveryInstallationType, "");
        addressInfo.put(Key.deliveryMode, "");
        addressInfo.put(Key.deliveryModeIdentifier, "");
        addressInfo.put(Key.floor, "");
        addressInfo.put(Key.postalAreaCode, postalcode);
        addressInfo.put(Key.postalManagementVerificationCodeOcif, "A");
        addressInfo.put(Key.provinceStateCodeOcif, AddressInfo.address().stateAbbr());
        addressInfo.put(Key.streetName, AddressInfo.address().streetName());
        addressInfo.put(Key.streetNumber, AddressInfo.address().streetAddressNumber());
        addressInfo.put(Key.undeliveredReasonType, "");
        addressInfo.put(Key.undeliveredReasonTypeOcif, "Y");
        addressInfo.put(Key.validIndicator, true);
        return addressInfo;
    }

    /**
     * Getting json node from addressInfoSecondary
     *
     * throws Exception
     */
    private static Object addressInfoSecondary() throws Exception {
        Faker AddressInfo = new Faker(new Locale("en-CA"));
        JSONObject addressInfo = new JSONObject();
        addressInfo.put(Key.addressType, "100343");
        addressInfo.put(Key.addressTypeOcif, "");
        addressInfo.put(Key.city, AddressInfo.address().city());
        addressInfo.put(Key.countryCode, "100000");
        addressInfo.put(Key.countryCodeOcif, "CA");
        addressInfo.put(Key.postalAreaCode, AddressInfo.address().zipCode());
        addressInfo.put(Key.provinceStateCodeOcif, AddressInfo.address().stateAbbr());
        addressInfo.put(Key.streetName, AddressInfo.address().streetName());
        addressInfo.put(Key.streetNumber, AddressInfo.address().streetAddressNumber());
        addressInfo.put(Key.undeliveredReasonTypeOcif, "");
        return addressInfo;
    }

    /**
     * Getting json node from phoneInfoNodes
     *
     * throws Exception
     */
    private static Object phoneInfoNodes() throws Exception {
        Faker AddressInfo = new Faker(new Locale("en-CA"));

        //Under PhoneInfo -RPNR
        JSONObject phoneInfoRPNR = new JSONObject();
        phoneInfoRPNR.put(Key.areaCode, "416");
        phoneInfoRPNR.put(Key.countryCode, "1");
        phoneInfoRPNR.put(Key.extension, "345");
        phoneInfoRPNR.put(Key.lastVerifiedDate, "2020-10-01");
        phoneInfoRPNR.put(Key.lastVerifiedUser, "Self Serve");
        phoneInfoRPNR.put(Key.phoneNumber, AddressInfo.phoneNumber().cellPhone());
        phoneInfoRPNR.put(Key.phoneType, "100000");
        phoneInfoRPNR.put(Key.phoneTypeOcif, "RPNR1");
        phoneInfoRPNR.put(Key.validIndicator, "false");

        //Under PhoneInfo -BPNR
        JSONObject phoneInfoBPNR = new JSONObject();
        phoneInfoBPNR.put(Key.areaCode, "416");
        phoneInfoBPNR.put(Key.countryCode, "1");
        phoneInfoBPNR.put(Key.extension, "345");
        phoneInfoBPNR.put(Key.lastVerifiedDate, "2020-10-01");
        phoneInfoBPNR.put(Key.lastVerifiedUser, "Self Serve");
        phoneInfoBPNR.put(Key.phoneNumber, AddressInfo.phoneNumber().phoneNumber());
        phoneInfoBPNR.put(Key.phoneType, "100001");
        phoneInfoBPNR.put(Key.phoneTypeOcif, "BPNR1");
        phoneInfoBPNR.put(Key.validIndicator, "false");

        //Under PhoneInfo -RPNC
        JSONObject phoneInfoRPNC = new JSONObject();
        phoneInfoRPNC.put(Key.areaCode, "546");
        phoneInfoRPNC.put(Key.countryCode, "1");
        phoneInfoRPNC.put(Key.extension, "345");
        phoneInfoRPNC.put(Key.lastVerifiedUser, "Self Serve");
        phoneInfoRPNC.put(Key.phoneNumber, AddressInfo.phoneNumber().subscriberNumber());
        phoneInfoRPNC.put(Key.phoneType, "100004");
        phoneInfoRPNC.put(Key.phoneTypeOcif, "RPNC1");
        phoneInfoRPNC.put(Key.validIndicator, "false");

        JSONArray phoneInfo = new JSONArray();
        phoneInfo.put(phoneInfoRPNR);
        phoneInfo.put(phoneInfoBPNR);
        phoneInfo.put(phoneInfoRPNC);
        return phoneInfo;
    }

    /**
     * Getting json node from phoneInfoNodes
     *     * @Parameter IgnoreNameAndOccupation we can eliminate Name and occupation not to add in JSON object.
     * throws Exception
     */
    private static Object updatePartyRequestNodes(boolean ignoreNameAndOccupation) throws Exception {
        Faker AddressInfo = new Faker(new Locale("en-CA"));
        //Returns Object ,updatePartyRequest of updatepartyrequest nodes.
        JSONObject updatePartyRequest = new JSONObject();

        //intendedNatureOfBusinessTypeInfo-intentType
        JSONObject intentType = new JSONObject();
        intentType.put(Key.intentType, "100007");

        //Converting intentType to Array.
        JSONArray intendedNatureArray = new JSONArray();
        intendedNatureArray.put(intentType);

        //intendedNatureOfBusinessTypeInfo
        JSONObject intendedNatureOfBusinessTypeInfo = new JSONObject();
        intendedNatureOfBusinessTypeInfo.put(Node.intendedNatureOfBusinessTypeInfo, intendedNatureArray);

        //nameinfo
        JSONObject nameinfo = new JSONObject();
        nameinfo.put(Key.givenName, AddressInfo.address().firstName());
        nameinfo.put(Key.lastName, AddressInfo.address().lastName());
        nameinfo.put(Key.lastVerifiedUser, AddressInfo.address().firstName());
        nameinfo.put(Key.nameType, "1");
        nameinfo.put(Key.nameTypeOcif, "LE");
        nameinfo.put(Key.title, "100000");
        nameinfo.put(Key.titleOcif, "MR");

        //occupationInfo
        JSONObject occupationInfo = new JSONObject();
        occupationInfo.put(Key.businessForSelf, "Y");
        occupationInfo.put(Key.employerName, "TCS");
        occupationInfo.put(Key.employmentStartDate, "1978-12-18");
        occupationInfo.put(Key.employmentType, "100000");
        occupationInfo.put(Key.employmentTypeOcif, "00");
        occupationInfo.put(Key.lastVerifiedUser, "Self Serve");
        occupationInfo.put(Key.occupationType, "100255");
        occupationInfo.put(Key.occupationTypeOcif, "5607");
        occupationInfo.put(Key.ordinalityType, "100000");

        //Adding all child nodes to parent and returning object.
        updatePartyRequest.put("lobInfo", intendedNatureOfBusinessTypeInfo);
        if (ignoreNameAndOccupation) {
            updatePartyRequest.put(Node.nameInfo, nameinfo);
            updatePartyRequest.put(Node.occupationInfo, occupationInfo);
        }
        updatePartyRequest.put(Node.partyType, "P");
        return updatePartyRequest;
    }
}
