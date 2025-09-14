package com.quantum.steps.api.chs.profileSetup;

import com.quantum.steps.Logger;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.jodah.failsafe.Failsafe;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerUpdateV2_API_Address extends CustomerUpdateV2_API {

    private static final String ADDRESS = "ADDRESS";

    // address jsonPaths from banking profile response
    public static class Key {

        // keys for create
        protected static String sourceObjectRefContact = "sourceObjectRefContact";
        protected static String sourceObjectRefPartyContactMethod = "sourceObjectRefPartyContactMethod";
        protected static String sourceObjectRefAddress = "sourceObjectRefAddress";
        protected static String addressSourceObj = "addressSourceObj";

        // common keys
        protected static String countryCode = "countryCode";
        protected static String postalAreaCode = "postalAreaCode";
        protected static String streetName = "streetName";
        protected static String streetNumber = "streetNumber";
        protected static String addressInfo = "addressInfo";
        protected static String partyId = "partyId";

        // validate Address keys
        protected static String cityName = "cityName";
        protected static String provStateCode = "provStateCode";
        protected static String amlComplianceCheck = "amlComplianceCheck";
        protected static String mailableAddressCheck = "mailableAddressCheck";
        protected static String addressCC = "addressCC";
        protected static String deliveryMode = "deliveryMode";
        protected static String deliveryModeIdentifier = "deliveryModeIdentifier";
        protected static String validIndicator = "validIndicator";

        // spreadsheet info
        protected static String city = "city";
        protected static String province = "province";
        protected static String addressType = "addressType";
        protected static String startDate = "startDate";
        protected static String provinceStateCode = "provinceStateCode";
        protected static String poBox = "poBox";
        protected static String poBoxNumber = "poBoxNumber";
        protected static String unitNumber = "unitNumber";
        protected static String unitDesignator = "unitDesignator";


        //validation result path
        protected static String validationResultReplyCode = "addressCC.mailableCheckResult.replyCode";
        protected static String validationResultAddress = "addressCC.postalAddressCC";

    }

    /**
     * build json payload and action required for address update/delete/create
     *
     * @param addressInfo
     * @param userAddressSheetInfo
     * @param addressInfoInstance
     * @param actIndex
     * @return
     * @throws Exception
     */
    public static HashMap<String, JSONObject> addressBodyFactory(List<HashMap> addressInfo, HashMap<String, String> userAddressSheetInfo,
                                                                 JSONObject addressInfoInstance, int actIndex) throws Exception {

        HashMap<String, JSONObject> addressObject = new HashMap();
        // used for addressValidation
        HashMap<String, String> userAddressInfo = new HashMap<>();

        // get response addressInfo based on addressType - if present
        String addressTypeFromData = CustomerUpdateV2_API_Address.Key.addressType + actIndex;

        if (userAddressSheetInfo.containsKey(addressTypeFromData) && !(userAddressSheetInfo.get(addressTypeFromData) == null)) {
            List<HashMap> addressToBeUpdated = addressInfo.stream()
                    .filter(email -> email.get(CustomerUpdateV2_API_Address.Key.addressType).equals(userAddressSheetInfo.get(addressTypeFromData)))
                    .collect(Collectors.toList());

            String action = Key_CustomerUpdate.action + actIndex;
            if (userAddressSheetInfo.containsKey(action)) {
                String actionValue = userAddressSheetInfo.get(action);
                switch (actionValue.toUpperCase()) {
                    case "UPDATE" -> {
                        // try to adjust address based on validateAddress -  Canada Post call
                        JSONObject validateAddressBody = getBody(userAddressSheetInfo, actIndex);
                        Response response = getValidatedAddress(validateAddressBody);
                        if (response.getStatusCode() == 200) {
                            userAddressInfo = verifyAndAdjustUserData(response, userAddressSheetInfo, actIndex);
                        } else {
                            userAddressInfo = userAddressSheetInfo;
                        }
                        if (addressToBeUpdated.size() > 0) {
                            //update
                            addressToBeUpdated.get(0).put(Key.city, userAddressInfo.get(Key.city + actIndex));
                            addressToBeUpdated.get(0).put(Key.countryCode, getCountryCode(userAddressInfo.get(Key.countryCode + actIndex)));
                            addressToBeUpdated.get(0).put(Key.streetName, userAddressInfo.get(Key.streetName + actIndex));
                            addressToBeUpdated.get(0).put(Key.streetNumber, userAddressInfo.get(Key.streetNumber + actIndex));
                            addressToBeUpdated.get(0).put(Key.postalAreaCode, userAddressInfo.get(Key.postalAreaCode + actIndex));
                            addressToBeUpdated.get(0).put(Key.addressType, userAddressInfo.get(Key.addressType + actIndex));
                            addressToBeUpdated.get(0).put(Key.deliveryMode, userAddressInfo.get(Key.poBox + actIndex) == null ? "" : userAddressInfo.get(Key.poBox + actIndex));
                            addressToBeUpdated.get(0).put(Key.deliveryModeIdentifier, userAddressInfo.get(Key.poBoxNumber + actIndex) == null ? "" : userAddressInfo.get(Key.poBoxNumber + actIndex));
                            addressToBeUpdated.get(0).put(Key.unitNumber, userAddressInfo.get(Key.unitNumber + actIndex) == null ? "" : userAddressInfo.get(Key.unitNumber + actIndex));
                            addressToBeUpdated.get(0).put(Key.unitDesignator, userAddressInfo.get(Key.unitDesignator + actIndex) == null ? "" : userAddressInfo.get(Key.unitDesignator + actIndex));
                            addressToBeUpdated.get(0).put(Key.validIndicator, "Y");

                            addressInfoInstance.put(Key.addressInfo, addressToBeUpdated);
                            addressObject.put(Key_CustomerUpdate.actionUpdate.toUpperCase() +
                                    "|" + ADDRESS +
                                    "|" + userAddressInfo.get(Key.addressType + actIndex), addressInfoInstance);
                        } else {
                            //create
                            addressToBeUpdated = new ArrayList<>();
                            HashMap<String, List> addressSourceObj = new HashMap();
                            HashMap addressToBeCreated = new HashMap();
                            // data spreadsheet
                            addressToBeCreated.put(Key.city, userAddressInfo.get(Key.city + actIndex));
                            addressToBeCreated.put(Key.countryCode, getCountryCode(userAddressInfo.get(Key.countryCode + actIndex)));
                            addressToBeCreated.put(Key.streetName, userAddressInfo.get(Key.streetName + actIndex));
                            addressToBeCreated.put(Key.streetNumber, userAddressInfo.get(Key.streetNumber + actIndex));
                            addressToBeCreated.put(Key.postalAreaCode, userAddressInfo.get(Key.postalAreaCode + actIndex));
                            addressToBeCreated.put(Key.addressType, userAddressInfo.get(Key.addressType + actIndex));
                            addressToBeCreated.put(Key.deliveryMode, userAddressInfo.get(Key.poBox + actIndex) == null ? "" : userAddressInfo.get(Key.poBox + actIndex));
                            addressToBeCreated.put(Key.deliveryModeIdentifier, userAddressInfo.get(Key.poBoxNumber + actIndex) == null ? "" : userAddressInfo.get(Key.poBoxNumber + actIndex));
                            addressToBeCreated.put(Key.unitNumber, userAddressInfo.get(Key.unitNumber + actIndex) == null ? "" : userAddressInfo.get(Key.unitNumber + actIndex));
                            addressToBeCreated.put(Key.unitDesignator, userAddressInfo.get(Key.unitDesignator + actIndex) == null ? "" : userAddressInfo.get(Key.unitDesignator + actIndex));

                            addressToBeCreated.put(Key.validIndicator, "Y");


                            // addressSourceObj for create - empty
                            addressSourceObj.put(Key.sourceObjectRefContact, new ArrayList());
                            addressSourceObj.put(Key.sourceObjectRefPartyContactMethod, new ArrayList());
                            addressSourceObj.put(Key.sourceObjectRefAddress, new ArrayList());
                            addressToBeCreated.put(Key.addressSourceObj, addressSourceObj);

                            addressToBeUpdated.add(addressToBeCreated);

                            // assemble final address object
                            addressInfoInstance.put(Key.addressInfo, addressToBeUpdated);
                            addressObject.put(Key_CustomerUpdate.actionCreate.toUpperCase() +
                                    "|" + ADDRESS +
                                    "|" + userAddressInfo.get(Key.addressType + actIndex), addressInfoInstance);
                        }
                    }
                    case "DELETE" -> {
                        if (addressToBeUpdated.size() > 0) {
                            addressToBeUpdated.get(0).put(CustomerUpdateV2_API_Email.Key.endDate, getCurrentLocalDateTimeStamp());
                            addressToBeUpdated.get(0).remove(Key.startDate);
                            addressInfoInstance.put(Key.addressInfo, addressToBeUpdated);
                            addressInfoInstance.put(Key.partyId, addressInfoInstance.get(Key_CustomerUpdate.ecifId));
                            addressObject.put(Key_CustomerUpdate.actionDelete.toUpperCase() +
                                    "|" + ADDRESS +
                                    "|" + userAddressInfo.get(Key.addressType + actIndex), addressInfoInstance);
                        } else {
                            addressObject.put(NOACTION, new JSONObject());
                        }
                    }
                    default -> addressObject.put(NOACTION, new JSONObject());
                }
            } else {
                addressObject.put(NOACTION, new JSONObject());
            }
        } else {
            addressObject.put(NOACTION, new JSONObject());
        }
        return addressObject;
    }

    private static JSONObject getBody(HashMap<String, String> userAddressInfo, int i) {
        JSONObject body = new JSONObject();

        String city = userAddressInfo.containsKey(Key.city + i) ? userAddressInfo.get(Key.city + i) : "";
        String countryCode = userAddressInfo.containsKey(Key.countryCode + i) ? userAddressInfo.get(Key.countryCode + i) : "";
        String province = userAddressInfo.containsKey(Key.province + i) ? userAddressInfo.get(Key.province + i) : "";
        String streetName = userAddressInfo.containsKey(Key.streetName + i) ? userAddressInfo.get(Key.streetName + i) : "";
        String streetNumber = userAddressInfo.containsKey(Key.streetNumber + i) ? userAddressInfo.get(Key.streetNumber + i) : "";
        String postalAreaCode = userAddressInfo.containsKey(Key.postalAreaCode + i) ? userAddressInfo.get(Key.postalAreaCode + i) : "";


        HashMap<String, String> address = new HashMap<>();
        address.put(Key.cityName, city);
        address.put(Key.countryCode, countryCode);
        address.put(Key.provStateCode, province);
        address.put(Key.streetName, streetName);
        address.put(Key.streetNumber, streetNumber);
        address.put(Key.postalAreaCode, postalAreaCode);

        body.put(Key.addressCC, address);
        body.put(Key.amlComplianceCheck, true);
        body.put(Key.mailableAddressCheck, true);

        return body;
    }

    private static Response getValidatedAddress(JSONObject body) throws Exception {
        Response response;
        RequestSpecification request = getCustomerConnectAPIRequestHeader();
        request.body(body.toString());
        String validateAddressURL = String.format("%s%s", URL_Base_Channels, CustomerUpdateV2_API.validateAddress);

        // get validated Address with retries
        response = Failsafe.with(COMMON_RETRY_POLICY)
                .onSuccess(result -> Logger.logComment("getValidatedAddress Api Success call"))
                .onFailure(result -> Logger.logWarning("getValidatedAddress Api Error call"))
                .get(() ->sendRequest(request, Method.POST, validateAddressURL));

        return response;
    }

    private static String getCountryCode(String countryCode) throws Exception {
        String code;
        switch (countryCode) {
            case "US", "USA" -> {
                code = "100001";
            }
            default -> code = "100000";
        }
        return code;
    }

    private static HashMap<String, String> verifyAndAdjustUserData(Response response, HashMap<String, String> userAddressInfo, int actIndex) throws Exception {

        HashMap<String, String> userAddressInfoUpdated = new HashMap<>();

        String replyCode = response.getBody().jsonPath().getString(Key.validationResultReplyCode);


        switch (replyCode) {
            case "1002" -> {
                JSONObject addressResult = response.getBody().jsonPath().getJsonObject(Key.validationResultAddress);
                Logger.logComment("Address is being adjusted based on validationAddress response : ");
                userAddressInfo.put(Key.streetNumber + actIndex, (String) addressResult.get(Key.streetNumber));
                userAddressInfo.put(Key.streetName + actIndex, (String) addressResult.get(Key.streetName));
                userAddressInfo.put(Key.province + actIndex, (String) addressResult.get(Key.provinceStateCode));
                userAddressInfo.put(Key.city + actIndex, (String) addressResult.get(Key.cityName));
                userAddressInfo.put(Key.postalAreaCode + actIndex, (String) addressResult.get(Key.postalAreaCode));
                userAddressInfo.put(Key.countryCode + actIndex, (String) addressResult.get(Key.countryCode));
            }
            default -> userAddressInfoUpdated = userAddressInfo;
        }
        return userAddressInfoUpdated;
    }

}
