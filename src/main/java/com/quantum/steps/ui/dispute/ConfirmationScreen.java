/**
 * @Author - Created by Rama Reddy on 3rd Dec, 2019
 *  * This class is used to verify dispute confirmation screen content and capture confirmation number for verification purpose
 */
package com.quantum.steps.ui.dispute;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMobile;
import cucumber.api.java.en.Then;
import org.testng.Assert;

public class ConfirmationScreen extends PageObject_Base {

    //declaration - static Texts and labels
    protected static String confirmationScreenTitle = "re on the case!";
    protected static String confirmationNumberLabel = "Confirmation #";
    protected static String getBackMessagePart1 = "We’ll get back to you via ";
    protected static String getBackMessagePart2 = "‘My Messages’ in Online Banking";
    protected static String confirmationScreenPara2 = "We might also get in touch by phone or mail for more information or documents.";
    protected static String headsUpMessage = " Any money credited to your account is temporary until we finalize your dispute.";

    //Locators
    public static String confirmationScreenTitleLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, confirmationScreenTitle);
    public static String confirmationNumberLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, confirmationNumberLabel);
    public static String getBackMessagePart1Locator = String.format("//*[%s='%s']", CommonFunctionsMobile.idType, getBackMessagePart1);
    public static String getBackMessagePart2Locator = String.format("//*[%s='%s']", CommonFunctionsMobile.idType, getBackMessagePart2);
    public static String confirmationScreenPara2Locator = String.format("//*[%s='%s']", CommonFunctionsMobile.idType, confirmationScreenPara2);
    public static String headsUpMessageLocator = String.format("//*[%s='%s']", CommonFunctionsMobile.idType, headsUpMessage);


    /**
     * Wait for Dispute Confirmation screen to load
     * @throws Exception
     */
    void waitForDisputeConfirmationScreen() throws Exception {
        Logger.logAction("Waiting for Dispute Confirmation screen to load");
        waitForElementToLoadByLocator(confirmationScreenTitleLocator);
    }

    /**
     * Verify dispute Confirmation Screen Content
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify dispute confirmation screen content and select all done")
    public void verifyDisputeConfirmationAndDismissScreen() throws Exception {
        Logger.logAction("Verify dispute Confirmation Screen Content");
        String confirmationNumber, getBackMessagePart1FromScreen, getBackMessagePart2FromScreen, confirmationScreenPara2FromScreen, headsUpMessageFromScreen;
        waitForDisputeConfirmationScreen();

        confirmationNumber = getConfirmationNumber();
        Logger.logComment("Confirmation number for this dispute is: " + confirmationNumber);
        dispute.setDisputeConfirmationNumber(confirmationNumber);

        getBackMessagePart1FromScreen = getElementTextByXPath(getBackMessagePart1Locator);
        Assert.assertTrue(getBackMessagePart1FromScreen.equalsIgnoreCase(getBackMessagePart1), String.format("We’ll get back to you via message: (`%s`), is not matching with: (`%s`)", getBackMessagePart1FromScreen, getBackMessagePart1));

        getBackMessagePart2FromScreen = getElementTextByXPath(getBackMessagePart2Locator);
        Assert.assertTrue(getBackMessagePart2FromScreen.equalsIgnoreCase(getBackMessagePart2), String.format("'My Messages’ in Online Banking: (`%s`), is not matching with: (`%s`)", getBackMessagePart2FromScreen, getBackMessagePart2));

        confirmationScreenPara2FromScreen = getElementTextByXPath(confirmationScreenPara2Locator);
        Assert.assertTrue(confirmationScreenPara2FromScreen.equalsIgnoreCase(confirmationScreenPara2), String.format("We might also get in touch by phone or mail for more information or documents. (`%s`), is not matching with: (`%s`)", confirmationScreenPara2FromScreen, confirmationScreenPara2));

        headsUpMessageFromScreen = getElementTextByXPath(headsUpMessageLocator);
        Assert.assertTrue(headsUpMessageFromScreen.equalsIgnoreCase(headsUpMessage), String.format("Any money credited to your account is temporary.. message: (`%s`), is not matching with: (`%s`)", headsUpMessageFromScreen, headsUpMessage));

        scrollAndSelectButtonByName(CommonFunctionsMobile.allDone);
    }

    /**
     * extract and format confirmation number received from application
     * @return  - Return formatted confirmation number
     */
    private String getConfirmationNumber() throws Exception {
        Logger.logAction("Get confirmation number from dispute confirmation screen");
        String confirmationNumber;
        confirmationNumber = getWebElementText(confirmationDispute.confirmationNumberLabelLocator).split("#")[1].split("We")[0].replace(" ", "");
        //confirmationNumber = > Confirmation #2031523
        return confirmationNumber;
    }

    /**
     * Submit dispute form and verify confirmation screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Submit dispute form and verify confirmation screen and dismiss screen")
    public void submitDisputeAndVerifyAndDismissConfirmationScreen() throws Exception {
        Logger.logAction("Submit dispute form and verify confirmation screen, then dismiss confirmation screen");
        reviewDisputeScreen.submitDisputeForm();
        verifyDisputeConfirmationAndDismissScreen();
        disputeForm.confirmTransactionListScreenIsDisplayed();
    }

}
