package com.quantum.locale;

import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import org.testng.Assert;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LocaleBase {
    private static String languageIndicator;

    /**
     * Static Block to act as setup to initialize data
     */
    static {
        //Static block to verify the user language and set the language indicator accordingly
        try {
            Logger.logComment("Static block for LocaleBase");
            setUp();
        } catch (Exception e) {
            Logger.logWarning("Error - Static block to initialize and setup failed");
            e.printStackTrace();
        }
    }

    /**
     * Set up to Initialize all LocaleMobile / labels based on language
     *
     * @throws Exception
     */
    public static void setUp() throws Exception {
        Logger.logComment("Setup for LocaleBase");
        setExecutionLanguage();
        checkAllLabelsAreDeclared();
    }

    /**
     * Enum for language options
     */
    public enum languageOptions {
        ENGLISH("EN"),
        FRENCH("FR"),
        SPANISH("ES");
        private final String option;

        languageOptions(final String option) {
            this.option = option;
        }

        @Override
        public String toString() {
            return option;
        }
    }

    /**
     * Enum for browser language preferences
     */
    public enum languageCode{
        ENGLISH("\"en-CA\""),
        FRENCH("\"fr-CA\"");
        private final String option;

        languageCode(final String option) {
            this.option = option;
        }

        @Override
        public String toString() {
            return option;
        }
    }



    /**
     * To set the language indicator flag based on user's preferred language
     */
    public static void setExecutionLanguage() {
        Logger.logAction("Setting Execution Language");
        String language = getLanguageFromSystemProperties();

        // Check if language is supported
        if (language.equals(languageOptions.ENGLISH.toString())) {
            languageIndicator = languageOptions.ENGLISH.toString();
        } else if (language.equals(languageOptions.FRENCH.toString())) {
            languageIndicator = languageOptions.FRENCH.toString();
        } else {
            Logger.logWarning(String.format("ERROR - Language provided - %s is not supported", language));
            Assert.fail(String.format("Language provided - '%s' is not supported", language));
            throw new RuntimeException(String.format("Language provided - '%s' is not supported", language));
        }
    }

    /**
     * Set the execution language by passing language Options parameter. This can be used in case language needs to be changed in middle of execution.
     * @param lang - languageOptions enum
     * @throws Exception
     */
    public static void setExecutionLanguage(languageOptions lang) throws Exception {
        languageIndicator = lang.toString();
    }

    /**
     * Set Local Storage (for browser) preferred language to EN. Also enforce execution language to EN
     * @throws Exception
     */
    public static void setLocalStoragePreferredLanguageEN() throws Exception {
        setLocalStoragePreferredLanguage("\"en-CA\"");
        setExecutionLanguage(languageOptions.ENGLISH);
    }

    /**
     * Set Local Storage (for browser) preferred language to FR. Also enforce execution language to FR
     * @throws Exception
     */
    public static void setLocalStoragePreferredLanguageFR() throws Exception {
        setLocalStoragePreferredLanguage("\"fr-CA\"");
        setExecutionLanguage(languageOptions.FRENCH);
    }

    /**
     * Set Local Storage (for browser) preferred language
     * @param preferredLanguage - String preferred language
     * @throws Exception
     */
    private static void setLocalStoragePreferredLanguage(String preferredLanguage) throws Exception {
        BaseTest.setLocalStorageKeyValue(BaseTest.localStorageLanguage, preferredLanguage);
    }

    /**
     * Get Language from System Properties. Default to English (EN) if language NOT set
     * @return language
     */
    private static String getLanguageFromSystemProperties() {
        String language = System.getProperty("language");
        // Check if 'language' is set in System Properties. If not set, then default to EN
        if (language == null || language == "") {
            Logger.logWarning(String.format("Language Option NOT provided, shall default to '%s'", languageOptions.ENGLISH.toString()));
            language = languageOptions.ENGLISH.toString();
        } else {
            language = language.toUpperCase();
        }
        return language;
    }


    /**
     * Check all Labels in Feature classes are declared / initialized with values for respective languages
     *
     * @throws Exception
     */
    private static void checkAllLabelsAreDeclared() throws Exception {
        Logger.logAction("Checking all label declaration");
        boolean isAllLabelsDeclared = true;
        Class<?>[] allFeatureClasses;
        // Map to store class wise undeclared labels
        Map<String, List<String>> mapOfUndeclaredLabels = new HashMap<>();
        String localeClassName;
        if (BaseTest.isMobileDevice() || BaseTest.isMWebOnComputer()) {
            // get all classes for mobile
            allFeatureClasses = LocaleMobile.class.getDeclaredClasses();
            localeClassName = LocaleMobile.class.getSimpleName();
        } else if (BaseTest.isWeb()) {
            // get all classes for Web
            allFeatureClasses = LocaleWeb.class.getDeclaredClasses();
            localeClassName = LocaleWeb.class.getSimpleName();
        } else if (BaseTest.isOLB()) {
            // get all classes for OLB
            allFeatureClasses = LocaleOLB.class.getDeclaredClasses();
            localeClassName = LocaleOLB.class.getSimpleName();
        } else {
            throw new Exception(String.format("Platform provided - %s is not supported yet!", BaseTest.getPlatform()));
        }

        // get all list of undeclared labels per feature class and store in map
        for (Class<?> featureClass : allFeatureClasses) {
            mapOfUndeclaredLabels.put(featureClass.getName().split("\\$")[1], getListOfUndeclaredLabels(featureClass));
        }
        // iterate the map to check empty labels per feature class
        for (Map.Entry<String, List<String>> mapEntry : mapOfUndeclaredLabels.entrySet()) {
            String className = mapEntry.getKey();
            List<String> listOfUndeclaredLabels = mapEntry.getValue();
            if (!listOfUndeclaredLabels.isEmpty()) {
                isAllLabelsDeclared = false;
                Logger.logWarning(String.format("%s Class '%s' has undeclared labels '%s' for language '%s'", localeClassName, className, listOfUndeclaredLabels, languageIndicator));
            }
        }
        if (!isAllLabelsDeclared) {
            throw new Exception(String.format("Undeclared Labels in %s Map: '%s' for Language '%s'", localeClassName, mapOfUndeclaredLabels, languageIndicator));
        }
    }

    /**
     * Get List of Undeclared Labels (Variables) per Class
     *
     * @param currentClass Current Class instance
     * @return List of undeclared labels
     * @throws Exception
     */
    private static List<String> getListOfUndeclaredLabels(Class<?> currentClass) throws Exception {
        List<String> listOfUndeclaredVariables = new ArrayList<>();
        // Get all fields in LocaleMobile Class. Will get all 'public' fields, hence ensure that all new labels are declared as 'public'
        Field[] allFields = currentClass.getFields();
        for (Field label : allFields) {
            // Check if value of label is Undeclared. Add to list if label is Undeclared / does not have any value
            if ((label.get(label) == null)) {
                listOfUndeclaredVariables.add(label.getName());
            }
        }
        return listOfUndeclaredVariables;
    }

    /**
     * Get user's preferred language set for test execution
     * @return - Returns the language that was via bamboo/vm options
     */
    public static String getLanguage() {
        return languageIndicator;
    }

    /**
     * verify if the Test execution is set for English or not
     * @return - returns True if language is set to English else false
     */
    public static boolean isEnglish() {
        return getLanguage().equalsIgnoreCase(languageOptions.ENGLISH.toString());
    }

    /**
     * Verify if the Test execution is set for French or not
     * @return - returns True if language is set to French else false
     */
    public static boolean isFrench() {
        return getLanguage().equalsIgnoreCase(languageOptions.FRENCH.toString());
    }

    /**
     * Common class which will be holding label or other textual information common to all classes
     */
    public static class Commons {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String continueLabel, continueButtonLabel, continueButtonCaps, allDone, allDoneBtn, close,
                loadingSpinnerText, messageTextBox, homeMenu, payAndTransferMenu, moreMenu, amountError, back, done, accountDelimiterDash,
                accountSplitByAccount, accountSplitByCurrent, accountDelimiterYour, decimalDelimiter, amountDelimiterTo, amountDelimiterSent,
                enterAmount, inputType, enterMessage, noMessage, yesLeave, noStay, tabBarMenu, allDoneCaps,
                yesLeaveCaps, yesExitCaps, noStayCaps, yesDeleteCaps, successText, openInNewTab, noButtonOnPopUp,
                yesButtonOnPopUp, passcodeText, clickX, yesLeaveOnPopUp;

        static {
            if (isEnglish()) {
                continueLabel = "continue";
                continueButtonLabel = "Continue";
                continueButtonCaps = "CONTINUE";
                close = "Close";
                loadingSpinnerText = "Loading";
                homeMenu = "Home";
                payAndTransferMenu = "Pay & Transfer";
                moreMenu = "More";
                tabBarMenu = "Home Pay & Transfer More";
                messageTextBox = "Message";
                amountError = "Oops, you’ll need to enter an amount.";
                back = "Back";
                done = "DONE";
                allDone = "all done!";
                allDoneCaps = "All Done!";
                allDoneBtn = "All Done";
                accountDelimiterDash = " dash ";
                accountSplitByAccount = " account ";
                accountSplitByCurrent = " Current ";
                accountDelimiterYour = " your ";
                amountDelimiterTo = " to";
                amountDelimiterSent = " sent ";
                decimalDelimiter = ".";
                enterAmount = "Enter an amount";
                inputType = "input";
                enterMessage = "Enter Your message";
                noMessage = "No message";
                yesLeave = "yes";
                noStay = "no, stay";
                noStayCaps = "NO, STAY";
                yesLeaveCaps = "YES, LEAVE";
                yesExitCaps = "YES, EXIT";
                yesDeleteCaps = "YES, DELETE";
                successText = "Success!";
                openInNewTab = "Opens in a new tab";
                noButtonOnPopUp= "NO";
                yesButtonOnPopUp="YES";
                passcodeText = "PASSCODE";
                yesLeaveOnPopUp = "Yes, leave";
               clickX ="Stop";

            } else if (isFrench()) {
                continueLabel = "continuer";
                continueButtonLabel = "Continuer";
                continueButtonCaps = "CONTINUER";
                close = "Fermer";
                loadingSpinnerText = "Loading";
                homeMenu = "Accueil";
                payAndTransferMenu = "Action";
                moreMenu = "Autres";
                tabBarMenu = "Accueil Action Autres";
                messageTextBox = "Message";
                amountError = "Oops, you’ll need to enter an amount.";
                back = "Précédent";
                done = "TERMINÉ";
                allDoneBtn = "Terminé";
                allDone = "terminé";
                allDoneCaps = "Terminé";
                accountDelimiterDash = " - ";
                accountSplitByAccount = " compte ";
                accountSplitByCurrent = " Solde ";
                accountDelimiterYour = " votre ";
                decimalDelimiter = "à";
                amountDelimiterTo = " de ";
                amountDelimiterSent = " envoyé ";
                enterAmount = "un montant";
                inputType = "input";
                enterMessage = "Entrez votre message";
                noMessage = "Aucun message";
                yesLeave = "oui";
                noStay = "non, ne pas quitter";
                noStayCaps = "NON, NE PAS QUITTER";
                yesLeaveCaps = "OUI";
                yesExitCaps = "OUI";
                yesDeleteCaps = "YES, DELETE";
                successText = "Success!";
                openInNewTab = "S’ouvre dans un nouvel onglet";
                noButtonOnPopUp= "NO";
                yesButtonOnPopUp="YES";
                yesLeaveOnPopUp ="Oui, quitter";
                clickX = "Arrêt";
            }
        }
    }

    /**
     * This class has the translations of the credit cards list
     * Each card name belongs to a unique credit card which is associated with it number of digits
     * The minimum number a card can have is 10 and the max number is 16
     * If in future the any card name do not belongs to that number series then we may nee to update the name/list accordingly
     * E.g. "Canadian Tire - Retail" can have max 10 digits and if in future it's number of digits changed
     * Then we need to assign a new name to ten which has max 10 digits
     * It is being used only for AutomationData.listOfFinancialInstitutes
     */
    public static class FinancialInstituteNames {
        //All labels/other textual info required for current class should be declared and defined in static block
        public static String
                ten,
                eleven,
                twelve,
                thirteen,
                fourteen,
                fifteen,
                sixteen;

        static {
            if (isEnglish()) {
                ten = "Banque Laurentienne Line Of Credit (10)";
                eleven = "Home Depot - Consumer (11)";
                twelve = "Bank Of Montreal (Bank Account)";
                thirteen = "Scotia Bank Scotialine ";
                fourteen = "Alberta TreasuryBR (Bank Account)";
                fifteen = "American Express";
                sixteen = "CIBC - Mastercard";
            } else if (isFrench()) {
                ten = "Marge De Crédit Banque Laurentienne (10)";
                eleven = "Home Depot - Particulier (11)";
                twelve = "Banque De Montréal (Compte Bancaire)";
                thirteen = "Ligne De Crédit Banque Scotia ";
                fourteen = "Alberta Treasury Branches (Compte Bancaire)";
                fifteen = "American Express";
                sixteen = "CIBC - Mastercard";
            }
        }
    }

    public static class JobCategoriesNeedsJobTitle {
        //All labels/other textual info required for current class should be declared and defined in static block
        public static String
                GovernmentAmbassadorOrEmbassyOfficial,
                GovernmentCrownCorporation,
                GovernmentElectedOfficialMemberOfParliament,
                GovernmentHeadOfStateGovernment,
                GovernmentMunicipal,
                GovernmentSeniorMemberOfPoliticalParty,
                ManagerBusinessOwner,
                MilitaryOfficer,
                ProfessionalJudge,
                SemiProfessionalInvestor;

        static {
            if (isEnglish()) {
                GovernmentAmbassadorOrEmbassyOfficial = "Government - Ambassador or Embassy Official";
                GovernmentCrownCorporation = "Government - Crown Corporation";
                GovernmentElectedOfficialMemberOfParliament = "Government - Elected Official/Member of Parliament/Senator";
                GovernmentHeadOfStateGovernment = "Government - Head of State/Government/Agency";
                GovernmentMunicipal = "Government - Municipal";
                GovernmentSeniorMemberOfPoliticalParty = "Government - Senior Member of Political Party - Not Elected";
                ManagerBusinessOwner = "Manager - Business Owner";
                MilitaryOfficer = "Military - Officer";
                ProfessionalJudge = "Professional - Judge";
                SemiProfessionalInvestor = "Semi-Professional - Investor";
            } else if (isFrench()) {
                GovernmentAmbassadorOrEmbassyOfficial = "Gouvernement - Ambassadeur ou représentant d'ambassade";
                GovernmentCrownCorporation = "Gouvernement - Société d'État";
                GovernmentElectedOfficialMemberOfParliament = "Gouvernement - Représentant(e) élu(e) /député(e) /sénateur /sénatrice";
                GovernmentHeadOfStateGovernment = "Gouvernement - Chef d'État /gouvernement /organisme";
                GovernmentMunicipal = "Gouvernement - municipal";
                GovernmentSeniorMemberOfPoliticalParty = "Gouvernement - Haut fonctionnaire d'un parti politique - Non élu*";
                ManagerBusinessOwner = "Directeur - Propriétaire d'entreprise";
                MilitaryOfficer = "Militaire - Officier";
                ProfessionalJudge = "Professionnel - Juge";
                SemiProfessionalInvestor = "Semi-professionnel - Investisseur";
            }
        }
    }

    public static class JobCategoriesNeedsJobDescription {
        //All labels/other textual info required for current class should be declared and defined in static block
        public static String
                CommunityServiceSocialWork,
                ExecutiveCorporateOfficer,
                ExecutiveMiddleManagement,
                GovernmentEmployee,
                Labourer,
                ManagerManufacturing,
                ManagerOffice,
                OfficeStaffClerical,
                OfficeStaffGeneral,
                Sales,
                ServiceHospitality,
                ServicePersonal,
                TradesPersonalService,
                Volunteer,
                ProfessionalOther,
                WorkerOther;

        static {
            if (isEnglish()) {
                CommunityServiceSocialWork = "Community Service/Social Work";
                ExecutiveCorporateOfficer = "Executive - Corporate Officer";
                ExecutiveMiddleManagement = "Executive - Middle Management";
                GovernmentEmployee = "Government - Employee";
                Labourer = "Labourer";
                ManagerManufacturing = "Manager - Manufacturing";
                ManagerOffice = "Manager - Office";
                OfficeStaffClerical = "Office Staff - Clerical";
                OfficeStaffGeneral = "Office Staff - General";
                Sales = "Sales";
                ServiceHospitality = "Service - Hospitality (Accommodation/Recreation/Food Services)";
                ServicePersonal = "Service - Personal";
                TradesPersonalService = "Trades - Personal Service";
                Volunteer = "Volunteer";
                ProfessionalOther = "Professional - Other";
                WorkerOther = "Worker - Other";
            } else if (isFrench()) {
                CommunityServiceSocialWork = "Services communautaires/travail social";
                ExecutiveCorporateOfficer = "Dirigeant - Membre de la direction";
                ExecutiveMiddleManagement = "Dirigeant - Cadre intermédiaire";
                GovernmentEmployee = "Gouvernement - Fonctionnaire";
                Labourer = "Journalier";
                ManagerManufacturing = "Directeur - Production";
                ManagerOffice = "Directeur - Bureau";
                OfficeStaffClerical = "Personnel de bureau - Services administratifs";
                OfficeStaffGeneral = "Personnel de bureau - Général";
                Sales = "Ventes";
                ServiceHospitality = "Services - Tourisme (hébergement/activités récréatives/restauration)";
                ServicePersonal = "Services - Particuliers";
                TradesPersonalService = "Métiers - Services personnel";
                Volunteer = "Bénévole";
                ProfessionalOther = "Professionnel - Autre";
                WorkerOther = "Ouvrier - Autre";
            }
        }
    }

    public static class JobTitlesNeedsJobDescription {
        //All labels/other textual info required for current class should be declared and defined in static block
        public static String
                Other,
                OtherOwner;
        static {
            if (isEnglish()) {
                Other = "Other";
                OtherOwner = "Other Owner";

            } else if (isFrench()) {
                Other = "Autre";
                OtherOwner = "Autre";
            }
        }
    }

    public static class chatBot {
        //All labels/other textual info required for current class should be declared and defined in static block
        public static String chatBotTitle;
        public static String payABillCTA;
        public static String wasThisHelpfulText;

        static {
            if (isEnglish()) {
                chatBotTitle = "BMO Assist";
                payABillCTA = "Pay a bill";
                wasThisHelpfulText = "Was this helpful?";
            } else if (isFrench()) {
                chatBotTitle = "Assistance BMO";
                payABillCTA = "Payer une facture";
                wasThisHelpfulText = "Cela vous a été utile?";
            }
        }
    }
}
