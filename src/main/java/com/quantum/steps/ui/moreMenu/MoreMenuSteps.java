package com.quantum.steps.ui.moreMenu;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.When;

public class MoreMenuSteps extends PageObject_Base {

    /**
     * Click on the More tab button
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Click on the More Tab Button")
    public void clickMoreTab() throws Exception {
        Logger.logStep(String.format("Click on More Tab Button"));
        common.selectTabBarMoreMenu();
    }

    /**
     * Validate every link within More Menu
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Validate every link within More Menu")
    public void validateMoreMenuLinks() throws Exception {
        Logger.logStep(String.format("Validate every link within More Menu"));
        moreMenu.validateMenuOptions();
    }

    /**
     * Click on a specific external link within the More Menu
     *
     * @param externalLink label of external link to be clicked
     * @throws Exception
     */
    @QAFTestStep
    @Given("Click on \"(.+)\" External Link from More Menu")
    public void followExternalLink(String externalLink) throws Exception {
        Logger.logStep(String.format("Click on %s External Link from More Menu", externalLink));
        String translatedExternalLink = "";
        switch (externalLink) {
            case "Open a bank account":
                translatedExternalLink = LocaleMobile.MoreMenuTab.openBankAccountSection;
                break;
            case "Apply for a credit card":
                translatedExternalLink = LocaleMobile.MoreMenuTab.applyForCreditCardSection;
                break;
            case "Apply for a line of credit":
                translatedExternalLink = LocaleMobile.MoreMenuTab.applyForLineOfCreditSection;
                break;
            case "E-TRANSFER":
                translatedExternalLink = LocaleMobile.MoreMenuTab.interacSection;
                break;
            default:
                throw new Exception(String.format("'%s' option not yet implemented !!!"));
        }
        moreMenu.followExternalLink(translatedExternalLink);
    }

    /**
     * Click on a specific option within the Pay & Transfer Menu
     *
     * @param optionName label of option to be clicked
     * @throws Exception
     */
    @QAFTestStep
    @Given("Click on Pay and Transfer: \"(.+)\"")
    public void clickPayAndTransferOption(String optionName) throws Exception {
        Logger.logStep(String.format("Click on Pay and Transfer: %s", optionName));
        String translatedOptionName = "";
        switch (optionName) {
            case "TRANSFER":
                translatedOptionName = LocaleMobile.Transfer.transferOptionLabel;
                break;
            case "PAY A BILL":
                translatedOptionName = LocaleMobile.Transfer.billPaymentOptionLabel;
                break;
            case "E-TRANSFER":
                translatedOptionName = LocaleMobile.Transfer.eTransferOptionLabel;
                break;
            default:
                throw new Exception(String.format("'%s' option not yet implemented !!!"));
        }
        moreMenu.clickPayAndTransferOption(translatedOptionName);
    }
}
