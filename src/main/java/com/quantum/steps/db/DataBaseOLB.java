package com.quantum.steps.db;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import cucumber.api.java.en.When;
import junit.framework.Assert;

import java.util.HashMap;
import java.util.Map;

public class DataBaseOLB {
    //Fields
    private static final String ACCT_ID = "ACCT_ID";
    private static final String FBC = "FBC";
    private static final String CARDNUMBER = "CARDNUMBER";
    private static final String LOCKOUT_ID = "LOCKOUT_ID";

    //TABLES
    private static final String ACCOUNT_PWD_HISTORY = "ACCOUNT_PWD_HISTORY";
    private static final String NBSUSPENSIONS = "NBSUSPENSIONS";
    private static final String LOCKOUT = "LOCKOUT";
    private static final String OLB_PASSWORD_HISTORY = "OLB_PASSWORD_HISTORY";
    private static final String OLB_PASSWORD_ENHANCEMENT = "OLB_PASSWORD_ENHANCEMENT";
    private static final String PASSWORD_RESET_HISTORY = "PASSWORD_RESET_HISTORY";
    private static final String ACCOUNT = "ACCOUNT";

    private static final String FBCACCESSLIST = "FBCACCESSLIST";
    public static String database = null;

    /**
     * @param testCard   card that will be verified against tableName
     * @param tableName  String - table name
     * @param columnName - String - DB column name
     * @return true if card is in tableName ; false otherwise.
     * @throws Exception
     */
    public static boolean isCardInTable(String testCard, String tableName, String columnName) throws Exception {
        Logger.logComment(String.format("Checking is card in %s", tableName));
        String query = String.format("select * from %s where %s='%s'", tableName, columnName, testCard);
        String results = DataBaseConnection.queryDataBaseAndGetValueOf(query, columnName);
        if (results.length() > 0) {
            Logger.logComment(String.format("Card %s exists in table %s", testCard, tableName));
            return true;
        }
        Logger.logComment(String.format("Card %s DOES NOT exist in table %s", testCard, tableName));
        return false;
    }

    /**
     * @param testCard   card that will be removed from tableName
     * @param tableName  String - table name
     * @param columnName - String - DB column name
     * @throws Exception
     */
    public static boolean removeCardFromTable(String testCard, String tableName, String columnName) throws Exception {
        Logger.logComment(String.format("Deleting card from %s table", tableName));
        if (!isCardInTable(testCard, tableName, columnName)) {
            Logger.logWarning(String.format("Card %s is not in table %s so no sense to remove it", testCard, tableName));
            return false;
        }
        String query = String.format("delete %s where %s='%s'", tableName, columnName, testCard);
        DataBaseConnection.queryDatabase(query);
        Assert.assertFalse("Card is found in table and should not have been found!", isCardInTable(testCard, tableName, columnName));
        return true;
    }

    @QAFTestStep
    @When("DB Test Script: Check Card \"(.+)\" Exists in database")
    public static void checkExistenceScript(String card) throws Exception {
        HashMap<String, String> map = new HashMap<>();
        map.put(ACCOUNT_PWD_HISTORY, ACCT_ID);
        map.put(NBSUSPENSIONS, FBC);
        map.put(LOCKOUT, LOCKOUT_ID);
        map.put(OLB_PASSWORD_HISTORY, CARDNUMBER);
        map.put(OLB_PASSWORD_ENHANCEMENT, CARDNUMBER);
        map.put(PASSWORD_RESET_HISTORY, ACCT_ID);
        map.put(ACCOUNT, ACCT_ID);
        for (String table : map.keySet()) {
            Logger.logComment("Card " + card + " is found in the DB table " + table + ":" + isCardInTable(card, table, map.get(table)));
        }
    }

    @QAFTestStep
    @When("DB Test Script: Remove card \"(.+)\" from database")
    public static void removeCardScript(String card) throws Exception {
        HashMap<String, String> map = new HashMap<>();
        map.put(ACCOUNT_PWD_HISTORY, ACCT_ID);
        map.put(NBSUSPENSIONS, FBC);
        map.put(LOCKOUT, LOCKOUT_ID);
        map.put(OLB_PASSWORD_HISTORY, CARDNUMBER);
        map.put(OLB_PASSWORD_ENHANCEMENT, CARDNUMBER);
        map.put(PASSWORD_RESET_HISTORY, ACCT_ID);
        map.put(ACCOUNT, ACCT_ID);
        for (String table : map.keySet()) {
            Logger.logComment("Card " + card + " is removed from the DB table " + table + ":" + removeCardFromTable(card, table, map.get(table)));
        }
    }

    @QAFTestStep
    @When("DB Test Script: Remove card from database")
    public static void removeCardFromDataSheetScript() throws Exception {
        HashMap<String, String> map = new HashMap<>();
        map.put(ACCOUNT_PWD_HISTORY, ACCT_ID);
        map.put(NBSUSPENSIONS, FBC);
        map.put(LOCKOUT, LOCKOUT_ID);
        map.put(OLB_PASSWORD_HISTORY, CARDNUMBER);
        map.put(OLB_PASSWORD_ENHANCEMENT, CARDNUMBER);
        map.put(PASSWORD_RESET_HISTORY, ACCT_ID);
        map.put(ACCOUNT, ACCT_ID);
        String card = AutomationData.getCardNumber();
        for (String table : map.keySet()) {
            Logger.logComment("Card " + card + " is removed from the DB table " + table + ":" + removeCardFromTable(card, table, map.get(table)));
        }
    }

    @QAFTestStep
    @When("DB Test Script: Remove card from database via Tool")
    public static void removeCardFromDataBaseViaTestData() throws Exception {
        HashMap<String, String> map = new HashMap<>();
        map.put(ACCOUNT_PWD_HISTORY, ACCT_ID);
        map.put(NBSUSPENSIONS, FBC);
        map.put(LOCKOUT, LOCKOUT_ID);
        map.put(OLB_PASSWORD_HISTORY, CARDNUMBER);
        map.put(OLB_PASSWORD_ENHANCEMENT, CARDNUMBER);
        map.put(PASSWORD_RESET_HISTORY, ACCT_ID);
        map.put(ACCOUNT, ACCT_ID);
        String card = AutomationData.getDebitCard();
        database = AutomationData.getDataBaseName();
        for (String table : map.keySet()) {
            Logger.logComment("Card " + card + " is removed from the DB table " + table + ":" + removeCardFromTable(card, table, map.get(table)));
        }
    }

    @QAFTestStep
    @When("DB Test Script: Check Card Exists in database")
    public static void checkExistenceDataBaseViaTestData() throws Exception {
        HashMap<String, String> map = new HashMap<>();
        map.put(ACCOUNT_PWD_HISTORY, ACCT_ID);
        map.put(NBSUSPENSIONS, FBC);
        map.put(LOCKOUT, LOCKOUT_ID);
        map.put(OLB_PASSWORD_HISTORY, CARDNUMBER);
        map.put(OLB_PASSWORD_ENHANCEMENT, CARDNUMBER);
        map.put(PASSWORD_RESET_HISTORY, ACCT_ID);
        map.put(ACCOUNT, ACCT_ID);
        String card = AutomationData.getDebitCard();
        database = AutomationData.getDataBaseName();
        for (String table : map.keySet()) {
            Logger.logComment("Card " + card + " is found in the DB table " + table + ":" + isCardInTable(card, table, map.get(table)));
        }
    }

    /**
     * removes test card from login history table
     * to verify AFE screen for first login in new installed app
     */
    public static void removeCardLoginHistoryFromDB() throws Exception {
        HashMap<String, String> map = new HashMap<>();
        map.put(FBCACCESSLIST, FBC);
        String card = AutomationData.getLoginCardNumber();
        for (String table : map.keySet()) {
            Logger.logComment("Card " + card + " is removed from the DB table " + table + ":" + removeCardFromTable(card, table, map.get(table)));
        }
    }
}