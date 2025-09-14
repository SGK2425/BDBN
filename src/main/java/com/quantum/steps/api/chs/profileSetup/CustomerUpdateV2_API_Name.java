package com.quantum.steps.api.chs.profileSetup;

import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerUpdateV2_API_Name extends CustomerUpdateV2_API {

    private static final String NAME = "NAME";

    // phone jsonPaths from banking profile response
    public static class Key {
        protected static String partyType = "partyType";
        protected static String partyId = "partyId";
        protected static String startDate = "startDate";
        protected static String endDate = "endDate";
        protected static String givenName = "givenName";
        protected static String middleName = "middleName";
        protected static String lastName = "lastName";

        // phone jsonPaths from banking profile response
        protected static String sourceObjectRef = "sourceObjectRef";
        protected static String nameInfo = "nameInfo";

        // phone jsonPaths from user data setup
        public static final String firstName = "firstName";
        public static final String nameType = "nameType";
        public static final String lastVerifiedDate = "lastVerifiedDate";
        public static final String lastVerifiedUser = "lastVerifiedUser";

    }


    public static HashMap<String, JSONObject> nameBodyFactory(List<HashMap> nameInfo, HashMap<String, String> userNameInfo, JSONObject nameInfoInstance, int actIndex) throws Exception {

        HashMap<String, JSONObject> nameObject = new HashMap();

        // get response nameInfo based on nameType - if present
        String nameTypeFromData = Key.nameType + actIndex;
        List<HashMap> nameToBeUpdated = nameInfo.stream()
                .filter(name -> name.get(Key.nameType).equals(userNameInfo.get(nameTypeFromData)))
                .collect(Collectors.toList());

        String action = Key_CustomerUpdate.action + actIndex;
        if (userNameInfo.containsKey(action)) {
            String actionValue = userNameInfo.get(action);
            switch (actionValue.toUpperCase()) {
                case "UPDATE" -> {
                    if (nameToBeUpdated.size() > 0) {
                        //update
                        nameToBeUpdated.get(0).put(Key.givenName, userNameInfo.get(Key.firstName + actIndex));
                        nameToBeUpdated.get(0).put(Key.middleName, userNameInfo.get(Key.middleName + actIndex));
                        nameToBeUpdated.get(0).put(Key.lastName, userNameInfo.get(Key.lastName + actIndex));
                        nameToBeUpdated.get(0).put(Key.nameType, userNameInfo.get(Key.nameType + actIndex));
                        nameInfoInstance.put(Key.nameInfo, nameToBeUpdated);
                        nameObject.put(Key_CustomerUpdate.actionUpdate.toUpperCase() +
                                "|" + NAME +
                                "|" + userNameInfo.get(Key.nameType + actIndex), nameInfoInstance);
                    } else {
                        //create
                        nameToBeUpdated = new ArrayList<>();
                        HashMap<String, List> objectRef = new HashMap();
                        HashMap nameToBeCreated = new HashMap();
                        // data spreadsheet
                        nameToBeCreated.put(Key.givenName, userNameInfo.get(Key.firstName + actIndex));
                        nameToBeCreated.put(Key.middleName, userNameInfo.get(Key.middleName + actIndex));
                        nameToBeCreated.put(Key.lastName, userNameInfo.get(Key.lastName + actIndex));
                        nameToBeCreated.put(Key.nameType, userNameInfo.get(Key.nameType + actIndex));
                        nameToBeCreated.put(Key.lastVerifiedDate, getCurrentLocalDateTimeStamp());
                        nameToBeCreated.put(Key.lastVerifiedUser, "SELF SERVE");

                        // nameSourceObj for create - empty
                        nameToBeCreated.put(Key.sourceObjectRef, new ArrayList<>());
                        nameToBeUpdated.add(nameToBeCreated);

                        // assemble final name object
                        nameInfoInstance.put(Key.nameInfo, nameToBeUpdated);
                        nameInfoInstance.put(Key_CustomerUpdate.ecifId, nameInfoInstance.get(Key_CustomerUpdate.ecifId));
                        nameInfoInstance.put(Key.partyType, "P");

                        nameObject.put(Key_CustomerUpdate.actionCreate.toUpperCase() +
                                "|" + NAME +
                                "|" + userNameInfo.get(Key.nameType + actIndex), nameInfoInstance);
                    }
                }
                case "DELETE" -> {
                    if (nameToBeUpdated.size() > 0) {
                        nameToBeUpdated.get(0).put(Key.endDate, getCurrentLocalDateTimeStamp());
                        nameToBeUpdated.get(0).remove(Key.startDate);
                        nameToBeUpdated.get(0).remove(Key.givenName, userNameInfo.get(Key.firstName + actIndex));
                        nameToBeUpdated.get(0).remove(Key.middleName, userNameInfo.get(Key.middleName + actIndex));
                        nameToBeUpdated.get(0).remove(Key.lastName, userNameInfo.get(Key.lastName + actIndex));
                        nameToBeUpdated.get(0).remove(Key.nameType, userNameInfo.get(Key.nameType + actIndex));
                        nameInfoInstance.put(Key.nameInfo, nameToBeUpdated);
                        nameInfoInstance.put(Key.partyId, nameInfoInstance.get(Key_CustomerUpdate.ecifId));
                        nameObject.put(Key_CustomerUpdate.actionDelete.toUpperCase() +
                                "|" + NAME +
                                "|" + userNameInfo.get(Key.nameType + actIndex), nameInfoInstance);
                    } else {
                        nameObject.put(NOACTION, new JSONObject());
                    }
                }
                default -> nameObject.put(NOACTION, new JSONObject());
            }
        } else {
            nameObject.put(NOACTION, new JSONObject());
        }
        return nameObject;
    }

}
