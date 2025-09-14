/**
 * Handles Channel Service API's for EMT - Recipients. List / Add / Update / Delete
 * Created By - Roland Castelino - 3 March 2020
 */

package com.quantum.steps.api.chs.emt.recipient;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.api.chs.emt.profile.CHS_Profile;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.*;

public class CHS_Recipient extends ChannelServices_Base {

    private static String[] contactsForScripts = {"Jaime Lannister/test.emailemt1@gmail.com", "Robert Baratheon/test.emailemt2@gmail.com", "Jon Snow/test.emailemt3@gmail.com"};
    private static String namePrefix = "000-";

    /**
     * API to list Recipients (Contacts)
     * @return response
     * @throws Exception
     */
    private static Response listRecipients() throws Exception {
        Logger.logAction("List Recipients");
        Response response;

        RequestSpecification request = getRequestHeader();
        request.header("x-api-key", XAPIKEY);

        String profileID = CHS_Profile.getEMTProfileID();

        // URL to list recipients / contacts
        String url = String.format("%s%s%s", URL_Base, Recipient.recipientList, profileID);
        Logger.logComment(url);

        // List Recipients
        response = sendRequest(request, Method.GET, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("List Recipient Success");
        } else {
            Logger.logWarning(String.format("Unable to List Recipients - %s", statusCode));
        }
        return response;
    }

    /**
     * API to add a EMT recipient
     * @param recipientName name
     * @param recipientEmail email
     * @return response
     * @throws Exception
     */
    public static Response addRecipient(String recipientName, String recipientEmail) throws Exception {
        Logger.logAction("Add Recipient");
        Response response;

        RequestSpecification request = getRequestHeader();

        String profileID = CHS_Profile.getEMTProfileID();

        // URL to add recipients / contacts
        String url = String.format("%s%s", URL_Base, Recipient.recipientBase);
        Logger.logComment(url);

        // Body to add Recipient
        JSONObject notificationPreferences = new JSONObject();
        notificationPreferences.put("type","EMAIL");
        notificationPreferences.put("value",recipientEmail);
        notificationPreferences.put("active",true);
        JSONArray notifications = new JSONArray();
        notifications.add(notificationPreferences);

        JSONObject parameters = new JSONObject();
        parameters.put("profileId", profileID);
        parameters.put("name", recipientName);
        parameters.put("email", recipientEmail);
        parameters.put("language", "en_ca");
        parameters.put("singleTransferIndicator", false);
        parameters.put("notificationPreferences",notifications);
        request.header("x-api-key", XAPIKEY);
        request.body(parameters);

        // Add Recipients
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Add Recipient Success");
        } else {
            Logger.logWarning(String.format("Unable to Add Recipient - %s", statusCode));
        }
        return response;
    }

    /**
     * API to update a recipient
     * @param recipientID recipient ID
     * @param recipientName name
     * @param recipientEmail email
     * @return response
     * @throws Exception
     */
    private static Response updateRecipient(String recipientID, String recipientName, String recipientEmail) throws Exception {
        Logger.logAction("Update Recipient");
        Response response;

        RequestSpecification request = getRequestHeader();

        String profileID = CHS_Profile.getEMTProfileID();

        // URL to update recipients / contacts
        String url = String.format("%s%s/%s", URL_Base, Recipient.recipientBase, recipientID);
        Logger.logComment(url);

        // Body to update Recipient
        JSONObject parameters = new JSONObject();
        parameters.put("profileId", profileID);
        parameters.put("recipientId", recipientID);
        parameters.put("name", recipientName);
        parameters.put("email", recipientEmail);
        parameters.put("language", "en_ca");
        request.header("x-api-key", XAPIKEY);
        request.body(parameters);

        // Update Recipients
        response = sendRequest(request, Method.PUT, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Update Recipient Success");
        } else {
            Logger.logWarning(String.format("Unable to Update Recipient - %s", statusCode));
        }
        return response;
    }

    /**
     * API to delete a recipient
     * @param recipientID recipientId
     * @return response
     * @throws Exception
     */
    private static Response deleteRecipient(String recipientID) throws Exception {
        Logger.logAction("Delete Recipient");
        Response response;

        RequestSpecification request = getRequestHeader();
        request.header("x-api-key", XAPIKEY);

        String profileID = CHS_Profile.getEMTProfileID();

        // URL to list recipients / contacts
        String url = String.format("%s%s/%s?profileId=%s", URL_Base, Recipient.recipientBase, recipientID, profileID);
        Logger.logComment(url);

        // List Recipients
        response = sendRequest(request, Method.DELETE, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Delete Recipient Success");
        } else {
            Logger.logWarning(String.format("Unable to Delete Recipient - %s", statusCode));
        }
        return response;
    }

    /**
     * Get all Recipients in a Map
     * @return List of Map of each Money Request
     * @throws Exception
     */
    public static List<Map> getAllRecipients() throws Exception {
        Logger.logAction("Get all Recipients");
        Response response = listRecipients();
        List<Map> allRecipients = response.jsonPath().getList("recipientList");
        return allRecipients;
    }

    /**
     * Get Recipient object as a Map
     * @param index index of recipient in list
     * @return Map of recipient
     * @throws Exception
     */
    public static Map getGetRecipient(int index) throws Exception {
        Logger.logAction(String.format("Get recipient by index '%d'", index));
        Map recipient;
        List<Map> allRecipients = getAllRecipients();

        if (index > allRecipients.size()) {
            Logger.logWarning(String.format("Requested Recipient Index '%d' does NOT exist as only '%d' recipients available.\nGetting 1st recipient instead"));
            index = 0;
        }
        recipient = allRecipients.get(index);
        Logger.logComment(String.format("Index '%d' - Recipient ID '%s'", index, recipient));
        return recipient;
    }

    /**
     * Get Recipient ID from a Recipient Map block
     * @param recipient recipient Map
     * @return recipient ID
     * @throws Exception
     */
    public static String getRecipientId(Map recipient) throws Exception {
        Logger.logAction("Get recipientID");
        String recipientID;
        recipientID = recipient.get("recipientId").toString();
        Logger.logComment(String.format("Recipient ID '%s'", recipientID));
        return recipientID;
    }

    /**
     * Get Recipient Email from a Recipient Map block
     * @param recipient recipient Map
     * @return recipient Email
     * @throws Exception
     */
    public static String getRecipientEmail(Map recipient) throws Exception {
        Logger.logAction("Get recipient Email");
        ArrayList recipientNotifcationMap;
        recipientNotifcationMap = (ArrayList) recipient.get("notificationPreferences");
        String recipientEmail = ((HashMap)recipientNotifcationMap.get(0)).get("value").toString();
        Logger.logComment(String.format("Recipient Email '%s'", recipientEmail));
        return recipientEmail;
    }

    /**
     * Get Recipient NAme from a Recipient Map block
     * @param recipient recipient Map
     * @return recipient Name
     * @throws Exception
     */
    public static String getRecipientName(Map recipient) throws Exception {
        Logger.logAction("Get recipient Email");
        String recipientName;
        recipientName = recipient.get("name").toString();
        Logger.logComment(String.format("Recipient Name '%s'", recipientName));
        return recipientName;
    }

    /**
     * Delete Recipient by Name
     * @param recipientName - recipient name to delete
     * @throws Exception
     */
    public static void deleteRecipientByName(String recipientName) throws Exception {
        Logger.logAction(String.format("Delete Recipient By Name '%s'", recipientName));
        List<Map> allRecipients = getAllRecipients();

        for (Map recipient : allRecipients) {
            String recipientID = recipient.get("recipientId").toString();
            String name = recipient.get("name").toString();
            String email = recipient.get("email").toString();

            // Check and delete recipient by name
            if (name.equals(recipientName)) {
                Response response = deleteRecipient(recipientID);
                if (response.statusCode() != 200) {
                    Logger.logWarning(String.format("Unable to Delete recipientId '%s' with name '%s' and email '%s'. Maybe it has pending transfers / requests", recipientID, name, email));
                }
                break;
            }
        }
    }

    /**
     * Delete Recipient by Email
     * @param recipientEmail - recipient email to delete
     * @throws Exception
     */
    public static void deleteRecipientByEmail(String recipientEmail) throws Exception {
        Logger.logAction(String.format("Delete Recipient By Name '%s'", recipientEmail));
        List<Map> allRecipients = getAllRecipients();

        for (Map recipient : allRecipients) {
            String recipientID = recipient.get("recipientId").toString();
            String name = recipient.get("name").toString();
            String email = recipient.get("email").toString();

            // Check and delete recipient by email
            if (email.equals(recipientEmail)) {
                Response response = deleteRecipient(recipientID);
                if (response.statusCode() != 200) {
                    Logger.logWarning(String.format("Unable to Delete recipientId '%s' with name '%s' and email '%s'. Maybe it has pending transfers / requests", recipientID, name, email));
                }
                break;
            }
        }
    }

    /**
     * Delete all EMT contacts. Will only delete those contacts that do not have any pending money transfers / money requests
     * @throws Exception
     */
    public static void deleteAllRecipients() throws Exception {
        List<Map> allRecipients = getAllRecipients();

        for (Map recipient : allRecipients) {
            String recipientID = recipient.get("recipientId").toString();
            String name = recipient.get("name").toString();
            String email = recipient.get("email").toString();

            Response response = deleteRecipient(recipientID);

            if (response.statusCode() != 200) {
                Logger.logWarning(String.format("Unable to Delete recipientId '%s' with name '%s' and email '%s'. Maybe it has pending transfers / requests", recipientID, name, email));
            }
        }
    }

    /**
     * Add or Update recipients. (Very useful method when we do API workflow tests)
     * @param recipientName name
     * @param recipientEmail email
     * @throws Exception
     */
    private static void addOrUpdateRecipient(String recipientName, String recipientEmail) throws Exception {
        Logger.logAction(String.format("Checking if Recipient '%s' / '%s' exists. If not, the adding a new recipient or updating if either name OR email exists", recipientName, recipientEmail));
        List<Map> allRecipients = getAllRecipients();

        // flags to check if add or update recipient required
        boolean isRecipientExactMatches = false;
        boolean isRecipientPartiallyMatches = false;
        String recipientId = "";

        // Loop through all available recipients to check if recipient matches completely or partially or does not exist.
        for (Map recipient : allRecipients) {
            String name = getRecipientName(recipient);
            String email = getRecipientEmail(recipient);

            if (name.equals(recipientName) && email.equals(recipientEmail)) {
                Logger.logComment(String.format("Recipient with Name '%s' and Email '%s' already exists", recipientName, recipientEmail));
                isRecipientExactMatches = true;
                break;
            }
            else if (name.equals(recipientName)) {
                Logger.logComment(String.format("Recipient Name '%s' matches but Email different", recipientName));
                isRecipientPartiallyMatches = true;
                recipientId = recipient.get("recipientId").toString();
                break;
            }
            else if(email.equals(recipientEmail)) {
                Logger.logComment(String.format("Recipient Email '%s' matches but Name different", recipientEmail));
                isRecipientPartiallyMatches = true;
                recipientId = recipient.get("recipientId").toString();
                break;
            }
        }

        // If no exact or partial match of recipient, then add recipient
        if (!isRecipientExactMatches && !isRecipientPartiallyMatches) {
            Logger.logComment(String.format("Adding Recipient with name '%s' and email '%s'", recipientName, recipientEmail));
            addRecipient(recipientName, recipientEmail);
        }
        // If partial match of recipient, then update recipient
        else if (isRecipientPartiallyMatches) {
            Logger.logComment(String.format("Updating recipientID '%s' with name '%s' and email '%s'", recipientId, recipientName, recipientEmail));
            updateRecipient(recipientId, recipientName, recipientEmail);
        }
        // Else it would be an exact match hence no need to add or update recipient
        else {
            Logger.logComment("No need to Add or Update recipient");
        }
    }

    /**
     * CHS API - Add any random number of EMT recipients
     * @param numberOfRecipients - integer number of EMT recipients
     * @return Tree map of recipient names and email
     * @throws Exception
     */
    @QAFTestStep
    @Given("^CHS - EMT: Add \"(\\d+)\" number of random recipients$")
    public static TreeMap<String, String> addRandomNumberOfRecipients(int numberOfRecipients) throws Exception {
        TreeMap<String, String> addRecipientMap = new TreeMap<>();

        // Loop to add random contacts
        for (int i = 1; i <= numberOfRecipients; i++) {
            String name = AutomationData.getFakeData().name().fullName();
            String email = AutomationData.getFakeData().internet().emailAddress();
            Response response = addRecipient(name, email);
            if (response.statusCode() == 200) {
                addRecipientMap.put(name, email);
            } else {
                Logger.logWarning(String.format("Unable to add recipient with name / email: '%s / %s'. Probably this already exists for test card", name, email));
            }
        }

        if (!addRecipientMap.isEmpty()) {
            Logger.logComment(String.format("Added '%d' new recipients\n%s", addRecipientMap.size(), addRecipientMap));
        }
        return addRecipientMap;
    }

    /**
     * Pre Condition / Setup method to ensure EMT contacts are available prior to execution
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts")
    public static void ensureDesiredEMTContactsAvailable() throws Exception {
        Logger.logStep("Pre Condition: to check if desired EMT contacts are available prior to execution, else add or update contacts");

        List<Map> allRecipients = getAllRecipients();

        // Loop to check that contacts on top of list are desired contacts.
        for (int i = 0; i < contactsForScripts.length; i++) {

            //try to add or update contacts if not as desired. catch if contacts size is less
            try {
                String actualName = getRecipientName(allRecipients.get(i));
                String actualEmail = getRecipientEmail(allRecipients.get(i));

                String desiredName = namePrefix + contactsForScripts[i].split("/")[0];
                String desiredEmail = contactsForScripts[i].split("/")[1];

                if ((actualName.contains(desiredName)) && (actualEmail.contains(desiredEmail))) {
                    Logger.logComment(String.format("Contact exists - name '%s' , email '%s'", actualName, actualEmail));
                } else {
                    Logger.logComment(String.format("Contact does NOT exist - name '%s' , email '%s'. Adding or updating.", desiredName, desiredEmail));
                    addOrUpdateRecipient(desiredName, desiredEmail);
                }
            } catch (Exception ex) {
                // check if number of required contacts is less than desired and add those contacts.
                if (getAllRecipients().size() < contactsForScripts.length) {
                    Logger.logComment(String.format("Less than %d EMT contacts available, hence we shall add more to ensure a smooth execution", contactsForScripts.length));
                    for (String contact : contactsForScripts) {
                        String name = namePrefix + contact.split("/")[0];
                        String email = contact.split("/")[1];
                        addOrUpdateRecipient(name, email);
                    }
                } else {
                    Logger.logComment("We have sufficient EMT contacts to continue execution, hence no need to add new contacts");
                }
            }
        }
    }

    /**
     * Delete all EMT contacts that are not required for execution. Will only delete those contacts that do not have any pending money transfers / money requests
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - EMT: (.*): Ensure undesired EMT contacts are deleted")
    public static void deleteAllUndesiredEMTContacts() throws Exception {
        Logger.logStep("TearDown: Delete all undesired EMT contacts");
        List<Map> allRecipients = getAllRecipients();

        // To hold list of contacts to delete
        List<String> listDeleteRecipientID = new ArrayList<>();
        List<String> listRecipientDetails = new ArrayList<>();

        // loop all contacts to check and delete those contacts that do not match with desired EMT contact emails.
        for (Map recipient : allRecipients) {
            String recipientID = getRecipientId(recipient);
            String name = getRecipientName(recipient);
            String email = getRecipientEmail(recipient);
            boolean isDesiredContact = false;

            // check if contact email matches with desired contact email, else delete.
            for (String desiredContact : contactsForScripts) {
                if (desiredContact.contains(email)) {
                    Logger.logComment(String.format("Found desired contact: %s", desiredContact));
                    isDesiredContact = true;
                    break;
                }
            }
            // if not desired contact, capture details to attempt delete.
            if (!isDesiredContact) {
                Logger.logComment(String.format("Not a desired contact --> name: %s / email: %s", name, email));
                listDeleteRecipientID.add(recipientID);
                listRecipientDetails.add(String.format("name: %s & email: %s", name, email));
            }
        }

        // attempt delete of undesired contacts.
        int deleteRecipientCount = 0;
        for (String recipientID : listDeleteRecipientID) {
            Response response = deleteRecipient(recipientID);
            if (response.statusCode() != 200) {
                Logger.logWarning(String.format("Unable to Delete recipientId '%s' with %s. Maybe it has pending transfers / requests", recipientID, listRecipientDetails.get(deleteRecipientCount)));
            } else {
                Logger.logComment(String.format("Deleted contact - %s", listRecipientDetails.get(deleteRecipientCount)));
            }
            deleteRecipientCount++;
        }
        Logger.logComment(String.format("Deleted a total of %d contacts", deleteRecipientCount));
    }

    /**
     * Health Check Recipients APIs
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: Health Check 'Recipients - List / Add / Update / Delete'")
    public static void healthCheckRecipient() throws Exception {

        // List Recipients
        Response response = listRecipients();
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to List Recipients. Response: %s", response.prettyPrint()));

        // Add Recipient
        response = addRecipient(getFakeData().name().name(), getFakeData().internet().emailAddress());
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Add Recipient. Response: %s", response.prettyPrint()));
        String recipientId = response.jsonPath().getString("recipientId");

        // Update Recipient
        response = updateRecipient(recipientId, getFakeData().name().name(), getFakeData().internet().emailAddress());
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Update Recipient. Response: %s", response.prettyPrint()));

        // Delete Recipient
        response = deleteRecipient(recipientId);
        Assert.assertEquals(response.statusCode(), 200, String.format("Error - Unable to Delete Recipient. Response: %s", response.prettyPrint()));
    }

}
