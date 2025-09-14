package com.quantum.steps.api.chs.profileSetup;

import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerUpdateV2_API_Occupation extends CustomerUpdateV2_API{
    private static final String OCCUPATION = "OCCUPATION";

    // occupation jsonPaths from banking profile response
    public static class Key {
        protected static final String partyType = "partyType";
        protected static final String partyId = "partyId";
        protected static final String startDate = "startDate";
        protected static final String endDate = "endDate";
        protected static final String businessForSelf = "businessForSelf";
        protected static final String employmentType = "employmentType";
        protected static final String occupationType = "occupationType";
        protected static final String ordinalityType = "ordinalityType";
        protected static final String occupationDescription = "occupationDescription";

        // occupation jsonPaths from banking profile response
        protected static final String sourceObjectRef = "sourceObjectRef";
        protected static final String occupationInfo = "occupationInfo";

        // occupation jsonPaths from user data setup
        public static final String lastVerifiedDate = "lastVerifiedDate";
        public static final String lastVerifiedUser = "lastVerifiedUser";

    }


    public static HashMap<String, JSONObject> occupationBodyFactory(List<HashMap> occupationInfo, HashMap<String, String> userOccupationInfo, JSONObject occupationInfoInstance, int actIndex) throws Exception {

        HashMap<String, JSONObject> occupationObject = new HashMap();

        // get response occupationInfo based on occupationType - if present
        String occupationTypeFromData = Key.occupationType + actIndex;
        List<HashMap> occupationToBeUpdated = occupationInfo.stream()
                .filter(occupation -> occupation.get(Key.occupationType).equals(userOccupationInfo.get(occupationTypeFromData)))
                .collect(Collectors.toList());

        String action = Key_CustomerUpdate.action + actIndex;
        if (userOccupationInfo.containsKey(action)) {
            String actionValue = userOccupationInfo.get(action);
            switch (actionValue.toUpperCase()) {
                case "UPDATE" -> {
                    if (occupationToBeUpdated.size() > 0) {
                        //update
                        occupationToBeUpdated.get(0).put(Key.businessForSelf, userOccupationInfo.get(Key.businessForSelf + actIndex));
                        occupationToBeUpdated.get(0).put(Key.employmentType, userOccupationInfo.get(Key.employmentType + actIndex));
                        occupationToBeUpdated.get(0).put(Key.occupationType, userOccupationInfo.get(Key.occupationType + actIndex));
                        occupationToBeUpdated.get(0).put(Key.occupationDescription, userOccupationInfo.get(Key.occupationDescription + actIndex));
                        occupationInfoInstance.put(Key.occupationInfo, occupationToBeUpdated);
                        occupationObject.put(Key_CustomerUpdate.actionUpdate.toUpperCase() +
                                "|" + OCCUPATION +
                                "|" + userOccupationInfo.get(Key.occupationType + actIndex), occupationInfoInstance);
                    } else {
                        //create
                        occupationToBeUpdated = new ArrayList<>();
                        HashMap<String, List> objectRef = new HashMap();
                        HashMap occupationToBeCreated = new HashMap();
                        // data spreadsheet
                        occupationToBeCreated.put(Key.businessForSelf, userOccupationInfo.get(Key.businessForSelf + actIndex));
                        occupationToBeCreated.put(Key.employmentType, userOccupationInfo.get(Key.employmentType + actIndex));
                        occupationToBeCreated.put(Key.occupationType, userOccupationInfo.get(Key.occupationType + actIndex));
                        occupationToBeCreated.put(Key.occupationDescription, userOccupationInfo.get(Key.occupationDescription + actIndex));
                        occupationToBeCreated.put(Key.ordinalityType, userOccupationInfo.get(Key.ordinalityType + actIndex));
                        occupationToBeCreated.put(Key.lastVerifiedDate, getCurrentLocalDateTimeStamp());
                        occupationToBeCreated.put(Key.lastVerifiedUser, "SELF SERVE");

                        // nameSourceObj for create - empty
                        occupationToBeCreated.put(Key.sourceObjectRef, new ArrayList<>());
                        occupationToBeUpdated.add(occupationToBeCreated);

                        // assemble final name object
                        occupationInfoInstance.put(Key.occupationInfo, occupationToBeUpdated);
                        occupationInfoInstance.put(Key_CustomerUpdate.ecifId, occupationInfoInstance.get(Key_CustomerUpdate.ecifId));
                        occupationInfoInstance.put(Key.partyType, "P");

                        occupationObject.put(Key_CustomerUpdate.actionCreate.toUpperCase() +
                                "|" + OCCUPATION +
                                "|" + userOccupationInfo.get(Key.occupationType + actIndex), occupationInfoInstance);
                    }
                }
                case "DELETE" -> {
                    // force delete occupation when delete action is present based only on ordiinalityType which is 100000
                    occupationToBeUpdated = occupationInfo.stream()
                            .filter(occupation -> occupation.get(Key.ordinalityType).equals("100000"))
                            .collect(Collectors.toList());
                    if (occupationToBeUpdated.size() > 0) {
                        occupationToBeUpdated.get(0).put(Key.endDate, getCurrentLocalDateTimeStamp());
                        occupationToBeUpdated.get(0).remove(Key.startDate);
                        occupationToBeUpdated.get(0).remove(Key.businessForSelf, userOccupationInfo.get(Key.businessForSelf + actIndex));
                        occupationToBeUpdated.get(0).remove(Key.employmentType, userOccupationInfo.get(Key.employmentType + actIndex));
                        occupationInfoInstance.put(Key.occupationInfo, occupationToBeUpdated);
                        occupationInfoInstance.put(Key.partyId, occupationInfoInstance.get(Key_CustomerUpdate.ecifId));
                        occupationObject.put(Key_CustomerUpdate.actionDelete.toUpperCase() +
                                "|" + OCCUPATION +
                                "|" + userOccupationInfo.get(Key.occupationType + actIndex), occupationInfoInstance);
                    } else {
                        occupationObject.put(NOACTION, new JSONObject());
                    }
                }
                default -> occupationObject.put(NOACTION, new JSONObject());
            }
        } else {
            occupationObject.put(NOACTION, new JSONObject());
        }
        return occupationObject;
    }
}
