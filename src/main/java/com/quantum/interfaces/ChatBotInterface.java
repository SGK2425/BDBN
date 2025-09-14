//Created by Vivek Gupta - 23th May 2023
package com.quantum.interfaces;

import java.util.List;

public interface ChatBotInterface {

    /**
     * Enter Utterance In Chat Bot
     *
     * @throws Exception
     */
    void enterUtterance() throws Exception;

    /**
     * Click on Chat Bot Icon
     *
     * @throws Exception
     */
    void clickOnChatBotIcon() throws Exception;

    /**
     * Verify ChatBot Home Screen
     *
     * @throws Exception
     */
    void verifyChatBotHomeScreen() throws Exception;

    /**
     * Verify ChatBot Utterance Response Bubbles
     *
     * @throws Exception
     */
    void verifyUtteranceResponseBubbles() throws Exception;

    /**
     * Verify ChatBot Utterance Response CTA
     *
     * @throws Exception
     */
    void verifyUtteranceResponseCTAs() throws Exception;

    /**
     * Verify ChatBot Pay a Bill CTA
     *
     * @throws Exception
     */
    void clickOnPayABillCTA() throws Exception;

    /**
     * Returns a Random Utterance from the list in the excel
     *
     * @throws Exception
     */
    String getRandomUtteranceForCurrentScenario() throws Exception;

    /**
     * Returns a List of Regular Responses Expected for the Current Scenario
     *
     * @throws Exception
     */
    List<String> getBblRegularResponsesListForCurrSnr() throws Exception;

    /**
     * Returns a List of Bold Responses Expected for the Current Scenario
     *
     * @throws Exception
     */
     List<String> getBoldBubbleResponsesListForCurrentScenario() throws Exception;

    /**
     * Returns a List of Legal Responses Expected for the Current Scenario
     *
     * @throws Exception
     */
     List<String> getLegalBubbleResponsesListForCurrentScenario() throws Exception;

    /**
     * Returns a List of CTAs Expected for the Current Scenario
     *
     * @throws Exception
     */
     List<String> getCTAResponsesListForCurrentScenario() throws Exception;

    /**
     * Click on a CTAs that matches the text
     *
     * @throws Exception
     */
     void clickOnCTA(String buttonText) throws Exception;

    /**
     * Formats the Json Response String
     * Removes HTML Tags
     * Removes HandDown Emoji
     * Removes Line Feed Characters
     * Normalise the String - removing extra spacing
     * Note --> If legal tag is seen in the msg then ignores the message
     *
     * @throws Exception
     */
     List<String> getCustomNonFormattedLst(String inputText) throws Exception;

    /**
     * Parses the Json Response String
     * Fetches all the text in <b></b> tags and returns it as a list
     * @return List of String that are expected to be Bold
     * @throws Exception
     */
     List<String> getBoldSpringList(String inputText);

    /**
     * Parses the Json Response String
     * Fetches all the text in <legal></legal> tags and returns it as a list
     * @return List of String that are expected to be Legal Text
     * @throws Exception
     */
     List<String> getLegalSpringList(String inputText);

    /**
     * Close the ChatBot Application
     */
     void closeChatBot() throws Exception;

    /**
     * Reset the Response Maps
     */
    void resetResponseMaps();

}
