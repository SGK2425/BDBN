package com.quantum.steps.ui.chatBot;

import com.quantum.locale.LocaleBase;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Quotes;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class ChatBotMobile extends ChatBotBase {

    private final By appHeaderChatBotIcon = By.xpath("//*[@id='hps-dva']//*[contains(@class,'header-link-icon')]");


    @Override
    public void enterUtterance() throws Exception {
        String randomUtterance = getRandomUtteranceForCurrentScenario();
        Logger.logAction(String.format("Entering an Utterance '%s'", randomUtterance));
        findElementBy(chatBotTextArea).sendKeys(randomUtterance);
        findElementBy(chatBotSubmit).click();
    }

    @Override
    public void clickOnChatBotIcon() throws Exception {
        Logger.logAction("Click Chat Bot Icon");
        waitForAnElementPresenceToBeLocatedBy(appHeaderChatBotIcon, AutomationData.WAIT_TIME_20S);
        findElementBy(appHeaderChatBotIcon).click();
        BaseTest.isChatBotAvailable.set(isElementExistsOnScreenBy(chatBotScreen, AutomationData.WAIT_TIME_10S));

    }

    @Override
    public void clickOnPayABillCTA() throws Exception {
        Logger.logAction("Click Pay a Bill CTA");
        clickOnCTA(LocaleBase.chatBot.payABillCTA);
    }

    @Override
    public void closeChatBot() throws Exception {
        Logger.logAction("Click Close Chat Bot");
        findElementBy(chatBotClose).click();
    }


    @Override
    public void verifyChatBotHomeScreen() throws Exception {
        Logger.logAction("Verifying Chat Bot Home Page");
        waitForElementToLoadBy(chatBotTitle, AutomationData.WAIT_TIME_60S);
        String actualTitle = findElementBy(chatBotTitle).getText();
        Assert.assertEquals(actualTitle, LocaleBase.chatBot.chatBotTitle, "Chat Bot Title not matching");
    }

    @Override
    public void verifyUtteranceResponseBubbles() throws Exception {
        ConcurrentHashMap<String, Integer> currentResponseBubbleMap = getBubbleRegularTextMap();
        SoftAssert softAssert = getSoftAssertObject();
        ConcurrentHashMap<String, Integer> currentBoldTextMap = getBubbleBoldTextMap();
        ConcurrentHashMap<String, Integer> currentLegalTextMap = getBubbleLegalTextMap();
        List<String> expectedRegularRespList = getBblRegularResponsesListForCurrSnr();
        List<String> expectedBoldRespList = getBoldBubbleResponsesListForCurrentScenario();
        List<String> expectedLegalRespList = getLegalBubbleResponsesListForCurrentScenario();
        //Loop to verify legal <legal> Text
        for (String expectedLegalRes : expectedLegalRespList) {
            int expectedCount = 1;
            Logger.logComment("Verifying legal Text in the app: " + expectedLegalRes);
            By expectedLegalBubble = By.xpath(String.format(chatBotLegalBubbleTxt, Quotes.escape(expectedLegalRes)));
            if (currentLegalTextMap.containsKey(expectedLegalRes)) {
                expectedCount = currentLegalTextMap.get(expectedLegalRes) + 1;
                currentLegalTextMap.put(expectedLegalRes, expectedCount);
            } else {
                currentLegalTextMap.put(expectedLegalRes, expectedCount);
            }
            softAssert.assertTrue(isElementExistsOnScreenBy(expectedLegalBubble, AutomationData.WAIT_TIME_10S), String.format("'%s' Legal Txt Bot Response Message Bubble is not displayed", expectedLegalRes));
            List<WebElement> actualElementsList = new ArrayList<>();
            try {
                actualElementsList = findElementsBy(expectedLegalBubble);
                softAssert.assertEquals(actualElementsList.size(), expectedCount,
                        String.format("Actual '%s' and Expected '%s' count don't match for Legal text '%s'", actualElementsList.size(), expectedCount, expectedLegalBubble));
            } catch (Exception e) {
                Logger.logWarning(String.format("Elements with Locator '%s' not seen on the screen", expectedLegalBubble));
                softAssert.assertTrue(actualElementsList.size() > 0, String.format("Legal Txt Bot Response Message Bubble with Locator '%s' not seen on the screen", expectedLegalBubble));
            }
            setBubbleLegalTextMap(currentLegalTextMap);
            Logger.logComment("Current legal Response Bubble Map : " + getBubbleLegalTextMap());
        }
        //Loop for Regular Bold Text
        for (String expectedRegularText : expectedRegularRespList) {
            int expectedCount = 1;
            Logger.logComment("Verifying Regular Text in the app: " + expectedRegularText);
            By expectedBubble = By.xpath(String.format(chatBotRegularBubble, Quotes.escape(expectedRegularText)));
            if (currentResponseBubbleMap.containsKey(expectedRegularText)) {
                expectedCount = currentResponseBubbleMap.get(expectedRegularText) + 1;
                currentResponseBubbleMap.put(expectedRegularText, expectedCount);
            } else {
                currentResponseBubbleMap.put(expectedRegularText, expectedCount);
            }
            softAssert.assertTrue(isElementExistsOnScreenBy(expectedBubble, AutomationData.WAIT_TIME_10S), String.format("'%s' Regular Txt Bot Response Message Bubble is not displayed", expectedRegularText));
            List<WebElement> actualElementsList = new ArrayList<>();
            try {
                actualElementsList = findElementsBy(expectedBubble);
                softAssert.assertEquals(actualElementsList.size(), expectedCount,
                        String.format("Actual '%s' and Expected '%s' count don't match for Regular text '%s'", actualElementsList.size(), expectedCount, expectedRegularText));
            } catch (Exception e) {
                Logger.logWarning(String.format("Elements with Locator '%s' not seen on the screen", expectedBubble));
                softAssert.assertTrue(actualElementsList.size() > 0, String.format("Regular Txt Bot Response Message Bubble with Locator '%s' not seen on the screen", expectedBubble));
            }
            setBubbleRegularTextMap(currentResponseBubbleMap);
            Logger.logComment("Current Regular Response Bubble Map : " + getBubbleRegularTextMap());
        }
        //Loop for Bold <B> Text
        for (String expectedBoldRes : expectedBoldRespList) {
            int expectedCount = 1;
            Logger.logComment("Verifying Bold Text in the app: " + expectedBoldRes);
            By expectedBoldBubble = By.xpath(String.format(chatBotBoldBubbleTxt, Quotes.escape(expectedBoldRes)));
            if (currentBoldTextMap.containsKey(expectedBoldRes)) {
                expectedCount = currentBoldTextMap.get(expectedBoldRes) + 1;
                currentBoldTextMap.put(expectedBoldRes, expectedCount);
            } else {
                currentBoldTextMap.put(expectedBoldRes, expectedCount);
            }
            softAssert.assertTrue(isElementExistsOnScreenBy(expectedBoldBubble, AutomationData.WAIT_TIME_10S), String.format("'%s' Bold Txt Bot Response Message Bubble is not displayed", expectedBoldRes));
            List<WebElement> actualElementsList = new ArrayList<>();
            try {
                actualElementsList = findElementsBy(expectedBoldBubble);
                softAssert.assertTrue(actualElementsList.size() >= expectedCount,
                        String.format("Actual '%s' and Expected '%s' count don't match for Bold text '%s'", actualElementsList.size(), expectedCount, expectedBoldRes));
            } catch (Exception e) {
                Logger.logWarning(String.format("Elements with Locator '%s' not seen on the screen", expectedBoldBubble));
                softAssert.assertTrue(actualElementsList.size() > 0, String.format("Bold Txt Bot Response Message Bubble with Locator '%s' not seen on the screen", expectedBoldBubble));
            }
            setBubbleBoldTextMap(currentBoldTextMap);
            Logger.logComment("Current Bold Response Bubble Map : " + getBubbleBoldTextMap());
        }

        setSoftAssertObject(softAssert);
    }

    @Override
    public void verifyUtteranceResponseCTAs() throws Exception {
        SoftAssert softAssert = getSoftAssertObject();
        List<String> expectedCTAList = getCTAResponsesListForCurrentScenario();
        for (String expectedCTA : expectedCTAList) {
            By expectedCTAButton;
            //Thumbs up and Thumbs down button validation
            if (expectedCTA.contains("Thumbs up")) {
                softAssert.assertTrue(isElementExistsOnScreenBy(thumb_upButton, AutomationData.WAIT_TIME_10S), "Thump-up icon is not displayed");
                softAssert.assertTrue(isElementExistsOnScreenBy(thumb_downButton, AutomationData.WAIT_TIME_10S), "Thump-down icon is not displayed");
                softAssert.assertTrue(isElementExistsOnScreenBy(wasThisHelpFulText, AutomationData.WAIT_TIME_10S), String.format("'%s' is not displayed", wasThisHelpFulText));
            } else {
                expectedCTAButton = By.xpath(String.format(chatBotButton, expectedCTA));
                softAssert.assertTrue(isElementExistsOnScreenBy(expectedCTAButton, AutomationData.WAIT_TIME_10S), String.format("'%s' CTA is not displayed", expectedCTA));
            }
        }
        setSoftAssertObject(softAssert);
    }


}