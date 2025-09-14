package com.quantum.steps.ui.chatBot;

import com.quantum.interfaces.ChatBotInterface;
import com.quantum.listeners.CustomITestListener;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.accountSummary.AccountSummaryBase;
import com.quantum.utils.DataProvider;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class ChatBotBase extends PageObject_Base implements ChatBotInterface {

    public final String chatBotButton = "//*[@class='cta-buttons']//button[contains(normalize-space(text()),\"%s\")]";
    public final By chatBotScreen = By.xpath("//chat-layout");
    public final By chatBotTitle = By.xpath("//*[@class='title ng-star-inserted']");
    public final By chatBotTextArea = By.xpath("//*[contains(@class,'user-input-textarea')]");
    public final By thumb_upButton = By.xpath("//*[@class=\"thumb thumb-up\"]");
    public final By thumb_downButton = By.xpath("//*[@class=\"thumb thumb-down\"]");
    public final By wasThisHelpFulText = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleBase.chatBot.wasThisHelpfulText));
    public String chatBotRegularBubble = "//*[contains(@class,'bot-msg-bubble')]//*[contains(normalize-space(translate(@aria-label,\"’\",\"'\")), %s)]";
    public String chatBotBoldBubbleTxt = "//b[normalize-space(text())= %s]";
    public String chatBotLegalBubbleTxt = "//div[contains(@class,'legal-msg-bubble')]//*[normalize-space(text())= %s]";
    public By chatBotSubmit = By.xpath("//*[contains(@class,'user-input-submit')]");
    public By chatBotClose = By.xpath("//span[@class='back-button']//ancestor::button");

    /**
     * ThreadLocal variable to capture CTAs, Regular, Bold and Legal Txt messages
     *
     * @throws Exception
     */
    protected static ThreadLocal<ConcurrentHashMap<String, Integer>> ctaMap = ThreadLocal.withInitial(() -> new ConcurrentHashMap<>());
    protected static ThreadLocal<ConcurrentHashMap<String, Integer>> bubbleRegularTextMap = ThreadLocal.withInitial(() -> new ConcurrentHashMap<>());
    protected static ThreadLocal<ConcurrentHashMap<String, Integer>> bubbleBoldTextMap = ThreadLocal.withInitial(() -> new ConcurrentHashMap<>());
    protected static ThreadLocal<ConcurrentHashMap<String, Integer>> bubbleLegalTextMap = ThreadLocal.withInitial(() -> new ConcurrentHashMap<>());


    /**
     * Json Keys to Read the Custom Chatbot Json
     *
     * @throws Exception
     */
    private static String jsonResponseBubbleKey = "Bot Response Message Bubble";
    private static String jsonResponseCTAKey = "CTA-";
    private static String excelFirstNameKey = "[BMO_first_name]";
    private static String jsonUtteranceENKey = "UTTERANCES - EN";
    private static String jsonUtteranceFRKey = "UTTERANCES - FR";
    private static String jsonFrenchKeyAbr = "FR";
    private static String jsonEnglishKeyAbr = "EN";

    /**
     * Getter & Setter for Legal Text Map Object to check for Multiple Occurrences
     *
     * @throws Exception
     */
    public static void setBubbleLegalTextMap(ConcurrentHashMap<String, Integer> bubbleLegalTextMap) {
        ChatBotBase.bubbleLegalTextMap.set(bubbleLegalTextMap);
    }

    public static ConcurrentHashMap<String, Integer> getBubbleLegalTextMap() {
        return bubbleLegalTextMap.get();
    }

    /**
     * Getter & Setter for CTAs Map Object to check for Multiple Occurrences
     *
     * @throws Exception
     */
    public static ConcurrentHashMap<String, Integer> getCtaMap() {
        return ctaMap.get();
    }

    public static void setCtaMap(ConcurrentHashMap<String, Integer> ctaMap) {
        ChatBotBase.ctaMap.set(ctaMap);
    }

    /**
     * Getter & Setter for Regular Map Object to check for Multiple Occurrences
     *
     * @throws Exception
     */
    public static ConcurrentHashMap<String, Integer> getBubbleRegularTextMap() {
        return bubbleRegularTextMap.get();
    }

    public static void setBubbleRegularTextMap(ConcurrentHashMap<String, Integer> bubbleTextMap) {
        ChatBotBase.bubbleRegularTextMap.set(bubbleTextMap);
    }

    /**
     * Getter & Setter for Bolded Text Map Object to check for Multiple Occurrences
     *
     * @throws Exception
     */
    public static ConcurrentHashMap<String, Integer> getBubbleBoldTextMap() {
        return bubbleBoldTextMap.get();
    }

    public static void setBubbleBoldTextMap(ConcurrentHashMap<String, Integer> bubbleBoldTextMap) {
        ChatBotBase.bubbleBoldTextMap.set(bubbleBoldTextMap);
    }

    /**
     * Reset Maps - If we open/close the app in the middle of an execution
     *
     * @throws Exception
     */
    public void resetResponseMaps() {
        Logger.logComment("Resetting the Response Map Objects");
        setBubbleRegularTextMap(new ConcurrentHashMap<>());
        setBubbleBoldTextMap(new ConcurrentHashMap<>());
        setBubbleLegalTextMap(new ConcurrentHashMap<>());
        setCtaMap(new ConcurrentHashMap<>());
    }

    /**
     * Returns a Random Utterance from the list in the json convertd from Excel
     *
     * @throws Exception
     */
    @Override
    public String getRandomUtteranceForCurrentScenario() throws Exception {
        String currentTag = CustomITestListener.getCurrentScenarioTag();
        Map<String, String> currentTagMap = DataProvider.getChatBotJsonValMap(currentTag);
        String utternaceList = currentTagMap.get(jsonUtteranceENKey);
        if (LocaleWeb.isFrench()) {
            utternaceList = currentTagMap.get(jsonUtteranceFRKey);
        }
        String[] utterance = utternaceList.split("\n");
        int rnd = new Random().nextInt(utterance.length);
        return utterance[rnd];
    }

    /**
     * Returns a List of Regular Responses Expected for the Current Scenario
     *
     * @throws Exception
     */
    @Override
    public List<String> getBblRegularResponsesListForCurrSnr() throws Exception {
        ArrayList<String> bubbleResponseList = new ArrayList<>();
        String currentTag = CustomITestListener.getCurrentScenarioTag();
        Map<String, String> currentTagMap = DataProvider.getChatBotJsonValMap(currentTag);
        for (String mapKey : currentTagMap.keySet()) {
            if (mapKey.contains(jsonResponseBubbleKey) && !currentTagMap.get(mapKey).equals("")) {
                if (LocaleWeb.isFrench() && mapKey.contains(jsonFrenchKeyAbr)) {
                    //Legal Msg will have been removed
                    List<String> responseList = getCustomNonFormattedLst(currentTagMap.get(mapKey));
                    responseList.forEach(item -> bubbleResponseList.add(item));
                }
                if (LocaleWeb.isEnglish() && mapKey.contains(jsonEnglishKeyAbr)) {
                    //Legal Msg will have been removed
                    List<String> responseList = getCustomNonFormattedLst(currentTagMap.get(mapKey));
                    responseList.forEach(item -> bubbleResponseList.add(item));
                }
            }
        }
        return bubbleResponseList;
    }

    /**
     * Returns a List of Bold Responses Expected for the Current Scenario
     *
     * @throws Exception
     */
    @Override
    public List<String> getBoldBubbleResponsesListForCurrentScenario() throws Exception {
        ArrayList<String> bubbleBoldResponseList = new ArrayList<>();
        String currentTag = CustomITestListener.getCurrentScenarioTag();
        Map<String, String> currentTagMap = DataProvider.getChatBotJsonValMap(currentTag);
        List<String> boldStringList;
        for (String mapKey : currentTagMap.keySet()) {
            if (mapKey.contains(jsonResponseBubbleKey) && !currentTagMap.get(mapKey).equals("")) {
                if (LocaleWeb.isFrench() && mapKey.contains(jsonFrenchKeyAbr)) {
                    boldStringList = getBoldSpringList(currentTagMap.get(mapKey).trim());
                    if (boldStringList.size() > 0) {
                        boldStringList.forEach(item -> bubbleBoldResponseList.add(item));
                    }
                }
                if (LocaleWeb.isEnglish() && mapKey.contains(jsonEnglishKeyAbr)) {
                    boldStringList = getBoldSpringList(currentTagMap.get(mapKey).trim());
                    if (boldStringList.size() > 0) {
                        boldStringList.forEach(item -> bubbleBoldResponseList.add(item));
                    }
                }
            }
        }
        return bubbleBoldResponseList;
    }

    /**
     * Returns a List of Legal Responses Expected for the Current Scenario
     *
     * @throws Exception
     */
    @Override
    public List<String> getLegalBubbleResponsesListForCurrentScenario() throws Exception {
        ArrayList<String> bubbleBoldResponseList = new ArrayList<>();
        String currentTag = CustomITestListener.getCurrentScenarioTag();
        Map<String, String> currentTagMap = DataProvider.getChatBotJsonValMap(currentTag);
        List<String> legalStringList;
        for (String mapKey : currentTagMap.keySet()) {
            if (mapKey.contains(jsonResponseBubbleKey) && !currentTagMap.get(mapKey).equals("")) {
                if (LocaleWeb.isFrench() && mapKey.contains(jsonFrenchKeyAbr)) {
                    legalStringList = getLegalSpringList(currentTagMap.get(mapKey).trim());
                    if (legalStringList.size() > 0) {
                        legalStringList.forEach(item -> bubbleBoldResponseList.add(item));
                    }
                }
                if (LocaleWeb.isEnglish() && mapKey.contains(jsonEnglishKeyAbr)) {
                    legalStringList = getLegalSpringList(currentTagMap.get(mapKey).trim());
                    if (legalStringList.size() > 0) {
                        legalStringList.forEach(item -> bubbleBoldResponseList.add(item));
                    }
                }
            }
        }
        return bubbleBoldResponseList;
    }


    /**
     * Returns a List of CTAs Expected for the Current Scenario
     *
     * @throws Exception
     */
    @Override
    public List<String> getCTAResponsesListForCurrentScenario() throws Exception {
        ArrayList<String> ctaList = new ArrayList<>();
        String currentTag = CustomITestListener.getCurrentScenarioTag();
        Map<String, String> currentTagMap = DataProvider.getChatBotJsonValMap(currentTag);
        for (String mapKey : currentTagMap.keySet()) {
            if (mapKey.contains(jsonResponseCTAKey) && !currentTagMap.get(mapKey).equals("")) {
                if (LocaleWeb.isFrench() && mapKey.contains(jsonFrenchKeyAbr))
                    ctaList.add(StringUtils.normalizeSpace(currentTagMap.get(mapKey).trim()));
                if (LocaleWeb.isEnglish() && !mapKey.contains(jsonFrenchKeyAbr))
                    ctaList.add(StringUtils.normalizeSpace(currentTagMap.get(mapKey).trim()));
            }
        }
        return ctaList;
    }

    /**
     * Click on a CTAs that matches the text
     *
     * @throws Exception
     */
    @Override
    public void clickOnCTA(String buttonText) throws Exception {
        By buttonToClick = By.xpath(String.format(chatBotButton, buttonText));
        clickElement(buttonToClick);
    }

    /**
     * Formats the Json Response String
     * Removes HTML Tags
     * Removes HandDown Emoji
     * Removes Line Feed Characters
     * Normalise the String - removing extra spacing
     * Updates Customer First Name Dynamically
     * Line Feed Sentences will be broken into Multiple Sentences to be returned
     * Note --> If legal tag is seen in the msg then ignores the message
     *
     * @return String - that is clean from Formatting
     */
    @Override
    public List<String> getCustomNonFormattedLst(String inputText) {
        //Legal Text will be handled separately.
        ArrayList<String> newCustomFormattedList = new ArrayList<>();
        if (inputText.contains("<legal>")) {
            return newCustomFormattedList;
        }
        //Expected aria-label messages needs to cleaned up for proper text format
        String arialLabel = inputText.replace("👇", "")
                .replace(excelFirstNameKey, AccountSummaryBase.getCustomerName())
                .replace("<b>", "")
                .replace("</b>", "")
                .replace("<br/>","")
                .replaceAll("<sup>TM</sup>","™")
                .replaceAll("<sup>MC</sup>","MC")
                .replace("’","'")
                .trim();
        //Line Feed aria-label messages are not getting formatted properly so splitting it in many could be an option
        if (arialLabel.contains("\n")) {
            String[] linefeedStringArr = arialLabel.split("\n");
            for(String linefeedItem : linefeedStringArr) {
                if (!linefeedItem.trim().equals("")) {
                    newCustomFormattedList.add(StringUtils.normalizeSpace(linefeedItem.trim()));
                }
            }
        } else if (arialLabel.equals(" ") || arialLabel.equals(" ")) {
            return newCustomFormattedList;
        } else {
            newCustomFormattedList.add(StringUtils.normalizeSpace(arialLabel));
        }
        return newCustomFormattedList;
    }

    /**
     * Parses the Json Response String
     * Fetches all the text in <b></b> tags and returns it as a list
     *
     * @return List of String that are expected to be Bold
     * @throws Exception
     */
    @Override
    public List<String> getBoldSpringList(String inputText) {
        List<String> boldStringList = new ArrayList<>();
        Pattern MY_PATTERN = Pattern.compile("<b>(.*?)<\\/b>");
        Matcher m = MY_PATTERN.matcher(inputText);
        while (m.find()) {
            /*//Expected Text in the <b> block and it needs to split based on ">"
            ArrayList<String> customBlock = new ArrayList<>(Arrays.asList(m.group(1).split(">")));
            customBlock.forEach(item -> boldStringList.add(StringUtils.normalizeSpace(item)));*/
            boldStringList.add(StringUtils.normalizeSpace(m.group(1).trim()));
        }
        return boldStringList;
    }

    /**
     * Parses the Json Response String
     * Fetches all the text in <legal></legal> tags and returns it as a list
     *
     * @return List of String that are expected to be Legal Text
     * @throws Exception
     */
    @Override
    public List<String> getLegalSpringList(String inputText) {
        List<String> legalSprintList = new ArrayList<>();
        Pattern MY_PATTERN = Pattern.compile("<legal>(.*?)<\\/legal>");
        Matcher m = MY_PATTERN.matcher(inputText);
        while (m.find()) {
            //Add the Legal txt to the validation list
            legalSprintList.add(StringUtils.normalizeSpace(m.group(1).trim()));
        }
        return legalSprintList;
    }



}
