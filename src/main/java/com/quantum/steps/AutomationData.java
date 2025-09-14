package com.quantum.steps;

import com.github.javafaker.Faker;
import com.google.common.collect.ImmutableMap;
import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.api.API_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.chs.emt.profile.CHS_Profile;
import com.quantum.utils.DataProvider;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.simple.JSONObject;
import org.testng.annotations.BeforeClass;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

import static com.quantum.steps.BaseTest.getLast4Characters;


/**
 * @Author - Created by Roland Castelino on 18th Feb 2018
 */


public class AutomationData {

    static {
        try {
            Logger.logComment("AutomationData static block");
            AutomationData testData = new AutomationData();
            reportCustomFieldValue = String.format("%s:%s",
                    ConfigurationManager.getBundle().getPropertyValue("user.name"),
                    new SimpleDateFormat("yyyy.MM.dd:HH.mm.ss").format(Date.from(Instant.from(Instant.now().atZone(ZoneId.of("America/New_York"))))));
            testData.setUp();
        } catch (Exception ex) {
            Logger.logWarning("Exception in AutomationData setup");
            ex.printStackTrace();
        }
    }

    // Default Time Zone Id
    public static final ZoneId DefaultTimeZoneId = ZoneId.of("America/New_York");
    // Default Time Zone
    public static final TimeZone DefaultTimeZone = TimeZone.getTimeZone(AutomationData.DefaultTimeZoneId);
    public static String reportCustomFieldValue;

    // Default Timers
    public static final int WAIT_TIME_5MIN = 5;
    public static final int WAIT_TIME_1S = 1;
    public static final int WAIT_TIME_3S = 3;
    public static final int WAIT_TIME_5S = 5;
    public static final int WAIT_TIME_10S = 10;
    public static final int WAIT_TIME_20S = 20;
    public static final int WAIT_TIME_30S = 30;
    public static final int WAIT_TIME_60S = 60;
    public static final int WAIT_TIME_90S = 90;
    public static final int WAIT_TIME_120S = 120;

    //Static URL for Lane testing
    public static final int WAIT_TIME_1_MS = 1000;
    public static final int WAIT_TIME_2_MS = 2000;
    public static final int WAIT_TIME_3_MS = 3000;
    public static final int WAIT_TIME_4_MS = 4000;
    public static final int WAIT_TIME_5_MS = 5000;
    public static final int WAIT_TIME_10_MS = 10000;
    public static final int WAIT_TIME_15_MS = 15000;
    public static final int WAIT_TIME_20_MS = 20000;
    public static final int WAIT_TIME_30_MS = 30000;
    public static final int WAIT_TIME_60_MS = 60000;
    public static final int WAIT_TIME_120_MS = 120000;

    // Number of re-tries
    public static final int RE_TRY_3 = 3;
    public static final int RE_TRY_1 = 1;
    public static final int RE_TRY_5 = 5;
    public static final int RE_TRY_10 = 10;

    // Passwords
    public static final String PASSWORD = "Password1!";
    public static final String PASSWORDNEW = "Password!1";

    public static String secQuestion = "What is your favorite color?";
    public static String enterSecurityAnswer = "green";
    public static String reenterSecurityAnswer = "green";
    public static ArrayList<String> errorCodeListTransfersAndBillPay = new ArrayList<>(Arrays.asList("AMT", "BIN", "BMO", "BNP", "BSU", "CAR", "CHE", "CHQ", "DNH", "EXP", "FOR", "INM", "INV", "MER", "MLE", "NSF", "OTH", "PER", "POS", "SAV", "SYS"));

    public static final String SECURITY_ANSWER = "123456";
    public static final String STATIC_OTP = "111111";
    public static final String VALID_SIN = "156807885";

    public static final String invalidFormatEmailAddress = "$$%%@#77888@TEST.com";
    public static final String invalidCharacterEmailAddress = "$$^&*!!8@gmail.com";
    public static final String invalidCharacterName = "$$^&Jhon*!!8@";
    public static final String invalidCharacterAddress = "$$^&11*!!8@Yonge";
    public static final String invalidCharacter = "$$^&11*!!8@";
    public static final String invalidETransferToken = "XXXxxxxx";

    public static final String DEVICE_PASSCODE = "123456";
    public static final String CHEQUE_AMOUNT = "1234";
    public static final String CHEQUE_AMOUNT_ZERO = "0000";
    public static final String imageChequeFront = "PUBLIC:CDB-Cheque-Front.png";
    public static final String imageChequeBack = "PUBLIC:CDB-Cheque-Back.png";

    // EMT related values
    public static final int MAX_AUTODEPOSIT_REGISTRATIONS = 5;

    // ThreadLocal Integer to determine and set Index of test data in use
    private static ThreadLocal<Integer> debitCardDataIndexInUse = ThreadLocal.withInitial(() -> 0);
    private static ThreadLocal<Integer> creditCardDataIndexInUse = ThreadLocal.withInitial(() -> 0);

    //ThreadLocal Integer to keep a track of number of login attempts
    public static ThreadLocal<Boolean> isFirstTimeBiometrics = ThreadLocal.withInitial(() -> false);

    // Thread Local Strings to store test data list
    private static List<String> debitCardList = new ArrayList<>();
    private static List<String> creditCardList = new ArrayList<>();
    private static List<String> debitCardPasswordList = new ArrayList<>();
    private static List<String> creditCardPasswordList = new ArrayList<>();
    private static List<String> accountNumberList = new ArrayList<>();
    private static List<String> databaseList = new ArrayList<>();


    private static ThreadLocal<String> applicationType = new ThreadLocal<>();

    /**
     * This list represents the data provided by
     * https://www.olb-qa2.dev.bmo.com/banking/services/creditcardsecureforms/initBalanceTransfer
     * However, the data could be retrieved by the BOS api as well but the team prefer to have this list locally
     * As this list contains all possible card number which may contain minimum 10 digits and max could be 16 digits
     */
    public static Map<Integer, String> listOfFinancialInstitutes = ImmutableMap.<Integer, String>builder()
            .put(10, LocaleBase.FinancialInstituteNames.ten)
            .put(11, LocaleBase.FinancialInstituteNames.eleven)
            .put(12, LocaleBase.FinancialInstituteNames.twelve)
            .put(13, LocaleBase.FinancialInstituteNames.thirteen)
            .put(14, LocaleBase.FinancialInstituteNames.fourteen)
            .put(15, LocaleBase.FinancialInstituteNames.fifteen)
            .put(16, LocaleBase.FinancialInstituteNames.sixteen)
            .build();

    // Map of default upcoming (scheduled) transfer
    public static final Map<String, String> defaultUpcomingTransferDetails = ImmutableMap.<String, String>builder()
            .put(BOS_Base.Key.frequency, "Daily")
            .put(BOS_Base.Key.numberOfOccurances, "3")
            .put(BOS_Base.Key.endingType, "byNumberOfOccurances")
            .put(BOS_Base.Key.amount, "29.67")
            .build();


    //Map of Frequency and API Values mapping
    public static Map<String, String> mapOfApiValueAndTableFrequencies = ImmutableMap.<String, String>builder()
            .put("SemiYearly", LocaleWeb.Frequency.freqEvery6Months)
            .put("Monthly", LocaleWeb.Frequency.freqEveryMonth)
            .put("Yearly", LocaleWeb.Frequency.freqOnceAYear)
            .put("Quarterly", LocaleWeb.Frequency.freqEvery3Months)
            .put("BiWeekly", LocaleWeb.Frequency.freqEvery2Weeks)
            .put("BiMonthly", LocaleWeb.Frequency.freqEvery2Months)
            .put("Weekly", LocaleWeb.Frequency.freqEveryWeek)
            .put("Daily", LocaleWeb.Frequency.freqEveryDay)
            .put("Once", LocaleWeb.Frequency.freqOnce)
            .build();


    // Data from DataProvider - jsonFactory usage
    public static ConcurrentHashMap<String, JSONObject> providedData;
    public static List<List<String>> userGroupsForSameUser; //synchronized List
    public static ThreadLocal<JSONObject> jsonTestData = new ThreadLocal<>();
    public static ThreadLocal<HashMap<String, String>> loginCredentials = new ThreadLocal<>();
    // Setting CurrentCard as a thread local since they are all shared among parallel tests and we need to retain value on thread.
    private static ThreadLocal<String> currentExecutingCard = ThreadLocal.withInitial(() -> null);

    //Card Details
    public static ThreadLocal<HashMap<Object, Object>> userDetails = ThreadLocal.withInitial(HashMap::new);
    private static boolean isDebitCard;
    private static boolean isDebitCardRetail;
    private static boolean isCreditCard;
    private static boolean isDebitCardSB;
    private static boolean isCreditCardSB;
    private static boolean isCreditCardMC;
    private static boolean isCreditCardVI;

    /**
     * Setting variables to use as key in Card details Map
     */
    public static class Key {
        public static final String card = "card";
        public static final String password = "password";
        public static final String mfaAnswer = "mfaAnswer";
    }

    /**
     * Setting variables to use as key in Card details Map
     */
    public static class ProfileCustomerAddress {
        public static final String firstName = "firstName";
        public static final String lastName = "lastName";
        public static final String initial = "initial";
        public static final String homePhone = "homePhone";
        public static final String physicalAddress = "physicalAddress";
        public static final String streetNumber = "streetNumber";
        public static final String streetName = "streetName";
        public static final String apartmentSuiteNumber = "apartmentSuiteNumber";
        public static final String city = "city";
        public static final String province = "province";
        public static final String postal = "postal";
        public static final String apartmentSuit = "apartmentSuit";
        public static final String apartmentSuiteType = "apartmentSuiteType";
        public static final String deliveryModeType = "deliveryModeType";
        public static final String deliveryModeName = "deliveryModeName";
        public static final String deliveryModeIndicator = "deliveryModeIndicator";
        public static final String additionalDeliveryInfo = "additionalDeliveryInfo";
        public static final String deliveryInstallationType = "deliveryInstallationType";
        public static final String deliveryInstallationQualifier = "deliveryInstallationQualifier";
        public static final String deliveryInstallationName = "deliveryInstallationName";
        public static final String extraDeliveryLotInfo = "extraDeliveryInfo";
        public static final String functionTitleInfo = "functionTitleInfo";
        public static final String deptGroupInfo = "deptGroupInfo";
        public static final String floor = "floor";
        public static final String notes = "notes";
        public static final String emailAddress = "emailAddress";
        public static final String country = "country";
        public static final String building = "building";
    }

    /**
     * Setting variables to use as key in Card details Map
     */
    public static class ProfileCustomerPhones {
        public static final String cellPhone = "cellPhone";
        public static final String homePhone = "homePhone";
        public static final String businessPhone = "businessPhone";
        public static final String areaCode = "areaCode";
        public static final String number = "number";
        public static final String extension = "extension";
        public static final String countryCode = "countryCode";
    }

    /**
     * Set Login card details
     *
     * @throws Exception
     */
    public static void setLoginCardDetails() throws Exception {
        Logger.logAction("Set Login Card Details");
        setLoginCardDetails(getLoginCardNumber(), getLoginPassword());
    }

    /**
     * Set Login Card details by providing card number and password. Considers default MFA from worksheet
     *
     * @param cardNumber string card number
     * @param password   string password
     * @throws Exception
     */
    public static void setLoginCardDetails(String cardNumber, String password) throws Exception {
        HashMap loginCard = new HashMap();
        loginCard.put(Key.card, cardNumber);
        loginCard.put(Key.password, password);
        loginCard.put(Key.mfaAnswer, getLoginMFAAnswer());
        userDetails.set(loginCard);
        setLoginCardDetails(userDetails.get());
    }

    /**
     * Set Login card Details with Map as parameter with cardNumber, password and Mfa answer
     *
     * @param loginCardInfo
     * @throws Exception
     */
    public static void setLoginCardDetails(HashMap loginCardInfo) throws Exception {
        Logger.logAction("Setting Login Card Details and Card Type");
        HashMap loginCard = loginCardInfo;
        if (loginCardInfo.isEmpty()) {
            loginCard.put(Key.card, getLoginCardNumber());
            loginCard.put(Key.password, getLoginPassword());
            loginCard.put(Key.mfaAnswer, getLoginMFAAnswer());
        } else if (!loginCardInfo.containsKey(Key.password)) {
            loginCard.put(Key.password, getLoginPassword());
        } else if (!loginCardInfo.containsKey(Key.card)) {
            loginCard.put(Key.card, getLoginCardNumber());
        } else if (!loginCardInfo.containsKey(Key.mfaAnswer)) {
            loginCard.put(Key.mfaAnswer, getLoginMFAAnswer());
        }
        userDetails.set(loginCard);
        String card = (String) userDetails.get().get(Key.card);

        isDebitCard = isDebitCard(card);
        isDebitCardRetail = isDebitCardRetail(card);
        isDebitCardSB = isDebitCardSB(card);
        isCreditCard = isCreditCard(card);
        isCreditCardMC = isCreditCardMC(card);
        isCreditCardSB = isCreditCardSB(card);
        isCreditCardVI = isCreditCardVI(card);
    }

    /**
     * Returns login card details
     *
     * @return
     * @throws Exception
     */
    public static HashMap getLoginCardDetails() throws Exception {
        if (userDetails.get().isEmpty()) {
            setLoginCardDetails();
        }
        return userDetails.get();
    }

    /**
     * To switch a customer in between test execution. This can be used to Login with a different card and set different conditions.
     * Mostly to be used for transactional flows involving more than 1 customer. (E.g eTransfers)
     *
     * @throws Exception
     */
    public static void switchCustomer(String cardNumber, String password, FEATURE feature) throws Exception {
        Logger.logAction("Switch Customer --> User for this test execution will be changed.");

        Logger.logComment(String.format("Change Card number to use: %s", cardNumber));
        AutomationData.setLoginCardDetails(cardNumber, password);
        if (API_Base.isUseAPI()) {
            if (feature.equals(FEATURE.ETRANSFER)) {
                CHS_Profile.setProfileID();
            }
        }
    }

    /**
     * Get the card number that's used for current login
     *
     * @return
     * @throws Exception
     */
    public static String getCardNumber() throws Exception {
        String card = getLoginCardDetails().get(Key.card).toString();
        return card;
    }

    /**
     * Get the card password that's used for current login
     *
     * @return
     * @throws Exception
     */
    public static String getCardPassword() throws Exception {
        String password = getLoginCardDetails().get(Key.password).toString();
        return password;
    }

    /**
     * Get flag if given card is debit card
     *
     * @return true if give card is deibt card
     * @throws Exception
     */
    public static boolean isDebitCard() throws Exception {
        Logger.logComment(String.format("isDebitCard: %s", isDebitCard));
        return isDebitCard;
    }

    /**
     * Get flag if debit card is Retail or not
     *
     * @return true if debit card Retail else false
     * @throws Exception
     */
    public static boolean isDebitCardRetail() throws Exception {
        Logger.logComment(String.format("isDebitCardRetail: %s", isDebitCardRetail));
        return isDebitCardRetail;
    }

    /**
     * Get flag if debit card is Small Business or not
     *
     * @return true if debit card Small Business else false
     * @throws Exception
     */
    public static boolean isDebitCardSB() throws Exception {
        Logger.logComment(String.format("isDebitCardSB: %s", isDebitCardSB));
        return isDebitCardSB;
    }

    /**
     * Get flag if credit card is Small Business or not
     *
     * @return true if credit card Small Business else false
     * @throws Exception
     */
    public static boolean isCreditCardSB() throws Exception {
        Logger.logComment(String.format("isCreditCardSB: %s", isCreditCardSB));
        return isCreditCardSB;
    }

    /**
     * Get flag is IsCredit card
     *
     * @return true if given card is valid credit card
     * @throws Exception
     */
    public static boolean isCreditCard() throws Exception {
        Logger.logComment(String.format("isCreditCard: %s", isCreditCard));
        return isCreditCard;
    }

    /**
     * Get isCreditCardMC
     *
     * @return true if given card is valid MasterCard
     * @throws Exception
     */
    public static boolean isCreditCardMC() throws Exception {
        Logger.logComment(String.format("isCreditCardMC: %s", isCreditCardMC));
        return isCreditCardMC;
    }

    /**
     * Get isCreditCardVI
     *
     * @return true if given card is valid Visa
     * @throws Exception
     */
    public static boolean isCreditCardVI() throws Exception {
        Logger.logComment(String.format("isCreditCardVI: %s", isCreditCardVI));
        return isCreditCardVI;
    }

    @BeforeClass
    public void setUp() throws Exception {
        Logger.logAction("Executing Setup - Automation Data");
        if (BaseTest.dataIsNotProvidedInProperty()) {
            Logger.logWarning("Data is not provided in property . We shall set to jsonFactory from DataProvider");
            DataProvider dp = new DataProvider();
            dp.generateData();
            providedData = dp.getJsonData();
            userGroupsForSameUser = dp.getUserGroupsForSameUser();
        } else {
            setTestDebitCardDetails();
            setTestCreditCardDetails();
            setTestDebitCardAndDatabaseDetails();
        }
    }

    /**
     * Enum to define Acct DropDown list
     */
    public enum ACCT_DROPDOWN_LIST {
        PAYBILL,
        TRANSFERFROM,
        TRANSFERTO,
        EMT,
        GLOBALMONEYTRANSFER,
        ORDERCHEQUES,
        REORDERCHEQUES,
        SERVICECHARGEINQUIRY,
        TRACEACHEQUE
    }

    /**
     * Enum to define Account category
     */
    public enum ACCT_CATEGORY {
        BANKACCOUNTS("BA"),
        CREDITCARD("CC"),
        LOANANDMORTGAGES("LM"),
        INVESTMENTS("IN");

        private final String type;

        ACCT_CATEGORY(final String type) {
            this.type = type;
        }

        @Override
        public String toString() {
            return type;
        }
    }

    /**
     * Enum to define DEEPLINK_TOKEN_PREFIX
     */
    public enum DEEPLINK_TOKEN_PREFIX {
        RECEIVE("uP2PrpId"), FULFILL("uP2PfpId"), CANCEL("uP2PcpId");
        private String tokenPrefix;

        DEEPLINK_TOKEN_PREFIX(String tokenPrefix) {
            this.tokenPrefix = tokenPrefix;
        }

        public String getPrefix() {
            return this.tokenPrefix;
        }
    }

    /**
     * Enum to define the feature we intend to test
     */
    public enum FEATURE {
        ETRANSFER,
        BIOMETRICS,
        AFE,
        DEBITCARDREGISTRATION
    }

    /**
     * Enum to define card types
     */
    public enum cardTypes {
        DEBIT_CARD("DebitCard"),
        CREDIT_CARD("CreditCard");

        private final String type;

        cardTypes(final String type) {
            this.type = type;
        }

        @Override
        public String toString() {
            return type;
        }
    }

    /**
     * Get Card Type based on card number used. Determined using card BIN number
     *
     * @param cardNumber card number used
     * @return card Type i.e DebitCard or CreditCard
     * @throws Exception
     */
    public String verifyCardNumberAndGetType(String cardNumber) throws Exception {
        // check if card number is a Debit or Credit card
        if (isDebitCard(cardNumber)) {
            return cardTypes.DEBIT_CARD.toString();
        } else if (isCreditCard(cardNumber)) {
            return cardTypes.CREDIT_CARD.toString();
        } else {
            Logger.logWarning(String.format("Card Number '%s' is neither Debit nor Credit card, thus cannot be used to login." +
                    "Please provide a valid Debit or Credit card for login", cardNumber));
            throw new Exception(String.format("Card Number '%s' is neither Debit nor Credit card, thus cannot be used to login." +
                    "Please provide a valid Debit or Credit card for login", cardNumber));
        }
    }

    /**
     * Get Card that would be used for Login
     *
     * @return Card number to be used for Login.
     * @throws Exception if NO Debit or Credit card available in data sheet
     */
    public static String getLoginCardNumber() throws Exception {
        return getDataFromExcel(Worksheet.login, "cardNumber");
    }

    /**
     * Get userId that would be used for Login
     *
     * @return userIdto be used for Login.
     * @throws Exception no userId available in data sheet
     */
    public static String getLoginUserId() throws Exception {
        return getDataFromExcel(Worksheet.login, "id");
    }

    /**
     * Get countryInfo that would be used for Global Money Transfer
     *
     * @return countryInfo be used for Global Money Transfer.
     * @throws Exception no countryInfo available in data sheet
     */
    public static String getCountryInfo(int number) throws Exception {
        return getDataFromExcel(Worksheet.rgmt, "countryInfo" + number);
    }

    /**
     * Get countryBankInfo that would be used for Global Money Transfer
     *
     * @return countryBankInfo be used for Global Money Transfer.
     * @throws Exception no countryBankInfo available in data sheet
     */
    public static String getCountryBankInfo(String countryName) throws Exception {
        countryName=countryName.replace(" ","");
        return getDataFromExcel(Worksheet.rgmt, "countryInfo" + countryName);
    }

    /**
     * Get Otp Phone that would be used for the card logged in
     *
     * @return otp phone
     * @throws Exception
     */
    public static String getOtpPhoneNumber() throws Exception {
        return getDataFromExcel(Worksheet.login, "otpPhone");
    }

    /**
     * Get Financial Institute Name By Number Of Account Digit Count
     *
     * @param noOfAccountDigits No of Account Digits
     * @return Financial Institute Name
     * @throws Exception
     */
    public static String getFINameByNoOfAccountDigitCount(int noOfAccountDigits) throws Exception {
        return AutomationData.listOfFinancialInstitutes.get(noOfAccountDigits);
    }

    /**
     * Get the Data as JSON Object
     *
     * @return Data as JSON Object
     * @throws Exception
     */
    public static JSONObject getDataJSONObject() throws Exception {
        return jsonTestData.get();
    }

    /**
     * Get Data from Excel by providing worksheet and column name
     *
     * @param workSheet worksheet that holds data
     * @param column    data attribute in column
     * @return value of data attribute
     * @throws Exception
     */
    public static String getDataFromExcel(String workSheet, String column) throws Exception {
        Logger.logComment(String.format("Getting '%s' from '%s' worksheet", column, workSheet));
        try {
            String desiredValue = (String) ((JSONObject) (getDataJSONObject().get(workSheet))).get(column);
            if (desiredValue == null) {
                Logger.logWarning(String.format("Data in worksheet '%s' for value of '%s' is NOT available.", workSheet, column));
                throw new Exception(String.format("Data in worksheet '%s' for value of '%s' is NOT available.", workSheet, column));
            }
            return desiredValue;
        } catch (Exception ex) {
            throw new Exception(String.format("Failed to getDataJSONObject() --> %s, %s -->%s", workSheet, column, getDataJSONObject()));
        }
    }

    /**
     * Get Data from Excel by providing worksheet and column name
     *
     * @param workSheet name worksheet that holds data
     * @return workSheet as json
     * @throws Exception
     */
    public static JSONObject getWorksheetFromExcel(String workSheet) throws Exception {
        Logger.logComment(String.format("Getting  '%s' worksheet", workSheet));
        return ((JSONObject) (getDataJSONObject().get(workSheet)));
    }

    /**
     * Get Login Debit card to be used for execution
     *
     * @return debit card
     * @throws Exception
     */
    public static String getLoginDebitCard() throws Exception {
        return getDataFromExcel(Worksheet.login, "debitCard");
    }

    /**
     * Get Login Credit card to be used for execution
     *
     * @return credit card
     * @throws Exception
     */
    public static String getLoginCreditCard() throws Exception {
        return getDataFromExcel(Worksheet.login, "creditCard");
    }

    /**
     * Get Password of card used for login
     *
     * @return password
     * @throws Exception
     */
    public static String getLoginPassword() throws Exception {
        return getDataFromExcel(Worksheet.login, "password");
    }

    /**
     * Get MFA Answers of card used for login
     *
     * @return password
     * @throws Exception
     */
    public static String getLoginMFAAnswer() throws Exception {
        return getDataFromExcel(Worksheet.login, "mfa");
    }

    /**
     * Get CVC for Credit Card
     *
     * @return cvc
     * @throws Exception
     */
    public static String getCVC() throws Exception {
        return getDataFromExcel(Worksheet.manageCards, "cvc");
    }

    // Class to hold all worksheet names from the Data Sheet.
    public static class Worksheet {
        static String login = "login";
        static String manageCards = "ManageCards";
        static String accountSummary = "actSummary";
        static String billPayment = "billPayment";
        static String baTransactionDates = "baTransactionDates";
        static String disputeCharge = "disputeCharge";
        static String eTransfer = "eTransfer";
        static String profileUser = "profileUser";
        static String jvm = "jvm";
        static String rgmt = "rgmt";
    }

    /**
     * Set Test Data for Debit Cards
     *
     * @throws Exception
     */
    private void setTestDebitCardDetails() throws Exception {
        List<String> debitCardsWithPassword = getTestDebitCardDetails();
        debitCardList = getCardNumberList(debitCardsWithPassword, false);
        debitCardPasswordList = getPasswordList(debitCardsWithPassword, true);
        accountNumberList = getAccountNumberList(debitCardsWithPassword, false);
    }

    /**
     * Set Test Data for Debit Cards
     *
     * @throws Exception
     */
    private void setTestDebitCardAndDatabaseDetails() throws Exception {
        List<String> debitCardsWithPassword = getTestDebitCardDetails();
        debitCardList = getCardNumberList(debitCardsWithPassword, true);
        databaseList =  getDatabaseList(debitCardsWithPassword, true);
    }

    /**
     * Set Test Data for Credit Cards
     *
     * @throws Exception
     */
    private void setTestCreditCardDetails() throws Exception {
        List<String> creditCardsWithPassword = getTestCreditCardDetails();
        creditCardList = getCardNumberList(creditCardsWithPassword, false);
        creditCardPasswordList = getPasswordList(creditCardsWithPassword, true);
    }

    /**
     * Set Application type to mobile / olb / api
     *
     * @param value - value of application type being used
     */
    public static void setApplicationType(String value) {
        Logger.logComment(String.format("Platform is set to: %s", value));
        applicationType.set(value);
    }

    /**
     * Get Application type
     *
     * @return application type
     */
    public static String getApplicationType() {
        return applicationType.get();
    }

    /**
     * Debit Card Data Index to use for execution
     *
     * @param index - integer index
     */
    public void setDebitCardDataIndexToUse(Integer index) throws Exception {
        if (index >= getDebitCardList().size()) {
            if (index != 0) {
                Logger.logWarning(String.format("Data Index requested is %d, but we only have %d debit cards provided in test data. Note - index to be 1 less than size", index, getDebitCardList().size()));
                throw new Exception(String.format("Data Index requested is %d, but we only have %d debit cards provided in test data. Note - index to be 1 less than size", index, getDebitCardList().size()));
            }
        }
        debitCardDataIndexInUse.set(index);
    }

    /**
     * Get value of current Debit Card Data Index in use
     *
     * @return
     */
    public static Integer getDebitCardDataIndexInUse() {
        return debitCardDataIndexInUse.get();
    }

    /**
     * Credit Card Data Index to use for execution
     *
     * @param index - integer index
     */
    public void setCreditCardDataIndexToUse(Integer index) throws Exception {
        if (index >= getCreditCardList().size()) {
            if (index != 0) {
                Logger.logWarning(String.format("Data Index requested is %d, but we only have %d credit cards provided in test data. Note - index to be 1 less than size", index, getCreditCardList().size()));
                throw new Exception(String.format("Data Index requested is %d, but we only have %d credit cards provided in test data. Note - index to be 1 less than size", index, getCreditCardList().size()));
            }
        }
        creditCardDataIndexInUse.set(index);
    }

    /**
     * Get value of current Credit Card Data Index in use
     *
     * @return
     */
    public Integer getCreditCardDataIndexInUse() {
        return creditCardDataIndexInUse.get();
    }

    /**
     * Get Test Data details from System properties
     *
     * @return test data details from system properties
     * @throws Exception
     */
    private String[] getCardNumberFromProperties() throws Exception {
        String rawTestData = System.getProperty("testData");

        // Check basic validity of test data that is available via Bamboo Plan / System Properties
        try {
            if (rawTestData.length() < 16) {
                Logger.logWarning("Test Data seems to be inaccurate");
                throw new Exception("Test Data seems to be inaccurate");
            }
        } catch (Exception ex) {
            Logger.logWarning("No Test Data for execution");
            throw new Exception("No Test Data for execution");
        }

        return rawTestData.split(",");
    }

    /**
     * Get list of Debit Cards based on Retail or Small Business
     *
     * @return list of Debit Cards from test data
     * @throws Exception
     */
    private List<String> getTestDebitCardDetails() throws Exception {
        Logger.logAction("Get Debit cards list from Test Data");
        String[] rawTestData = getCardNumberFromProperties();

        List<String> debitCardsList = new ArrayList<>();

        for (String testData : rawTestData) {
            if (isDebitCardRetail(testData) || isDebitCardSB(testData)) {
                debitCardsList.add(testData);
            }
        }
        Logger.logComment(String.format("Test Debit Cards found - %s", debitCardsList));

        if (debitCardsList.isEmpty()) {
            Logger.logWarning("No Debit Cards available. Please provide Debit Cards for Testing.");
        }
        return debitCardsList;
    }

    /**
     * Get list of Credit Cards based on MC or Indigo
     *
     * @return list of Credit Cards from test data
     * @throws Exception
     */
    private List<String> getTestCreditCardDetails() throws Exception {
        Logger.logAction("Get Credit card from Test Data");
        String[] rawTestData = getCardNumberFromProperties();
        List<String> creditCardsList = new ArrayList<>();

        for (String testData : rawTestData) {
            if (isCreditCardMC(testData) || isCreditCardVI(testData)) {
                creditCardsList.add(testData);
            }
        }
        Logger.logComment(String.format("Test Credit Cards found - %s", creditCardsList));

        if (creditCardsList.isEmpty()) {
            Logger.logWarning("No Credit Cards available. Please provide Credit Cards for Testing.");
        }
        return creditCardsList;
    }

    /**
     * Get list of Debit cards used for Execution
     *
     * @return list of  debit cards
     * @throws Exception
     */
    private static List<String> getDebitCardList() throws Exception {
        return debitCardList;
    }

    /**
     * Get list of Credit cards used for Execution
     *
     * @return list of credit cards
     * @throws Exception
     */
    private List<String> getCreditCardList() throws Exception {
        return creditCardList;
    }

    /**
     * Get list of Debit Card Passwords
     *
     * @return list of debit card passwords
     * @throws Exception
     */
    private List<String> getDebitCardPasswordList() throws Exception {
        return debitCardPasswordList;
    }

    /**
     * Get list of Credit Card Passwords
     *
     * @return list of credit card passwords
     * @throws Exception
     */
    private List<String> getCreditCardPasswordList() throws Exception {
        return creditCardPasswordList;
    }

    /**
     * Get list of Account number linked to cards for Execution (To send / receive EMT's)
     *
     * @return list of account number
     * @throws Exception
     */
    private List<String> getAccountNumberList() throws Exception {
        return accountNumberList;
    }

    /**
     * Get list of Databases for Execution
     *
     * @return list of Databases
     * @throws Exception
     */
    private static List<String> getDataBaseNameList() throws Exception {
        return databaseList;
    }

    /**
     * Get Debit card to use for execution
     *
     * @return String Debit Card
     * @throws Exception
     */
    public static String getDebitCard() throws Exception {
        return getDebitCardList().get(getDebitCardDataIndexInUse());
    }

    /**
     * Get Credit card to use for execution
     *
     * @return String Credit Card
     * @throws Exception
     */
    public String getCreditCard() throws Exception {
        return getCreditCardList().get(getCreditCardDataIndexInUse());
    }

    /**
     * Get Debit Card password in use
     *
     * @return Debit card password used for execution
     * @throws Exception
     */
    public String getDebitCardPassword() throws Exception {
        return getDebitCardPasswordList().get(getDebitCardDataIndexInUse());
    }

    /**
     * Get Credit Card password in use
     *
     * @return Credit card password used for execution
     * @throws Exception
     */
    public String getCreditCardPassword() throws Exception {
        return getCreditCardPasswordList().get(getCreditCardDataIndexInUse());
    }

    /**
     * Get Account number linked to cards for Execution (To send / receive EMT's)
     *
     * @return String account number
     * @throws Exception
     */
    public String getAccountNumber() throws Exception {
        return getAccountNumberList().get(getDebitCardDataIndexInUse());
    }

    /**
     * Get Database Name for Execution
     *
     * @return String account number
     * @throws Exception
     */
    public static String getDataBaseName() throws Exception {
        return getDataBaseNameList().get(getDebitCardDataIndexInUse());
    }

    /**
     * Get Transit Number of account
     *
     * @param account complete account number
     * @return transit number
     * @throws Exception
     */
    public String getTransitNumber(String account) throws Exception {
        if (account.length() > 12) {
            throw new Exception(String.format("Account length or format doesn't match, please check - %s", account));
        }
        if (account.length() == 12) {
            account = new StringBuilder(account).deleteCharAt(4).toString();
        }
        return account.substring(0, 4);
    }

    /**
     * Get Account Number excluding transit number
     *
     * @param account complete account number
     * @return Account Number excluding transit number
     * @throws Exception
     */
    public String getAccountNumber(String account) throws Exception {
        if (account.length() > 12) {
            throw new Exception(String.format("Account length or format doesn't match, please check - %s", account));
        }
        if (account.length() == 12) {
            account = account.substring(1);
        }
        return account.substring(4);
    }

    /**
     * Get Biller ID to be used for execution
     *
     * @return Biller ID
     * @throws Exception
     */
    public static String getBillerID() throws Exception {
        return getDataFromExcel(Worksheet.billPayment, "BillerID");
    }

    /**
     * Get Nick Name to be used for execution
     *
     * @return Nick Name
     * @throws Exception
     */
    public static String getNickName() throws Exception {
        return getDataFromExcel(Worksheet.billPayment, "NickName");
    }

    /**
     * Get Account Number to be used for execution
     *
     * @return Account Number
     * @throws Exception
     */
    public static String getBillerAccountNumber() throws Exception {
        return getDataFromExcel(Worksheet.billPayment, "AccountNumber");
    }

    /**
     * Get Masked Flag
     *
     * @return boolean masked flag
     * @throws Exception
     */
    public static boolean isBillerMasked() throws Exception {
        if (getDataFromExcel(Worksheet.billPayment, "Masked").equalsIgnoreCase("true")) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Get Account Name to be used for execution
     *
     * @return Account Name
     * @throws Exception
     */
    public static String getBillerAccountName() throws Exception {
        return getDataFromExcel(Worksheet.billPayment, "AccountName");
    }

    /**
     * Get Account Name to be used for execution
     *
     * @return Account Name
     * @throws Exception
     */
    public static String getBillerAccountNameFR() throws Exception {
        return getDataFromExcel(Worksheet.billPayment, "AccountNameFrench");
    }

    /**
     * Get Amount to be used for execution
     *
     * @return Amount
     * @throws Exception
     */
    public static String getAmount() throws Exception {
        return getDataFromExcel(Worksheet.billPayment, "Amount");
    }

    /**
     * Get another debit card for eTransfer to Receive or FulFill.
     *
     * @return String another debit card number
     * @throws Exception
     */
    public static String getAnotherCardNumberForETransfer() throws Exception {
        return getDataFromExcel(Worksheet.eTransfer, "anotherDebitCard");
    }

    /**
     * Get another debit card password for eTransfer to Receive or FulFill.
     *
     * @return String another debit card password
     * @throws Exception
     */
    public static String getAnotherCardPasswordForETransfer() throws Exception {
        return getDataFromExcel(Worksheet.eTransfer, "anotherDebitCardPassword");
    }

    /**
     * Get the number of times we want to receive Q&A EMT tranasctions
     *
     * @return int count of number of transactions
     * @throws Exception
     */
    public static int getReceiveCountForEMT() throws Exception {
        return new BigDecimal(getDataFromExcel(Worksheet.eTransfer, "receiveCount")).intValue();
    }

    /**
     * Get list of EMT receive payment reference numbers - comma separated in data sheet
     *
     * @return List of String payment reference numbers
     * @throws Exception
     */
    public static List<String> getListOfPaymentReferenceNumbersForReceiveEMT() throws Exception {
        String commaSeparatedRefNum = getDataFromExcel(Worksheet.eTransfer, "paymentReferences");
        commaSeparatedRefNum = commaSeparatedRefNum.replace(" ", "");
        return Arrays.asList(commaSeparatedRefNum.split(","));
    }

    /**
     * Get Disputable Transaction Name
     *
     * @return Transaction Name
     * @throws Exception
     */
    public static String getDisputableTransactionName(boolean getDisputable) throws Exception {
        if (getDisputable)
            return getDataFromExcel(Worksheet.disputeCharge, "TransactionName");
        else
            return getDataFromExcel(Worksheet.disputeCharge, "NonDisputableTransactionName");
    }

    /**
     * Get Disputable Transaction Credit Card Charged
     *
     * @return Charged Credit Card last 4 digits from data sheet , if not found get linkedCardNumberToClick last 4 digits card
     * @throws Exception
     */
    public static String getDisputableTransactionChargedCreditCardLast4Digits() throws Exception {
        try {
            if (getDataFromExcel(Worksheet.disputeCharge, "CrediCardChargedLast4Digits").length() < 1) {
                return getLast4Characters(AutomationData.getLinkedCardNumberToClick());
            } else {
                return getDataFromExcel(Worksheet.disputeCharge, "CrediCardChargedLast4Digits");
            }
        } catch (Exception e) {
            Logger.logComment("could not find excel sheet column CrediCardChargedLast4Digits, getting linkedCardNumberToClick last 4 digits card");
            return getLast4Characters(AutomationData.getLinkedCardNumberToClick());
        }
    }

    /**
     * Get the Fake Data object
     *
     * @return faker object
     * @throws Exception
     */
    public static Faker getFakeData() {
        return new Faker();
    }

    public static String generateRandomPassword() {
        return AutomationData.getFakeData().bothify("??", true) + AutomationData.getFakeData().letterify("????????") + AutomationData.getFakeData().number().digits(10) + "!";
    }

    /**
     * Setting currentExecutingCard with card
     *
     * @throws Exception
     */
    public static void setCurrentCard(String card) throws Exception {
        Logger.logComment(String.format("Setting CurrentCard to : %s", card));
        currentExecutingCard.set(card);
    }

    /**
     * Getting currentExecutingCard value at the time of execution
     *
     * @throws Exception
     */
    public static String getCurrentCard() throws Exception {
        return currentExecutingCard.get();
    }

    /**
     * Re-setting currentExecutingCard to null
     *
     * @throws Exception
     */
    public static void resetCurrentCard() {
        Logger.logComment(String.format("Re-Setting CurrentExecutingCard to null"));
        currentExecutingCard.set(null);
    }

    public static String randomDataGenerator(String whatType) {
        Faker caFaker;
        String state;
        String result = null;
        if (LocaleWeb.isFrench()) {
            caFaker = new Faker(new Locale("fr-CA"));
            state = "QC";
        } else {
            caFaker = new Faker(new Locale("en-CA"));
            state = "ON";
        }
        switch (whatType) {
            case "authUserAddress":
                result = String.format("%s|%s|%s|%s|%s|%s|%s|%s|%s|%s",
                        caFaker.name().firstName(),
                        caFaker.bothify("?"),
                        caFaker.name().lastName(),
                        caFaker.numerify("##########"),
                        caFaker.address().buildingNumber(),
                        caFaker.numerify("##"),
                        caFaker.address().streetName(),
                        caFaker.address().city(),
                        state,
                        caFaker.address().zipCode().replaceAll(" ", ""));
                break;
            case "state":
                result = state;
                break;
            case "referenceNumber":
                result = caFaker.bothify("?###??#");
                break;
            case "account":
                result = caFaker.numerify("########");
                break;
            case "strDate":
                Random random = new Random();
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                long randomDay = random.nextInt(31);
                result = LocalDate.now().minusDays(randomDay).format(dtf);
                break;
            case "personName":
                result = String.format("%s|%s|%s|",
                        caFaker.name().firstName(),
                        caFaker.bothify("?"),
                        caFaker.name().lastName());
                break;
            default:
                break;
        }
        return result;
    }

    public static HashMap randomCustomerAddress() {
        Faker caFaker;
        String state;
        HashMap result = new HashMap();
        // TODO to uncomment when https://jira.bmogc.net/browse/BDBN-6463 is fixed
//        if (LocaleWeb.isFrench()) {
//            caFaker = new Faker(new Locale("fr-CA"));
//            state = "QC";
//        } else {
        caFaker = new Faker(new Locale("en-CA"));
        state = "ON";
//        }
        result.put(ProfileCustomerAddress.firstName, caFaker.name().firstName().toUpperCase());
        result.put(ProfileCustomerAddress.initial, caFaker.bothify("?").toUpperCase());
        result.put(ProfileCustomerAddress.lastName, caFaker.name().lastName().toUpperCase());
        result.put(ProfileCustomerAddress.homePhone, caFaker.numerify("##########"));
        result.put(ProfileCustomerAddress.streetNumber, caFaker.address().buildingNumber());
        result.put(ProfileCustomerAddress.streetName, caFaker.address().streetName().toUpperCase());
        result.put(ProfileCustomerAddress.apartmentSuiteNumber, caFaker.numerify("##"));
        result.put(ProfileCustomerAddress.city, caFaker.address().city().toUpperCase());
        result.put(ProfileCustomerAddress.province, state.toUpperCase());
        result.put(ProfileCustomerAddress.postal, caFaker.address().zipCode().replaceAll(" ", "").toUpperCase());
        return result;
    }

    /**
     * Find duplicates in list and return duplicate items as a set
     *
     * @param itemList list to check duplicates in
     * @return set of duplicates
     * @throws Exception
     */
    private Set<String> findDuplicates(List<String> itemList) throws Exception {
        final Set<String> duplicateSet = new HashSet<>();
        final Set<String> tempSet = new HashSet<>();
        for (String yourInt : itemList) {
            if (!tempSet.add(yourInt)) {
                duplicateSet.add(yourInt);
            }
        }
        return duplicateSet;
    }

    /**
     * Get list of Card Numbers from test data
     *
     * @param testData            - raw test data
     * @param isDataFormatCorrect - if true check data format, if false do not check format
     * @return - list of card numbers
     * @throws Exception
     */
    private List<String> getCardNumberList(List<String> testData, boolean isDataFormatCorrect) throws Exception {
        Logger.logAction(String.format("Getting Card Numbers from raw test data '%s' and check for data format '%s'", testData, isDataFormatCorrect));

        List<String> cardNumbersList = new ArrayList<>();
        for (String data : testData) {
            String cardNumber = data.split("/")[0];
            if (isDataFormatCorrect) {
                if (cardNumber.length() != 16) {
                    Logger.logWarning(String.format("Card Number appears to be Invalid, its length is NOT correct - %s", cardNumber));
                    throw new Exception(String.format("Card Number appears to be Invalid, its length is NOT correct - %s", cardNumber));
                }
            }
            cardNumbersList.add(cardNumber);
        }

        // Check for duplicates in test data set
        Set<String> duplicateSet = findDuplicates(cardNumbersList);
        if (!duplicateSet.isEmpty()) {
            Logger.logWarning(String.format("Card Number/s found as Duplicates in test data: %s", duplicateSet));
            throw new Exception((String.format("Card Number/s found as Duplicates in test data: %s", duplicateSet)));
        }
        return cardNumbersList;
    }

    /**
     * Get Password from test data
     *
     * @param testData            - raw test data
     * @param isDataFormatCorrect - if true check data format, if false do not check format
     * @return - list of passwords
     * @throws Exception
     */
    private List<String> getPasswordList(List<String> testData, boolean isDataFormatCorrect) throws Exception {
        Logger.logAction(String.format("Getting Card Passwords from raw test data '%s' and check for data format '%s'", testData, isDataFormatCorrect));

        List<String> passwordsList = new ArrayList<>();
        for (String data : testData) {
            String password = data.split("/")[1];
            if (isDataFormatCorrect) {
                if (password.length() < 8) {
                    Logger.logWarning(String.format("Password appears to be Invalid, its length is NOT correct - %s", password));
                    throw new Exception(String.format("Password appears to be Invalid, its length is NOT correct - %s", password));
                }
            }
            passwordsList.add(password);
        }
        return passwordsList;
    }

    /**
     * Get Database from test data
     *
     * @param testData            - raw test data
     * @param isDataFormatCorrect - if true check data format, if false do not check format
     * @return - list of database Names OLBQ1,OLBQ2 etc.
     * @throws Exception
     */
    private List<String> getDatabaseList(List<String> testData, boolean isDataFormatCorrect) throws Exception {
        Logger.logAction(String.format("Getting database name from raw test data '%s' and check for data format '%s'", testData, isDataFormatCorrect));

        List<String> databaseList = new ArrayList<>();
        for (String data : testData) {
            String databaseName = data.split("/")[2];
            if (isDataFormatCorrect) {
                if (databaseName.length() < 5) {
                    Logger.logWarning(String.format("Database name appears to be Invalid, its length is NOT correct - %s", databaseName));
                    throw new Exception(String.format("database name appears to be Invalid, its length is NOT correct - %s", databaseName));
                }
            }
            databaseList.add(databaseName);
        }
        return databaseList;
    }

    /**
     * Get list of Account Number from test data
     *
     * @param testData            - list of raw test data
     * @param isDataFormatCorrect - if true check data format, if false do not check format
     * @return - list of account number
     * @throws Exception
     */
    private List<String> getAccountNumberList(List<String> testData, boolean isDataFormatCorrect) throws Exception {
        Logger.logAction(String.format("Getting Account Number from raw test data '%s' and check for data format '%s'", testData, isDataFormatCorrect));

        List<String> accountNumbersList = new ArrayList<>();
        for (String data : testData) {
            try {
                String accountNumber = data.split("/")[2];
                if (isDataFormatCorrect) {
                    if (accountNumber.length() < 11) {
                        Logger.logWarning(String.format("Account Number appears to be Invalid, its length is NOT correct - %s", accountNumber));
                        throw new Exception(String.format("Account Number appears to be Invalid, its length is NOT correct - %s", accountNumber));
                    }
                }
                accountNumbersList.add(accountNumber);
            } catch (ArrayIndexOutOfBoundsException ex) {
                Logger.logWarning(String.format("Account Number NOT specified for : %s", data.split("/")[0]));
            }
        }
        return accountNumbersList;
    }


    /**
     * To check if card number used is a Debit Card Retail or not
     *
     * @param cardNumber card number to check
     * @return true if Debit card Retail, else false
     * @throws Exception
     */
    public static boolean isDebitCardRetail(String cardNumber) throws Exception {
        return Stream.of(CardBin.Debit_Retail).anyMatch(cardNumber::startsWith);
    }

    /**
     * To check if card number used is a Debit Card Small Business or not
     *
     * @param cardNumber card number to check
     * @return true if Debit card Small Business, else false
     * @throws Exception
     */
    public static boolean isDebitCardSB(String cardNumber) throws Exception {
        return Stream.of(CardBin.Debit_SB).anyMatch(cardNumber::startsWith);
    }

    /**
     * To check if card number used is a Credit Card Small Business or not
     *
     * @param cardNumber card number to check
     * @return true if Credit card Small Business, else false
     * @throws Exception
     */
    public static boolean isCreditCardSB(String cardNumber) throws Exception {
        return Stream.of(CardBin.CreditCard_SB).anyMatch(cardNumber::startsWith);
    }

    /**
     * To check if card number used is a Credit Card MC or not
     *
     * @param cardNumber card number to check
     * @return true if Credit card MC, else false
     * @throws Exception
     */
    public static boolean isCreditCardMC(String cardNumber) throws Exception {
        return Stream.of(CardBin.CreditCard_MC).anyMatch(cardNumber::startsWith);
    }

    /**
     * To check if card number used is a Credit Card Indigo or not
     *
     * @param cardNumber card number to check
     * @return true if Credit card Indigo, else false
     * @throws Exception
     */
    public static boolean isCreditCardVI(String cardNumber) throws Exception {
        return Stream.of(CardBin.CreditCard_VI).anyMatch(cardNumber::startsWith);
    }

    /**
     * To check if card number used is a Credit Card Dinners or not
     *
     * @param cardNumber card number to check
     * @return true if Credit card Dinners, else false
     * @throws Exception
     */
    public static boolean isCreditCardDinners(String cardNumber) throws Exception {
        return Stream.of(CardBin.CreditCard_Dinners).anyMatch(cardNumber::startsWith);
    }

    /**
     * To check if card number is a Debit Card
     *
     * @param cardNumber - card number
     * @return true if Debit card, else false
     * @throws Exception
     */
    public static boolean isDebitCard(String cardNumber) throws Exception {
        return (isDebitCardRetail(cardNumber) || isDebitCardSB(cardNumber));
    }

    /**
     * To check if card number is Credit Card
     *
     * @param cardNumber - card number
     * @return true if Credit card, else false
     * @throws Exception
     */
    public static boolean isCreditCard(String cardNumber) throws Exception {
        return (isCreditCardMC(cardNumber) || isCreditCardVI(cardNumber));
    }

    /**
     * Return true if it is a dataLoad execution or false if it is a test execution
     *
     * @return
     */
    public static boolean isDataLoad() {
        return System.getProperty("dataLoad").equals("true");
    }

    // Class to hold variables and methods related to test environments
    public static class Environments {

        public static String[] mWebProdPartialEnv = {"m2", "bcc", "scc"};
        public static String production = "prod";
        // isProdExecution NOT to be initialized here. To be initialized in the isProd() method ONLY
        private static Boolean isProdExecution;

        // Valid Web Environments to be given via CI parameters
        public static String[] validDIT = {"dit1", "dit2"};
        public static String[] validSIT = {"qa1", "qa2", "qa3", "qa4", "qa5", "qa6", "qa7", "qa8"};
        public static String[] validProd = {"bcc", "scc", "prod"};
        public static String[] validBlueProd = {"bluebcc", "bluescc", "blueprod"};
        public static String[] validGreenProd = {"greenbcc", "greenscc", "greenprod"};
        public static String[] validBlueSIT = {"blueqa1", "blueqa2", "blueqa3", "blueqa4", "blueqa5", "blueqa6"};
        public static String[] validGreenSIT = {"greenqa1", "greenqa2", "greenqa3", "greenqa4", "greenqa5", "greenqa6"};
        public static String[] validGSS = {"qa12", "qa34", "qa56"};
        public static String[] validBlueGSS = {"blueqa12", "blueqa34", "blueqa56"};
        public static String[] validGreenGSS = {"greenqa12", "greenqa34", "greenqa56"};


        /**
         * This is map for the QA environment and it corresponding app properties backend environment
         */
        public static Map<String, String> environmentToAppPropertiesMap = ImmutableMap.<String, String>builder()
                .put("qa12", "qa1")
                .put("qa34", "qa3")
                .put("qa56", "qa5")
                .put("qa78", "qa7")
                .put("prod", "prod")
                .put("bcc", "prod")
                .put("scc", "prod")
                .build();

        /**
         * Gets Web application environment via property - webEnv
         *
         * @return lowercase webEnv if available, else 'webEnv - not available'
         */
        public static String getWebEnv() {
            try {
                return System.getProperty("webEnv").toLowerCase();
            } catch (Exception ex) {
                return "webEnv - not available";
            }
        }

        /**
         * Gets Mobile Web application environment via property - webEnv
         *
         * @return lowercase webEnv if available, else 'mwebEnv - not available'
         */
        public static String getMWebEnv() {
            try {
                return System.getProperty("mwebEnv").toLowerCase();
            } catch (Exception ex) {
                return "mwebEnv - not available";
            }
        }

        /**
         * Get a single array of all valid Web environemnts
         *
         * @return array
         */
        public static String[] getValidWebEnvironments() {
            return mergeStringArrays(validDIT, validSIT, validGSS);
        }

        /**
         * Check if Web DIT
         *
         * @return true if DIT
         */
        public static boolean isWebDIT() {
            return Arrays.asList(validDIT).contains(getWebEnv());
        }

        /**
         * Check if Web SIT
         *
         * @return true if SIT
         */
        public static boolean isWebSIT() {
            return Arrays.asList(validSIT).contains(getWebEnv());
        }

        /**
         * Check if Web GSS
         *
         * @return true if GSS
         */
        public static boolean isWebGSS() {
            return Arrays.asList(mergeStringArrays(validGSS, validBlueGSS, validGreenGSS)).contains(getWebEnv());
        }

        /**
         * Check if Web PROD
         *
         * @return true if PROD
         */
        public static boolean isWebPROD() {
            return Arrays.asList(mergeStringArrays(validProd, validBlueProd, validGreenProd)).contains(getWebEnv());
        }

        /**
         * Check if Web valid environments
         *
         * @return true if valid, else false
         */
        public static boolean isWebValid() {
            return (isWebDIT() || isWebSIT() || isWebGreen() || isWebBlue() || isWebGSS() || isWebPROD());
        }

        /**
         * Check if Web Blue
         *
         * @return true if Blue
         */
        public static boolean isWebBlue() {
            return Arrays.asList(validBlueSIT).contains(getWebEnv());
        }

        /**
         * Check if Web Green
         *
         * @return true if Green
         */
        public static boolean isWebGreen() {
            return Arrays.asList(validGreenSIT).contains(getWebEnv());
        }

        /**
         * Check if GSS Web Blue
         *
         * @return true if GSS Web Blue
         */
        public static boolean isWebBlueGSS() {
            return Arrays.asList(validBlueGSS).contains(getWebEnv());
        }

        /**
         * Check if GSS Web Green
         *
         * @return true if GSS Web Green
         */
        public static boolean isWebGreenGSS() {
            return Arrays.asList(validGreenGSS).contains(getWebEnv());
        }

        /**
         * Check if MWeb DIT
         *
         * @return true if DIT
         */
        public static boolean isMWebDIT() {
            return Arrays.asList(validDIT).contains(getMWebEnv());
        }

        /**
         * Check if MWeb SIT
         *
         * @return true if SIT
         */
        public static boolean isMWebSIT() {
            return Arrays.asList(validSIT).contains(getMWebEnv());
        }

        /**
         * Check if MWeb PROD
         *
         * @return true if PROD
         */
        public static boolean isMWebPROD() {
            return Arrays.asList(validProd).contains(getMWebEnv());
        }

        /**
         * Check if MWeb valid environments
         *
         * @return true if valid, else false
         */
        public static boolean isMWebValid() {
            return (isMWebDIT() || isMWebSIT() || isMWebPROD());
        }

        /**
         * To check if Production environment
         *
         * @return true if Production, false if Non Prod
         */
        public static boolean isProd() {
            try {
                if (isProdExecution) {
                    return true;
                }
            } catch (Exception ex) {
                // isProdExecution - NOT initialized by default. We initialize it here once only to avoid calling System.properties
                isProdExecution = isWebPROD() || isMWebPROD() || (getSITEnv().equalsIgnoreCase("Prod"));
            }
            return isProdExecution;
        }

        /**
         * Get Backend env e.g SIT1/2/3 ... or Prod. Value of 'testSIT_Env' property
         *
         * @return value of 'testSIT_Env' property
         */
        public static String getSITEnv() {
            return System.getProperty("testSIT_Env");
        }


        /**
         * Get Mobile Web environment to test from system properties
         *
         * @return Mobile Web test environment url
         * @throws Exception
         */
        public static String getMobileWebEnvironment() throws Exception {
            Logger.logAction("Getting Mobile Web test environment via System Properties");
            String env = getMWebEnv();
            try {
                if (isMWebValid()) {
                    Logger.logComment(String.format("Mobile Web Execution will be using '%s' Environment", env));
                } else {
                    Logger.logWarning(String.format("Mobile Web Environment provided is NOT supported: %s. Supported Environments: %s", env, Arrays.toString(validDIT) + Arrays.toString(validSIT) + Arrays.toString(validProd)));
                    throw new Exception(String.format("Mobile Web Environment provided is NOT supported: %s", env));
                }
                String mwebEnvironment;
                if (env.equalsIgnoreCase(validDIT[0])) {
                    Logger.logComment("Executing in Mobile Web DIT 1 environment");
                    throw new Exception("DIT environment for Mobile Web is NOT yet available");
                } else if (env.equalsIgnoreCase(validDIT[1])) {
                    Logger.logComment("Executing in Mobile Web DIT 2 environment");
                    throw new Exception("DIT environment for Mobile Web is NOT yet available");
                } else if (env.equalsIgnoreCase(validProd[0])) {
                    Logger.logComment("Executing in Mobile Web Prod BCC environment");
                    mwebEnvironment = "https://mobilebcc.bmo.com/";
                } else if (env.equalsIgnoreCase(validProd[1])) {
                    Logger.logComment("Executing in Mobile Web Prod SCC environment");
                    mwebEnvironment = "https://mobilescc.bmo.com/";
                } else if (env.equalsIgnoreCase(validProd[2])) {
                    Logger.logComment("Executing in Mobile Web Prod environment");
                    mwebEnvironment = "https://mobile2.bmo.com/";
                } else {
                    Logger.logComment("Executing in Mobile Web SIT environment");
                    mwebEnvironment = String.format("https://mobile%s.qa.bmo.com/", env.substring(2));
                }
                Logger.logComment(String.format("Mobile Web URL: %s", mwebEnvironment));
                return mwebEnvironment;
            } catch (Exception ex) {
                Logger.logWarning(String.format("Error - Unable to configure Mobile Web environment: %s", env));
                throw new Exception(String.format("Error - Unable to configure Mobile Web environment: %s", env));
            }
        }

        /**
         * Get OLB environment to test from system properties
         *
         * @return OLB test environment url
         * @throws Exception
         */
        static String getOLBEnvironment() throws Exception {
            Logger.logAction("Getting OLB test environment via System Properties");
            String env = System.getProperty("olbEnv");
            String[] validEnvironments = {"qa1", "qa2", "qa3", "qa4", "qa5", "qa6", "qa8"};
            try {
                if (Arrays.asList(validEnvironments).contains(env.toLowerCase())) {
                    Logger.logComment(String.format("OLB Execution will be using '%s' Environment", env));
                } else {
                    Logger.logWarning(String.format("OLB Environment provided is NOT supported: %s. Supported Environments: %s", env, validEnvironments));
                    throw new Exception(String.format("OLB Environment provided is NOT supported: %s", env));
                }
                // Need to use user id and password (netlanding, icqauser) in order to launch the olb url for some environments such as OLB QA8.
                String olbEnvironment = String.format("https://netlanding:icqauser@www.olb-%s.dev.bmo.com/onlinebanking/cgi-bin/netbnx/NBmain", env);
                Logger.logComment(String.format("OLB URL: %s", olbEnvironment));
                return olbEnvironment;
            } catch (Exception ex) {
                Logger.logWarning(String.format("Error - Unable to configure OLB environment: %s", env));
                throw new Exception(String.format("Error - Unable to configure OLB environment: %s", env));
            }
        }

        /**
         * Get Self Reg Environment to test from system properties
         *
         * @return Self Reg Web test environment url
         * @throws Exception
         */
        public static String getSelfRegEnvironment() throws Exception {
            String env = getSITEnv();
            String selfRegEnvironment = String.format("https://www.bmo.qa%s.bmo.com", env.split("SIT")[1]);
            return selfRegEnvironment;
        }

        /**
         * Get CDB Web environment to test from system properties
         *
         * @return CDB Web test environment url
         * @throws Exception
         */
        public static String getWebEnvironment() throws Exception {
            Logger.logAction("Getting CDB Web test environment via System Properties");
            String env = getWebEnv();
            try {
                if (isWebValid()) {
                    Logger.logComment(String.format("CDB Web Execution will be using '%s' Environment", env));
                } else {
                    Logger.logWarning(String.format("CDB Web Environment provided is NOT supported: %s. Supported Environments: %s", env, Arrays.toString(validDIT) + Arrays.toString(validSIT) + Arrays.toString(validGSS)
                            + Arrays.toString(validGreenSIT) + Arrays.toString(validBlueSIT) + Arrays.toString(validBlueGSS) + Arrays.toString(validGreenGSS)));
                    throw new Exception(String.format("CDB Web Environment provided is NOT supported: %s", env));
                }
                String webEnvironment;
                if (env.equalsIgnoreCase(validDIT[0])) {
                    Logger.logComment("Executing in Web DIT 1 environment");
                    webEnvironment = "https://10.193.42.31/banking/resources/login";
                } else if (env.equalsIgnoreCase(validDIT[1])) {
                    Logger.logComment("Executing in Web DIT 2 environment");
                    webEnvironment = "https://10.193.42.32/banking/digital/login";
                } else if (isWebGSS()) {
                    if (isWebBlueGSS()) {
                        env = env.replace("blue", "");
                        Logger.logComment("Executing in Web GSS Blue environment");
                        webEnvironment = String.format("https://blue.www.olb-gss-%s.dev.bmo.com/banking/digital/login", env);
                    } else if (isWebGreenGSS()) {
                        env = env.replace("green", "");
                        Logger.logComment("Executing in Web GSS Green environment");
                        webEnvironment = String.format("https://green.www.olb-gss-%s.dev.bmo.com/banking/digital/login", env);
                    } else {
                        Logger.logComment("Executing in Web GSS SIT environment");
                        webEnvironment = String.format("https://www.olb-gss-%s.dev.bmo.com/banking/digital/login", env);
                    }
                } else if (env.equalsIgnoreCase(validProd[0])) {
                    Logger.logComment("Executing in Web Prod BCC environment");
                    webEnvironment = "https://www13.bmo.com/banking/digital/login";
                } else if (env.equalsIgnoreCase(validProd[1])) {
                    Logger.logComment("Executing in Web Prod SCC environment");
                    webEnvironment = "https://www12.bmo.com/banking/digital/login";
                } else if (env.equalsIgnoreCase(validProd[2])) {
                    Logger.logComment("Executing in Web Prod www1. environment");
                    webEnvironment = getMainProdURL();
                } else if (env.equalsIgnoreCase(validGreenProd[0])) {
                    Logger.logComment("Executing in Web Prod Green BCC environment");
                    webEnvironment = "https://green.www13.bmo.com/banking/digital/login";
                } else if (env.equalsIgnoreCase(validGreenProd[1])) {
                    Logger.logComment("Executing in Web Prod Green SCC environment");
                    webEnvironment = "https://green.www12.bmo.com/banking/digital/login";
                } else if (env.equalsIgnoreCase(validGreenProd[2])) {
                    Logger.logComment("Executing in Web Green Prod environment");
                    webEnvironment = "https://green.www1.bmo.com/banking/digital/login";
                } else if (env.equalsIgnoreCase(validBlueProd[0])) {
                    Logger.logComment("Executing in Web Prod Blue BCC environment");
                    webEnvironment = "https://blue.www13.bmo.com/banking/digital/login";
                } else if (env.equalsIgnoreCase(validBlueProd[1])) {
                    Logger.logComment("Executing in Web Prod Blue SCC environment");
                    webEnvironment = "https://blue.www12.bmo.com/banking/digital/login";
                } else if (env.equalsIgnoreCase(validBlueProd[2])) {
                    Logger.logComment("Executing in Web Prod Blue environment");
                    webEnvironment = "https://blue.www1.bmo.com/banking/digital/login";
                } else {
                    if (isWebBlue()) {
                        Logger.logComment("Executing in Web Blue SIT environment");
                        env = env.replace("blue", "");
                        webEnvironment = String.format("https://blue.www.olb-%s.dev.bmo.com/banking/digital/login", env);
                    } else if (isWebGreen()) {
                        Logger.logComment("Executing in Web Green SIT environment");
                        env = env.replace("green", "");
                        webEnvironment = String.format("https://green.www.olb-%s.dev.bmo.com/banking/digital/login", env);
                    } else {
                        Logger.logComment("Executing in Web SIT environment");
                        webEnvironment = String.format("https://www.olb-%s.dev.bmo.com/banking/digital/login", env);
                    }
                }
                Logger.logComment(String.format("CDB Web URL: %s", webEnvironment));
                return webEnvironment;
            } catch (Exception ex) {
                Logger.logWarning(String.format("Error - Unable to configure CDB Web environment: %s", env));
                throw new Exception(String.format("Error - Unable to configure CDB Web environment: %s", env));
            }
        }

        /**
         * Get CDB Web Deeplink environment url to deeplink flows
         *
         * @param deeplinkFlowPrefix
         * @param token
         * @return CDB Web test environment url
         * @throws Exception
         */
        public static String getDeepLinkWebEnvironmentURL(String deeplinkFlowPrefix, String token) throws Exception {
            String navigationURL = "";
            String env = getWebEnv();
            if (isWebGSS()) {
                env = env.replace("green", "").replace("blue", "");
                if ((isWebGreenGSS())) {
                    navigationURL = String.format("https://green.www.olb-gss-%s.dev.bmo.com/banking/servlet/SigninRequestManager?%s=%s", env, deeplinkFlowPrefix, token);
                } else if ((isWebBlueGSS())) {
                    navigationURL = String.format("https://blue.www.olb-gss-%s.dev.bmo.com/banking/servlet/SigninRequestManager?%s=%s", env, deeplinkFlowPrefix, token);
                } else {
                    navigationURL = String.format("https://www.olb-gss-%s.dev.bmo.com/banking/servlet/SigninRequestManager?%s=%s", env, deeplinkFlowPrefix, token);
                }
            } else if (isWebPROD()) {
                if (env.equalsIgnoreCase(validProd[0])) {
                    Logger.logComment("Executing in Web Prod BCC environment");
                    navigationURL = String.format("https://www13.bmo.com/banking/servlet/SigninRequestManager?%s=%s", deeplinkFlowPrefix, token);
                } else if (env.equalsIgnoreCase(validProd[1])) {
                    Logger.logComment("Executing in Web Prod SCC environment");
                    navigationURL = String.format("https://www12.bmo.com/banking/servlet/SigninRequestManager?%s=%s", deeplinkFlowPrefix, token);
                } else if (env.equalsIgnoreCase(validProd[2])) {
                    Logger.logComment("Executing in Web Prod www1. environment");
                    navigationURL = String.format("https://www1.bmo.com/banking/servlet/SigninRequestManager?%s=%s", deeplinkFlowPrefix, token);
                } else if (env.equalsIgnoreCase(validGreenProd[0])) {
                    Logger.logComment("Executing in Web Prod Green BCC environment");
                    navigationURL = String.format("https://green.www13.bmo.com/banking/servlet/SigninRequestManager?%s=%s", deeplinkFlowPrefix, token);
                } else if (env.equalsIgnoreCase(validGreenProd[1])) {
                    Logger.logComment("Executing in Web Prod Green SCC environment");
                    navigationURL = String.format("https://green.www12.bmo.com/banking/servlet/SigninRequestManager?%s=%s", deeplinkFlowPrefix, token);
                } else if (env.equalsIgnoreCase(validGreenProd[2])) {
                    Logger.logComment("Executing in Web Green Prod environment");
                    navigationURL = String.format("https://green.www1.bmo.com/banking/servlet/SigninRequestManager?%s=%s", deeplinkFlowPrefix, token);
                } else if (env.equalsIgnoreCase(validBlueProd[0])) {
                    Logger.logComment("Executing in Web Prod Blue BCC environment");
                    navigationURL = String.format("https://blue.www13.bmo.com/banking/servlet/SigninRequestManager?%s=%s", deeplinkFlowPrefix, token);
                } else if (env.equalsIgnoreCase(validBlueProd[1])) {
                    Logger.logComment("Executing in Web Prod Blue SCC environment");
                    navigationURL = String.format("https://blue.www12.bmo.com/banking/servlet/SigninRequestManager?%s=%s", deeplinkFlowPrefix, token);
                } else if (env.equalsIgnoreCase(validBlueProd[2])) {
                    Logger.logComment("Executing in Web Prod Blue environment");
                    navigationURL = String.format("https://blue.www1.bmo.com/banking/servlet/SigninRequestManager?%s=%s", deeplinkFlowPrefix, token);
                }
            } else {
                if (isWebGreen()) {
                    String tempEnv = env.replace("green","");
                    navigationURL = String.format("https://green.www.olb-%s.dev.bmo.com/banking/servlet/SigninRequestManager?%s=%s", tempEnv, deeplinkFlowPrefix, token);
                } else if (isWebBlue()) {
                    String tempEnv = env.replace("blue","");
                    navigationURL = String.format("https://blue.www.olb-%s.dev.bmo.com/banking/servlet/SigninRequestManager?%s=%s", tempEnv, deeplinkFlowPrefix, token);
                } else {
                    //is gray main URL NOT GSS.
                    navigationURL = String.format("https://www.olb-%s.dev.bmo.com/banking/servlet/SigninRequestManager?%s=%s", env, deeplinkFlowPrefix, token);
                }
            }
            if (LocaleBase.isFrench()) {
                navigationURL = String.format("%s&lang=fr", navigationURL);
            }
            return navigationURL;
        }

        /**
         * Get main PROD URL
         *
         * @return CDD Prod url
         * @throws Exception
         */
        public static String getMainProdURL() {
            return "https://www1.bmo.com/banking/digital/login";
        }

    }

    /**
     * Generic method to get time stamp based on desired format.
     * E.g formats "yyyy.MM.dd:HH.mm.ss", "yyyy-MMM-dd" etc
     *
     * @param format
     * @return
     */
    public static String getTimestamp(String format) {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setTimeZone(DefaultTimeZone);
        return sdf.format(new Timestamp(System.currentTimeMillis()));
    }

    /**
     * Get OS Name that kicked off execution
     *
     * @return OS name
     */
    public static String getRunMachineOS() {
        return System.getProperty("os.name").toLowerCase();
    }

    /**
     * Check if machine that kicked off run is Mac
     *
     * @return true if Mac else false
     */
    public static boolean isRunMachineMac() {
        return getRunMachineOS().contains(Platforms.mac);
    }

    /**
     * Check if machine that kicked off run is Windows
     *
     * @return true if Windows else false
     */
    public static boolean isRunMachineWindows() {
        return getRunMachineOS().contains(Platforms.windows);
    }

    /**
     * Check if machine that kicked off run is Linux
     *
     * @return true if Linux else false
     */
    public static boolean isRunMachineLinux() {
        return getRunMachineOS().contains(Platforms.linux);
    }

    /**
     * Get perfecto token used for execution
     *
     * @return perfecto token
     */
    public static String getPerfectoToken() {
        return System.getProperty("token");
    }

    /**
     * Get Linked Card to Click
     *
     * @return Credit card Number to Click
     * @throws Exception
     */
    public static String getLinkedCardNumberToClick() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "linkedCardToSelect");
    }

    /**
     * Get Linked Mortgage Account to Click
     *
     * @return Mortgage Account Number to Click
     * @throws Exception
     */
    public static String getLinkedMortgageAccountToClick() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "linkedMortgageAccountToSelect");
    }

    /**
     * Get BMO Investor Account to Click
     *
     * @return Investor Account Number to Click
     * @throws Exception
     */
    public static String getBMOInvestorLineAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "bmoInvestorLine");
    }

    /**
     * Get BMO RIO Account to Click
     *
     * @return BMO RIO Account Number to Click
     * @throws Exception
     */
    public static String getBMORIOAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "bmoInvestmentRIO");
    }

    /**
     * Get BMO Investor Account with Update password to Click
     *
     * @return Investor Account Number to Click
     * @throws Exception
     */
    public static String getBMOInvestorLineAccountWithUpdatePWD() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "bmoInvestorLineWithUpdatePwd");
    }

    /**
     * Get BMO Smart Folio Account to Click
     *
     * @return Investor Account Number to Click
     * @throws Exception
     */
    public static String getBMOSmartFolio() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "bmoSmartFolio");
    }

    /**
     * Get BMO Smart Folio Account with Update Password to Click
     *
     * @return Investor Account Number to Click
     * @throws Exception
     */
    public static String getBMOSmartFolioWithUpdatePwd() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "bmoSmartFolioWithUpdatePwd");
    }

    /**
     * Get BMO NesbittBurns Account to Click
     *
     * @return Investor Account Number to Click
     * @throws Exception
     */
    public static String getBMONesbittBurns() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "bmoNesbittBurns");
    }

    /**
     * Get BMO NesbittBurns with Update Password Account to Click
     *
     * @return Investor Account Number to Click
     * @throws Exception
     */
    public static String getBMONesbittBurnsWithUpdatePwd() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "bmoNesbittBurnsWithUpdatePwd");
    }

    /**
     * Get Premium Rate Saving Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getPremiumRateSavingsAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "premiumRateSavings");
    }

    /**
     * Get Premium Rate Saving Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getPrimaryChequingAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "primaryChequingAccount");
    }

    /**
     * Get Chequing Account to Click
     *
     * @return Credit card Number to Click
     * @throws Exception
     */
    public static String getChequingAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "Chequing");
    }

    /**
     * Get Other Account to Click
     *
     * @return Credit card Number to Click
     * @throws Exception
     */
    public static String getOtherAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "Other1OTH1");
    }

    /**
     * Get Other2 Account to Click
     *
     * @return Credit card Number to Click
     * @throws Exception
     */
    public static String getOtherAccount2() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "Other2OTH2");
    }

    /**
     * Get Other3 Account to Click
     *
     * @return Credit card Number to Click
     * @throws Exception
     */
    public static String getOtherAccount3() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "Other3OTH3");
    }

    /**
     * Get dinersClub Account to Click
     *
     * @return
     * @throws Exception
     */
    public static String getDinersClub() throws Exception {
        String account = getDataFromExcel(Worksheet.accountSummary, "dinersClub");
        return account;
    }

    /**
     * Get visa Account to Click
     *
     * @return
     * @throws Exception
     */
    public static String getFirstVisaCard() throws Exception {
        String account = getDataFromExcel(Worksheet.accountSummary, "visa");
        return account;
    }

    /**
     * Get masterCard1 Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getFirstMasterCard() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "masterCard1");
    }

    /**
     * Get masterCard2 Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getSecondMasterCard() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "masterCard2");
    }

    /**
     * Get masterCard3 Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getThirdMasterCard() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "masterCard3");
    }

    /**
     * Get CreditCard1 Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getCreditCard1() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "creditCard1");
    }

    /**
     * Get CreditCard2 Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getCreditCard2() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "creditCard2");
    }

    /**
     * Get CreditCard3 Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getCreditCard3() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "creditCard3");
    }

    /**
     * Get CreditCard4 Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getCreditCard4() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "creditCard4");
    }

    /**
     * Get CreditCard5 Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getCreditCard5() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "creditCard5");
    }


    /**
     * Get USD chequing Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getUSDChequingAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "usdPrimaryChequingAccount");
    }

    /**
     * Get Personal Loan Plan - Lending Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getPersonalLoanPlanLendingAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "personalLoanPlan");
    }

    /**
     * Get Personal Line Of Credit - Lending Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getPersonalLineOfCreditAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "personalLineOfCredit");
    }

    /**
     * Get Homeowner Line Of Credit1 - Lending Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getHomeownerLineOfCredit1Account() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "homeownerLineOfCredit1");
    }

    /**
     * Get Homeowner Line Of Credit2 - Lending Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getHomeownerLineOfCreditAccount2() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "homeownerLineOfCredit2");
    }

    /**
     * Get First Mortgage Account - Mortgage Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getFirstMortgageAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "mortgage1");
    }

    /**
     * Get Second Mortgage Account - Mortgage Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getSecondMortgageAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "mortgage2");
    }

    /**
     * Get Third Mortgage Account - Mortgage Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getThirdMortgageAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "mortgage3");
    }

    /**
     * Get Fourth Mortgage Account - Mortgage Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getFourthMortgageAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "mortgage4");
    }

    /**
     * Get Fifth Mortgage Account - Mortgage Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getFifthMortgageAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "mortgage5");
    }

    /**
     * Get Sixth Mortgage Account - Mortgage Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getSixthMortgageAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "mortgage6");
    }

    /**
     * Get Seventh Mortgage Account - Mortgage Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getSeventhMortgageAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "mortgage7");
    }

    /**
     * Get Eighth Mortgage Account - Mortgage Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getEighthMortgageAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "mortgage8");
    }

    /**
     * Get Ninth Mortgage Account - Mortgage Account to Click
     *
     * @return Account Number to Click
     * @throws Exception
     */
    public static String getNinthMortgageAccount() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "mortgage9");
    }

    /**
     * Get cheque number from Sheet
     *
     * @return cheque Number to search
     * @throws Exception
     */
    public static String getChequeNumber() throws Exception {
        return getDataFromExcel(Worksheet.accountSummary, "chequeNumber");
    }

    /**
     * get toDate date
     *
     * @return
     * @throws Exception
     */
    public static String getToDate() throws Exception {
        return getDataFromExcel(Worksheet.baTransactionDates, "toStrDate");
    }

    /**
     * get user address from spreadsheet
     *
     * @return
     * @throws Exception
     */
    public static String getAuthorizedUserAddress() throws Exception {
        return getDataFromExcel(Worksheet.profileUser, "address");
    }

    /**
     * To merge multiple String arrays into a single String array
     *
     * @param stringArrays all string arrays as parameters
     * @return single merged string array
     */
    public static String[] mergeStringArrays(String[]... stringArrays) {
        return Stream.of(stringArrays).flatMap(Stream::of).toArray(String[]::new);
    }

    // Platforms supported by our Framework
    public static class Platforms {
        public static final String android = "android";
        public static final String iOS = "ios";
        public static final String windows = "windows";
        public static final String mac = "mac";
        public static final String linux = "linux";
        public static final String chsApi = "api";
    }

    // Application Types supported by Framework
    public static class ApplicationType {
        public static final String mobile = "mobile";
        public static final String olb = "olb";
        public static final String chsApi = "chsApi";
        public static final String web = "web";
    }

    // All Date Formats / Patterns to be used while conversion or parsing
    public static class DateFormats {
        public static final String MMMM_D_YYYY = "MMMM d yyyy";
        public static final String MMMM_D = "MMMM d";
        public static final String EEEE_MMMM_D = "EEEE MMMM d";
        public static final String MMM_D_COMMA_YYYY = "MMM d, yyyy";
    }

    // All Bank Debit Cards - Retail to be placed here
    public static class BDCRetailCard {
        public static final String BDC_RETAIL_CARD = "5007660000089667";
    }

    // All Bank Debit Cards - Small Business to be placed here
    public static class BDCSmallBusiness {
        public static final String BDC_SMALL_BUSINESS_CARD = "5007669000081277";
    }

    // All Debit Master Cards - Retail to be placed here
    public static class DMCRetailCard {
        public static final String RETAIL_CARD = "5007660000090699";
        public static final String DMC_RETAIL_CARD = "5273350011000716";
        public static final String DMC_RETAIL_NO_AD_CARD = "5510290011001632";
        public static final String DMC_RETAIL_NO_EMT_CARD = "5510290011001632";
        public static final String DMC_RETAIL_NO_ELIGIBLE_EMT_ACCOUNTS = "5510290011001640";
        public static final String DMC_RETAIL_ELIGIBLE_EMT_ACCOUNTS = "5007660080000501";
    }

    // All Debit Master Cards - Small Business to be placed here
    public static class DMCSmallBusiness {
        public static final String DMC_SMALL_BUSINESS_CARD = "5273350011000716";
        public static final String DMC_SMALL_BUSINESS_NO_AD_CARD = "5510290011001632";
    }

    // All Credit Cards - MC and Indigo
    public static class CreditCard {
        public static final String RETAIL_MC_CARD = "5191230000192832";
        public static final String RETAIL_VI_CARD = "4139090000006855";
        public static final String RETAIL_VI_CARD_CVC = "012";

    }

    // All BIN numbers for cards used to login
    public static class CardBin {
        public static final String[] Debit_Retail = {"5510", "50076600", "50076607"};
        public static final String[] Debit_SB = {"5273", "50076690"};
        public static final String[] CreditCard_MC = {"51", "552", "528", "558"};
        public static final String[] CreditCard_VI = {"413"};
        public static final String[] CreditCard_Dinners = {"5528"};
        public static final String[] CreditCard_SB = {"5165", "5112","558162","5583","5584","5560"};
    }

    /**
     * Class to hold Biometrics related information
     */
    public static class Biometrics {
        /**
         * Enum to store Biometrics Result Auth values
         */
        public enum RESULT_AUTH {
            SUCCESS("success"),
            FAIL("fail");

            private String resultAuth;

            RESULT_AUTH(String optionValue) {
                this.resultAuth = optionValue;
            }

            public String getString() {
                return this.resultAuth;
            }
        }

        /**
         * Enum to store Biometrics Error Types
         */
        public enum ERROR_TYPE {
            noError(""),
            authFailed("authFailed"),
            userFallback("userFallback"),
            userCancel("userCancel"),
            systemCancel("systemCancel"),
            lockout("lockout");

            private String errorType;

            ERROR_TYPE(String optionValue) {
                this.errorType = optionValue;
            }

            public String getString() {
                return this.errorType;
            }
        }
    }

    public static void main(String[] args) throws Exception {
        AutomationData testData = new AutomationData();
        testData.setUp();
        Logger.logComment("Current: " + testData.getDebitCard());
    }

    /**
     * Get JessionID for BCC/SCC Production
     *
     * @return Jessionid
     * @throws Exception if NO JessionID exists in data sheet for given user
     */
    public static String getJsessionId() throws Exception {
        return getDataFromExcel(Worksheet.jvm, "JsessionID");
    }

    /**
     * Get BLT cookie for BCC/SCC Production from datasheet
     * BLT: BOS Lane Testing
     * @return BLT cookie
     * @throws Exception if NO BLT exists in data sheet for given user
     */
    public static String getBLTCookie() throws Exception {
        return getDataFromExcel(Worksheet.jvm, "BLT");
    }

    /**
     * THIS IS A PRODUCTION METHOD
     * To get the Site that matches jvm value in the Excel datasheet
     *
     * @param expectedJVM jvm value
     * @return site BCC or SCC
     * @throws Exception
     */
    public static String getProdSiteOfJVM(String expectedJVM) throws Exception {
        if (!Environments.isProd()) {
            Logger.logWarning("This method is ONLY to be called for production execution.");
            throw new Exception("This method is ONLY to be called for production execution.");
        }
        XSSFWorkbook workbook = DataProvider.getDataWorkbook();
        XSSFSheet jvmSheet = workbook.getSheet(Worksheet.jvm);

        int totalRows = jvmSheet.getLastRowNum();

        // Loop each row in the worksheet and check if expectedJVM is found
        for (int i = 1; i <= totalRows; i++) {
            XSSFRow row = jvmSheet.getRow(i);
            String jvm = row.getCell(1).toString();
            String site = row.getCell(2).toString();
            if (jvm.equalsIgnoreCase(expectedJVM)) {
                return site.toUpperCase();
            }
        }
        throw new Exception(String.format("No matching jvm '%s' in worksheet '%s'", expectedJVM, Worksheet.jvm));
    }

    /**
     * Job Categories Needs Job Title
     * Used under common employment area for secure forms
     * e.g. Invest in TFSA, RRSP, GIC and add authorised user
     */
    public static Map<String, String> jobCategoriesNeedsJobTitle = new HashMap<String, String>() {{
        put(LocaleBase.JobCategoriesNeedsJobTitle.GovernmentAmbassadorOrEmbassyOfficial, LocaleBase.JobTitlesNeedsJobDescription.Other);
        put(LocaleBase.JobCategoriesNeedsJobTitle.GovernmentCrownCorporation, LocaleBase.JobTitlesNeedsJobDescription.Other);
        put(LocaleBase.JobCategoriesNeedsJobTitle.GovernmentElectedOfficialMemberOfParliament, LocaleBase.JobTitlesNeedsJobDescription.Other);
        put(LocaleBase.JobCategoriesNeedsJobTitle.GovernmentHeadOfStateGovernment, LocaleBase.JobTitlesNeedsJobDescription.Other);
        put(LocaleBase.JobCategoriesNeedsJobTitle.GovernmentMunicipal, LocaleBase.JobTitlesNeedsJobDescription.Other);
        put(LocaleBase.JobCategoriesNeedsJobTitle.GovernmentSeniorMemberOfPoliticalParty, LocaleBase.JobTitlesNeedsJobDescription.Other);
        put(LocaleBase.JobCategoriesNeedsJobTitle.ManagerBusinessOwner, LocaleBase.JobTitlesNeedsJobDescription.OtherOwner);
        put(LocaleBase.JobCategoriesNeedsJobTitle.MilitaryOfficer, LocaleBase.JobTitlesNeedsJobDescription.Other);
        put(LocaleBase.JobCategoriesNeedsJobTitle.ProfessionalJudge, LocaleBase.JobTitlesNeedsJobDescription.Other);
        put(LocaleBase.JobCategoriesNeedsJobTitle.SemiProfessionalInvestor, LocaleBase.JobTitlesNeedsJobDescription.Other);
    }};

    /**
     * Job Categories Needs Job Description
     * Used under common employment area for secure forms
     * e.g. Invest in TFSA, RRSP, GIC and add authorised user
     */
    public static Map<String, String> jobCategoriesNeedsJobDescription = new HashMap<String, String>() {{
        put(LocaleBase.JobCategoriesNeedsJobDescription.CommunityServiceSocialWork,
                LocaleBase.JobCategoriesNeedsJobDescription.CommunityServiceSocialWork);
        put(LocaleBase.JobCategoriesNeedsJobDescription.ExecutiveCorporateOfficer,
                LocaleBase.JobCategoriesNeedsJobDescription.ExecutiveCorporateOfficer);
        put(LocaleBase.JobCategoriesNeedsJobDescription.ExecutiveMiddleManagement,
                LocaleBase.JobCategoriesNeedsJobDescription.ExecutiveMiddleManagement);
        put(LocaleBase.JobCategoriesNeedsJobDescription.GovernmentEmployee,
                LocaleBase.JobCategoriesNeedsJobDescription.GovernmentEmployee);
        put(LocaleBase.JobCategoriesNeedsJobDescription.Labourer,
                LocaleBase.JobCategoriesNeedsJobDescription.Labourer);
        put(LocaleBase.JobCategoriesNeedsJobDescription.ManagerManufacturing,
                LocaleBase.JobCategoriesNeedsJobDescription.ManagerManufacturing);
        put(LocaleBase.JobCategoriesNeedsJobDescription.ManagerOffice,
                LocaleBase.JobCategoriesNeedsJobDescription.ManagerOffice);
        put(LocaleBase.JobCategoriesNeedsJobDescription.OfficeStaffClerical,
                LocaleBase.JobCategoriesNeedsJobDescription.OfficeStaffClerical);
        put(LocaleBase.JobCategoriesNeedsJobDescription.OfficeStaffGeneral,
                LocaleBase.JobCategoriesNeedsJobDescription.OfficeStaffGeneral);
        put(LocaleBase.JobCategoriesNeedsJobDescription.Sales,
                LocaleBase.JobCategoriesNeedsJobDescription.Sales);
        put(LocaleBase.JobCategoriesNeedsJobDescription.ServiceHospitality,
                LocaleBase.JobCategoriesNeedsJobDescription.ServiceHospitality);
        put(LocaleBase.JobCategoriesNeedsJobDescription.ServicePersonal,
                LocaleBase.JobCategoriesNeedsJobDescription.ServicePersonal);
        put(LocaleBase.JobCategoriesNeedsJobDescription.TradesPersonalService,
                LocaleBase.JobCategoriesNeedsJobDescription.TradesPersonalService);
        put(LocaleBase.JobCategoriesNeedsJobDescription.Volunteer,
                LocaleBase.JobCategoriesNeedsJobDescription.Volunteer);
        put(LocaleBase.JobCategoriesNeedsJobDescription.ProfessionalOther,
                LocaleBase.JobCategoriesNeedsJobDescription.ProfessionalOther);
        put(LocaleBase.JobCategoriesNeedsJobDescription.WorkerOther,
                LocaleBase.JobCategoriesNeedsJobDescription.WorkerOther);
    }};

    /**
     * Return malicious text as a list of words
     */
    public static List<String> getMaliciousText() {
        return Arrays.asList("{ \"<script\", \"<object\", \"<applet\", \"<embed\", \"<form\",\"%3cscript\",\"<style\",\"%3cstyle\",\"%3ciframe\",\"<iframe\" };",
                "update", "Select * from client where client=person", "select", "insert", "update", "delete", "drop", "exec", "{ \"<script", "\"%3cstyle\"");
    }

    /**
     * Get "IgnorePromptConfirm" for OSFI cards
     *
     * @return IgnorePromptConfirm value
     * @throws Exception NO ignore prompt confirm exists in data sheet for given user
     */
    public static String getIgnorePromptConfirm() throws Exception {
        return getDataFromExcel(Worksheet.login, "IgnorePromptConfirm");
    }

    /**
     * Generate a random Amount between 0 & 1
     */
    public static String generateRandomAmount() {
        Random r = new Random();
        DecimalFormat f = new DecimalFormat("0.00");
        return f.format(r.nextDouble());
    }

    /**
     * Get user phone-number from spreadsheet
     *
     * @return
     * @throws Exception
     */
    public static String getUserPhoneNumber() throws Exception {
        return getDataFromExcel(Worksheet.profileUser, "mobileNumber");
    }

    /**
     * Wait for few seconds
     * @throws Exception
     */
    public static void waitForFewSeconds() throws Exception {
        Thread.sleep(AutomationData.WAIT_TIME_10_MS);
    }

    /**
     * Wait for 30 seconds
     * @throws Exception
     */
    public static void waitForThirtySeconds() throws Exception {
        Thread.sleep(AutomationData.WAIT_TIME_30_MS);
    }

    /**
     * Wait for 5 seconds
     * @throws Exception
     */
    public static void waitForFiveSeconds() throws Exception {
        Thread.sleep(AutomationData.WAIT_TIME_5_MS);
    }

    /**
     * Wait for 1 second
     * @throws Exception
     */
    public static void waitForOneSeconds() throws Exception {
        Thread.sleep(AutomationData.WAIT_TIME_1_MS);
    }
}
