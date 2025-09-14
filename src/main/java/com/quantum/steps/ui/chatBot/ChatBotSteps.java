/**
 * ChatBot related steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 23rd May 2023
 */
package com.quantum.steps.ui.chatBot;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.When;
import org.testng.asserts.SoftAssert;

public class ChatBotSteps extends PageObject_Base {
    @QAFTestStep
    @When("^ChatBot - Enter an utterance$")
    public void enterUtteranceInChatBot() throws Exception {
        chatBot.enterUtterance();
    }

    @QAFTestStep
    @When("^ChatBot - Click on the chatbot icon$")
    public void clickOnChatBotIcon() throws Exception {
        chatBot.clickOnChatBotIcon();
    }

    @QAFTestStep
    @When("^ChatBot - User click on Pay a Bill CTA$")
    public void clickOnPayABillCTA() throws Exception {
        chatBot.clickOnPayABillCTA();
    }


    @QAFTestStep
    @When("^ChatBot - Verify home screen$")
    public void verifyChatBotHomeScreen() throws Exception {
        chatBot.verifyChatBotHomeScreen();
    }

    @QAFTestStep
    @When("^ChatBot - Verify the utterance bubble responses and cta's$")
    public void verifyUtteranceResponses() throws Exception {
        initializeSoftAssert();
        chatBot.verifyUtteranceResponseBubbles();
        chatBot.verifyUtteranceResponseCTAs();
        softAssertFinalAssertion();
    }

    @QAFTestStep
    @When("^ChatBot - Close ChatBot$")
    public void closeChatBot() throws Exception {
        chatBot.closeChatBot();
    }

    @QAFTestStep
    @When("^ChatBot - Reset Response Maps$")
    public void resetResponseMaps() {
        chatBot.resetResponseMaps();
    }

}
