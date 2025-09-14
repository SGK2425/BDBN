package com.quantum.steps.api.chs.profileSetup;

import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerUpdateV2_API_Email extends CustomerUpdateV2_API {

    private static final String EMAIL = "EMAIL";

    // email jsonPaths from banking profile response
    public static class Key {
        protected static String ecifId = "ecifId";
        protected static String partyType = "partyType";
        protected static String partyId = "partyId";
        protected static String startDate = "startDate";
        protected static String endDate = "endDate";
        protected static String sourceObjectRefContact = "sourceObjectRefContact";
        protected static String sourceObjectRefEmail = "sourceObjectRefEmail";
        protected static String sourceObjectRefPartyContactMethod = "sourceObjectRefPartyContactMethod";
        protected static String emailSourceObj = "emailSourceObj";

        // phone jsonPaths from banking profile response
        protected static String emailSourceObjPath = "retrievePartyResponse.emailInfo.emailSourceObj";
        protected static String emailInfoPath = "retrievePartyResponse.emailInfo";
        protected static String emailInfo = "emailInfo";

        // phone jsonPaths from user data setup
        public static final String userEmailInfoPath = "emailInfo";

        // phone jsonPaths from user data setup
        public static final String emailType = "emailType";
        public static final String emailAddress = "emailAddress";
    }


    /**
     * build json payload and action required for email update/delete/create
     *
     * @param emailInfo
     * @param userEmailInfo
     * @param emailInfoInstance
     * @param actIndex
     * @return
     * @throws Exception
     */
    public static HashMap<String, JSONObject> emailBodyFactory(List<HashMap> emailInfo, HashMap<String, String> userEmailInfo, JSONObject emailInfoInstance, int actIndex) throws Exception {

        HashMap<String, JSONObject> emailObject = new HashMap();

        // get response phoneInfo based on phoneType - if present
        String emailTypeFromData = Key.emailType + actIndex;
        if (userEmailInfo.containsKey(emailTypeFromData) && !(userEmailInfo.get(emailTypeFromData) == null)) {
            List<HashMap> emailToBeUpdated = emailInfo.stream()
                    .filter(email -> email.get(Key.emailType).equals(userEmailInfo.get(emailTypeFromData)))
                    .collect(Collectors.toList());

            String action = Key_CustomerUpdate.action + actIndex;
            if (userEmailInfo.containsKey(action)) {
                String actionValue = userEmailInfo.get(action);
                switch (actionValue.toUpperCase()) {
                    case "UPDATE" -> {
                        if (emailToBeUpdated.size() > 0) {
                            //update
                            emailToBeUpdated.get(0).put(Key.emailAddress, userEmailInfo.get(Key.emailAddress + actIndex));
                            emailToBeUpdated.get(0).put(Key.emailType, userEmailInfo.get(Key.emailType + actIndex));
                            emailInfoInstance.put(Key.emailInfo, emailToBeUpdated);
                            emailObject.put(Key_CustomerUpdate.actionUpdate.toUpperCase() +
                                    "|" + EMAIL +
                                    "|" + userEmailInfo.get(Key.emailType + actIndex), emailInfoInstance);
                        } else {
                            //create
                            emailToBeUpdated = new ArrayList<>();
                            HashMap<String, List> emailSourceObj = new HashMap();
                            HashMap emailToBeCreated = new HashMap();
                            // data spreadsheet
                            emailToBeCreated.put(Key.emailAddress, userEmailInfo.get(Key.emailAddress + actIndex));
                            emailToBeCreated.put(Key.emailType, userEmailInfo.get(Key.emailType + actIndex));

                            // emailSourceObj for create - empty
                            emailSourceObj.put(Key.sourceObjectRefContact, new ArrayList());
                            emailSourceObj.put(Key.sourceObjectRefPartyContactMethod, new ArrayList());
                            emailSourceObj.put(Key.sourceObjectRefEmail, new ArrayList());
                            emailToBeCreated.put(Key.emailSourceObj, emailSourceObj);

                            emailToBeUpdated.add(emailToBeCreated);

                            // assemble final email object
                            emailInfoInstance.put(Key.emailInfo, emailToBeUpdated);
                            emailObject.put(Key_CustomerUpdate.actionCreate.toUpperCase() +
                                    "|" + EMAIL +
                                    "|" + userEmailInfo.get(Key.emailType + actIndex), emailInfoInstance);
                        }
                    }
                    case "DELETE" -> {
                        if (emailToBeUpdated.size() > 0) {
                            emailToBeUpdated.get(0).put(Key.endDate, getCurrentLocalDateTimeStamp());
                            emailToBeUpdated.get(0).remove(Key.startDate);
                            emailToBeUpdated.get(0).remove(Key.emailAddress);
                            emailInfoInstance.put(Key.emailInfo, emailToBeUpdated);
                            emailInfoInstance.put(Key.partyId, emailInfoInstance.get(Key.ecifId));
                            emailInfoInstance.remove(Key.ecifId);
                            emailObject.put(Key_CustomerUpdate.actionDelete.toUpperCase() +
                                    "|" + EMAIL +
                                    "|" + userEmailInfo.get(Key.emailType + actIndex), emailInfoInstance);
                        } else {
                            emailObject.put(NOACTION, new JSONObject());
                        }
                    }
                    default -> emailObject.put(NOACTION, new JSONObject());
                }
            } else {
                emailObject.put(NOACTION, new JSONObject());
            }
        } else {
            emailObject.put(NOACTION, new JSONObject());
        }
        return emailObject;
    }

}
