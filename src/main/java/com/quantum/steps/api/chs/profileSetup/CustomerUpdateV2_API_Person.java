package com.quantum.steps.api.chs.profileSetup;

import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerUpdateV2_API_Person extends CustomerUpdateV2_API {

    protected static final String PERSONAL = "PERSONAL";
    protected static final String LIFECYCLESTATUSVALUE = "100000";

    // jsonPaths from banking profile response
    public static class Key {
        protected static String partyId = "partyId";
        protected static String endDate = "endDate";

        // person jsonPaths from banking profile response
        protected static String personInfo = "personInfo";

        // person jsonPaths from user data setup
        public static final String birthDate = "birthDate";
        public static final String lifeCycleStatusType = "lifeCycleStatusType";
        public static final String deceasedIndicator = "deceasedIndicator";
        public static final String nextValidationDate = "nextValidationDate";
        public static final String primaryCitizenship = "primaryCitizenship";
        public static final String residency = "residency";
        public static final String validationDate = "validationDate";
        public static final String countryResidenceType = "countryResidenceType";
        public static final String provinceResidenceType = "provinceResidenceType";
        public static final String sinceDate = "sinceDate";
        public static final String largeCashTransactionIndicator = "largeCashTransactionIndicator";
        public static final String largeCashTransactionUpdatedDate = "largeCashTransactionUpdatedDate";
        public static final String incomeStabilityType = "incomeStabilityType";
        public static final String gender = "gender";
    }


    public static HashMap<String, JSONObject> personBodyFactory(List<HashMap> personalInfo, HashMap<String, String> userPersonalInfo, JSONObject personalInfoInstance, int actIndex) throws Exception {

        HashMap<String, JSONObject> personObject = new HashMap();

        // get response personInfo based on LIFECYCLESTATUSVALUE
        String personalTypeFromData = Key.lifeCycleStatusType + actIndex;
        List<HashMap> personToBeUpdated = personalInfo.stream()
                .filter(email -> email.get(Key.lifeCycleStatusType).equals(LIFECYCLESTATUSVALUE))
                .collect(Collectors.toList());

        String action = Key_CustomerUpdate.action + actIndex;
        if (userPersonalInfo.containsKey(action)) {
            String actionValue = userPersonalInfo.get(action);
            switch (actionValue.toUpperCase()) {
                case "UPDATE" -> {
                    if (personToBeUpdated.size() > 0) {
                        //update
                        personToBeUpdated.get(0).put(Key.birthDate, userPersonalInfo.get(Key.birthDate + actIndex));
                        personToBeUpdated.get(0).put(Key.primaryCitizenship, userPersonalInfo.get(Key.primaryCitizenship + actIndex));
                        personToBeUpdated.get(0).put(Key.gender, userPersonalInfo.get(Key.gender + actIndex));
                        personalInfoInstance.put(Key.personInfo, personToBeUpdated.get(0));
                        personObject.put(Key_CustomerUpdate.actionUpdate.toUpperCase() +
                                "|" + PERSONAL +
                                "|" + userPersonalInfo.get(Key.birthDate + actIndex), personalInfoInstance);
                    } else {
                        //create
                        /* this will never be invoked since delete is not possible.
                         Leave it here in case that delete will be activated*/
                        personToBeUpdated = new ArrayList<>();
                        HashMap personToBeCreated = new HashMap();
                        // data spreadsheet
                        personToBeCreated.put(Key.birthDate, userPersonalInfo.get(Key.birthDate + actIndex));
                        personToBeCreated.put(Key.lifeCycleStatusType, LIFECYCLESTATUSVALUE);
                        personToBeCreated.put(Key.deceasedIndicator, "N");
                        personToBeCreated.put(Key.nextValidationDate, getCurrentLocalDateTimeStampWitDaysOffset(365));
                        personToBeCreated.put(Key.primaryCitizenship, userPersonalInfo.get(Key.primaryCitizenship + actIndex));
                        personToBeCreated.put(Key.residency, "100002");
                        personToBeCreated.put(Key.countryResidenceType, "100000");
                        personToBeCreated.put(Key.validationDate, getCurrentLocalDateTimeStamp());
                        personToBeCreated.put(Key.provinceResidenceType, "108");
                        personToBeCreated.put(Key.sinceDate, getCurrentLocalDateTimeStamp());
                        personToBeCreated.put(Key.largeCashTransactionIndicator, "N");
                        personToBeCreated.put(Key.largeCashTransactionUpdatedDate, getCurrentLocalDateTimeStamp());
                        personToBeCreated.put(Key.incomeStabilityType, "100000");
                        personToBeCreated.put(Key.gender, userPersonalInfo.get(Key.gender + actIndex));

                        personToBeUpdated.add(personToBeCreated);

                        // assemble final person object
                        personalInfoInstance.put(Key.personInfo, personToBeUpdated);
                        personObject.put(Key_CustomerUpdate.actionCreate.toUpperCase() +
                                "|" + PERSONAL +
                                "|" + userPersonalInfo.get(Key.birthDate + actIndex), personalInfoInstance);
                    }
                }
                 /*used NODELETE to disable delete functionality
                 leave this code here just in case that delete will be ever used.
                 same delete logic like other parties was assembled here.
                 It needs to be turned on if it is the case*/
                case "NODELETE" -> {
                    if (personToBeUpdated.size() > 0) {
                        JSONObject personToBeDeleted = new JSONObject();
                        personToBeDeleted.put(Key.endDate, getCurrentLocalDateTimeStamp());
                        personalInfoInstance.put(Key.personInfo, personToBeDeleted);
                        personalInfoInstance.put(Key.partyId, personalInfoInstance.get(Key_CustomerUpdate.ecifId));
                        personalInfoInstance.remove(Key_CustomerUpdate.ecifId);
                        personObject.put(Key_CustomerUpdate.actionDelete.toUpperCase() +
                                "|" + PERSONAL +
                                "|" + userPersonalInfo.get(Key.birthDate + actIndex), personalInfoInstance);
                    } else {
                        personObject.put(NOACTION, new JSONObject());
                    }
                }
                default -> personObject.put(NOACTION, new JSONObject());
            }
        } else {
            personObject.put(NOACTION, new JSONObject());
        }
        return personObject;
    }
}
