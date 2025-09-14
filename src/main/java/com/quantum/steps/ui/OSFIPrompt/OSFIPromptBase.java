package com.quantum.steps.ui.OSFIPrompt;

import com.quantum.interfaces.OSFIPromptInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;


public abstract class OSFIPromptBase extends PageObject_Base implements OSFIPromptInterface {
    //OSFI Prompt
    private static final By osfiPromptXpath = By.xpath("//fdc-card//div[starts-with(@class,'fdc-row flow-wrap')]");
    private static final By confirmYourProfileHeader = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.OSFIPrompt.confirmYourProfileHeaderTXT));
    private static final By osfiConfirmationHeader = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.osfiConfirmationHeader));
    private static final By osfiConfirmationSubHeader = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.osfiConfirmationSubHeader));
    private static final By nameLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.osfiNameLabel));
    private static final By occupationLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.osfiOccupationLabel));
    private static final By osfiOccupationText = By.xpath("//app-profile-review//div[@id='osfi-profile-confirmationoccupation-desc']");
    private static final By waysOfBankingLabel = By.xpath("(//span[@id='osfi-profile-confirmationintendeduse-label'])[1]");
    private static final By waysOfBankingText = By.xpath("//app-profile-review//div[@id='osfi-profile-confirmationintendeduse-text']");
    private static final By primaryAddressLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.osfiPrimaryAddressLabel));

    private static final By osfiphysicalAddressText = By.xpath("//div[@id='osfi-profile-confirmationprimary-address']//span");

    private static final By emailLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.osfiEmailLabel));
    private static final By mobileNumberLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.osfiMobileNumberLabel));
    private static final By homeNumberLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.osfiHomeNumberLabel));
    private static final By businessNumberLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.osfiBusinessNumberLabel));
    private static final By osfiConfirmBtn =By.xpath("//fdc-button[@id='osfi-profile-confirmationprimary-button']//button");
    private static final By osfiEditBtn = By.xpath("//app-profile-review//fdc-button[@id='osfi-profile-confirmationlink']//button");
    private static final By missingOccupationError = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.missingOccupationErrorMsg));
    private static final By missingWaysOfBankingError = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.missingWaysOfBankingErrorMsg));
    private static final By missingPhysicalAddressError = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.missingPhysicalAddressErrorMsg));
    private static final By zeroDayConfirmWarningBanner = By.xpath(String.format(".//*[contains(text(),\"%s\")]",LocaleWeb.OSFIPrompt.zeroDayConfirmWarningBanner));
    private static final By mustEditProfileInfoWarningBanner = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.mustEditProfileInfoWarningBanner));
    private static final By osfiRemindMeLaterBtn = By.xpath("//app-profile-review//fdc-button[@id='osfi-profile-confirmationsecondary-button']//button");
    //5.2 OSFI Prompt
    private static final By addressConfirmModal = By.xpath("//app-confirm-address-component[@class='ng-star-inserted']");
    private static final By confirmYourAddressHdr = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.confirmYourAddressHdr));
    private static final By confirmYourAddressBodyTxt = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.OSFIPrompt.confirmYourAddressBodyTxt));
    private static final By youShouldKnowHdr = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.youShouldKnowHdr));
    private static final By youShouldKnowDesTxt = By.xpath("//app-confirm-address-component//div[@id='osfi-address-confirmation-body-text-2']//p");
    private static final By yesItsRightBtn = By.xpath("//app-confirm-address-component//fdc-button[@id='osfi-address-confirmation-correct-address-btn']//button");
    private static final By noItsNotBtn = By.xpath("//app-confirm-address-component//fdc-button[@id='osfi-address-confirmation-incorrect-address-btn']//button");
    private static final By oneMoreThingHdr = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.oneMoreThingHdr));
    private static final By pleaseUpdateImpInfoTxt = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.pleaseUpdateImpInfoTxt));
    private static final By updatePhysicalAddressTxt = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.updatePhysicalAddressTxt));
    private static final By requestingInfoTxt = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.requestingInfoTxt));
    private static final By regulationsTxt = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.regulationsTxt));
    private static final By accuracyTxt = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.OSFIPrompt.accuracyTxt));
    private static final By securityTxt = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.securityTxt));
    private static final By yesItsRightBackBtn = By.xpath("//fdc-button[@id='osfi-correct-address-component-back-btn']//button");
    private static final By letsMakeQuickUpdateHdr = By.xpath("//h1[@id='osfiAddressConfirmationLanding.id-modal-title']//div");
    private static final By updateInfoHdr = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.updateInfoHdr));
    private static final By updateInfoBodyTxt = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.OSFIPrompt.updateInfoBodyTxt));
    private static final By addPhysicalAddressBtn = By.xpath("//fdc-button[@id='osfi-correct-address-component-correct-address-btn']//button");
    private static final By updateInfo = By.xpath("//fdc-button[@id='osfi-incorrect-address-component-correct-address-btn']//button");
    private static final By addressPromptIncorrectAddressRemindMeLaterBtn = By.xpath("//fdc-button[@id='osfi-incorrect-address-component-incorrect-address-btn' and @color='secondary']//button");
    private static final By osfiProfilePromptAPIFailGoToAccounts  = By.xpath("//app-internal-error//fdc-link[@id='internal-error-btn']");
    private static final By osfiAddressPromptAPIFailGoToAccounts  = By.xpath("//fdc-in-page-error//fdc-link[@id='profile-info-modal-inline-page-error']");
    @Override
    public void checkTheContentOfOSFIPrompt() throws Exception {
        //This method will verify texts and labels of the OSFI Prompt
        Logger.logComment("Checking for OSFI Title and Headers");
        waitForAnElementPresenceToBeLocatedBy(confirmYourProfileHeader,AutomationData.WAIT_TIME_60S);
        accountSummary.verifyTextByLocatorAndExpectedText(confirmYourProfileHeader,LocaleWeb.OSFIPrompt.confirmYourProfileHeaderTXT);
        accountSummary.verifyTextByLocatorAndExpectedText(osfiConfirmationHeader,LocaleWeb.OSFIPrompt.osfiConfirmationHeader);
        accountSummary.verifyTextByLocatorAndExpectedText(osfiConfirmationSubHeader,LocaleWeb.OSFIPrompt.osfiConfirmationSubHeader);
        //Checking the Name, Occupation, Ways of Banking and Primary Address labels
        Logger.logComment("Checking Name, Occupation, Ways of Banking and Primary Address Label");
        accountSummary.verifyTextByLocatorAndExpectedText(nameLabel,LocaleWeb.OSFIPrompt.osfiNameLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(occupationLabel,LocaleWeb.OSFIPrompt.osfiOccupationLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(waysOfBankingLabel,LocaleWeb.OSFIPrompt.waysOfBankingLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLabel,LocaleWeb.OSFIPrompt.osfiPrimaryAddressLabel);
        //Check for the contact info labels on OSFI Prompt
        Logger.logComment("Checking the Contact info Labels on OSFI Prompt");
        accountSummary.verifyTextByLocatorAndExpectedText(emailLabel,LocaleWeb.OSFIPrompt.osfiEmailLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(mobileNumberLabel,LocaleWeb.OSFIPrompt.osfiMobileNumberLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(homeNumberLabel,LocaleWeb.OSFIPrompt.osfiHomeNumberLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(businessNumberLabel,LocaleWeb.OSFIPrompt.osfiBusinessNumberLabel);
    }

    @Override
    public void checkIfErrorBannersAreDisplayed() throws Exception {
        //Checking the error banners on OSFI Prompt in Occupation, Ways of Banking and Physical Address sections
        List<String> none = new ArrayList<>();
        none.add(findElementBy(osfiOccupationText).getText());
        none.add(findElementBy(waysOfBankingText).getText());
        none.add(findElementBy(osfiphysicalAddressText).getText());
        boolean noneFound = none.contains("None");
        if (noneFound) {
            Assert.assertEquals(false, isElementExistsOnScreenBy(osfiConfirmBtn), "Confirm button shouldn't be visible,But it is visible");
        } else {
            Assert.assertEquals(true, isElementExistsOnScreenBy(osfiConfirmBtn), "Confirm button should be visible, But it is not visible");
        }
        if (findElementBy(osfiOccupationText).getText() == "None")
            accountSummary.verifyTextByLocatorAndExpectedText(missingOccupationError, LocaleWeb.OSFIPrompt.missingOccupationErrorMsg);
        if (findElementBy(waysOfBankingText).getText() == "None")
            accountSummary.verifyTextByLocatorAndExpectedText(missingWaysOfBankingError, LocaleWeb.OSFIPrompt.missingWaysOfBankingErrorMsg);
        if (findElementBy(osfiphysicalAddressText).getText() == "None")
            accountSummary.verifyTextByLocatorAndExpectedText(missingPhysicalAddressError, LocaleWeb.OSFIPrompt.missingPhysicalAddressErrorMsg);
    }

    @Override
    public void checkTheTypeOfOSFIPrompt() throws Exception {
        //This method will check if the prompt is Standard or Access Restrict and check if the warning banners are present or not
        Logger.logComment("Checking the type of OSFI Prompt");
        if(isElementExistsOnScreenBy(osfiRemindMeLaterBtn)){
            Logger.logComment("OSFI Prompt is Standard prompt");
        } else {
            Logger.logComment("OSFI Prompt is Access Restrict");
            if(isElementExistsOnScreenBy(zeroDayConfirmWarningBanner))
                accountSummary.verifyTextByLocatorAndExpectedText(zeroDayConfirmWarningBanner,LocaleWeb.OSFIPrompt.zeroDayConfirmWarningBanner);
            else if (!findElementBy(zeroDayConfirmWarningBanner).isDisplayed()){
                Logger.logComment("Zero Day Warning banner is not present");
                accountSummary.verifyTextByLocatorAndExpectedText(mustEditProfileInfoWarningBanner, LocaleWeb.OSFIPrompt.mustEditProfileInfoWarningBanner);
            } else {
                Logger.logComment("N/A");
            }
        }
    }

    @Override
    public void clickOnEditOfOSFIPrompt() throws Exception {
        Logger.logComment("Scrolling down and clicking on Edit Button");
        waitForElementToPresentAndDisplayed(osfiEditBtn,AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(osfiEditBtn);
    }

    @Override
    public void verifyTheContentOfAddressPrompt() throws Exception {
        //Waiting for the 5.2 Address OSFI Prompt to be loaded
        Logger.logComment("Waiting for 5.2 OSFI Prompt to be loaded");
        waitForElementToLoadBy(addressConfirmModal, AutomationData.WAIT_TIME_20S);
        //Checking the Content of 5.2 Prompt
        if(isElementExistsOnScreenBy(addressConfirmModal)) {
            //Verifying the Content of 5.2 Prompt
            Logger.logComment("Checking the Content of 5.2 Prompt");
            //Verifying Confirm your Address Header
            accountSummary.verifyTextByLocatorAndExpectedText(confirmYourAddressHdr,LocaleWeb.OSFIPrompt.confirmYourAddressHdr);
            //Verifying Confirm your Address Body Text
            accountSummary.verifyTextByLocatorAndExpectedText(confirmYourAddressBodyTxt, LocaleWeb.OSFIPrompt.confirmYourAddressBodyTxt);
            //Verifying the Primary Address label
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLabel, LocaleWeb.OSFIPrompt.osfiPrimaryAddressLabel);
            //Verifying You should know Header text
            accountSummary.verifyTextByLocatorAndExpectedText(youShouldKnowHdr, LocaleWeb.OSFIPrompt.youShouldKnowHdr);
            //Verifying You should know Body text
            accountSummary.verifyTextByLocatorAndExpectedText(youShouldKnowDesTxt, LocaleWeb.OSFIPrompt.youShouldKnowDesTxt);
        } else {
            throw new Exception("5.2 Prompt is not visible");
        }
    }

    @Override
    public void clickOnYesItsRightBtnOnAddressPrompt() throws Exception {
        //Clicking on Yes it's Right Button on 5.2 OSFI Prompt
        Logger.logComment("Clicking on Yes its Right Button on 5.2 OSFI Prompt");
        scrollToElement(yesItsRightBtn);
        clickElement(yesItsRightBtn);
    }

    @Override
    public void clickOnNoItsNotBtnOnAddressPrompt() throws Exception {
        //Clicking on No it's Not Button on 5.2 OSFI Prompt
        Logger.logComment("Clicking on No its Not CTA on 5.2 OSFI Prompt");
        scrollToElement(noItsNotBtn);
        clickElement(noItsNotBtn);
    }

    @Override
    public void verifyTheContentOnYesItsRightScreenOfAddressPrompt() throws Exception {
        //Verifying the Content on Yes it's Right screen of 5.2 Prompt
        Logger.logComment("Verifying the Content on Yes it's Right screen");
        //Verifying One More Thing Header
        accountSummary.verifyTextByLocatorAndExpectedText(oneMoreThingHdr, LocaleWeb.OSFIPrompt.oneMoreThingHdr);
        //Verifying Update your Information Text
        accountSummary.verifyTextByLocatorAndExpectedText(pleaseUpdateImpInfoTxt, LocaleWeb.OSFIPrompt.pleaseUpdateImpInfoTxt);
        //Verifying Update your Physical Address Text
        accountSummary.verifyTextByLocatorAndExpectedText(updatePhysicalAddressTxt, LocaleWeb.OSFIPrompt.updatePhysicalAddressTxt);
        //Verifying Requesting Info Text
        accountSummary.verifyTextByLocatorAndExpectedText(requestingInfoTxt, LocaleWeb.OSFIPrompt.requestingInfoTxt);
        //Verifying Regulations Text
        accountSummary.verifyTextByLocatorAndExpectedText(regulationsTxt, LocaleWeb.OSFIPrompt.regulationsTxt);
        //Verifying Accuracy Text
        accountSummary.verifyTextByLocatorAndExpectedText(accuracyTxt, LocaleWeb.OSFIPrompt.accuracyTxt);
        //Verifying Security Text
        accountSummary.verifyTextByLocatorAndExpectedText(securityTxt, LocaleWeb.OSFIPrompt.securityTxt);
    }

    @Override
    public void clickOnBackBtnOnYesItsRightScreen() throws Exception {
        //Clicking on Back button on Yes it's Right screen of 5.2 Prompt
        Logger.logComment("Clicking on Back button on Yes it's Right screen of 5.2 Prompt");
        scrollToElement(yesItsRightBackBtn);
        clickElement(yesItsRightBackBtn);
    }

    @Override
    public void verifyTheContentOnNoItsNotScreenOfAddressPrompt() throws Exception {
        //Verifying the Content on No it's Not screen of 5.2 Prompt
        Logger.logComment("Verifying the Content on Yes it's Right screen");
        //Verifying Let's make a Quick update Header
        accountSummary.verifyTextByLocatorAndExpectedText(letsMakeQuickUpdateHdr, LocaleWeb.OSFIPrompt.letsMakeQuickUpdateTxt);
        //Verifying Update Info Header
        accountSummary.verifyTextByLocatorAndExpectedText(updateInfoHdr, LocaleWeb.OSFIPrompt.updateInfoHdr);
        //Verifying Update Info Body Text
        accountSummary.verifyTextByLocatorAndExpectedText(updateInfoBodyTxt, LocaleWeb.OSFIPrompt.updateInfoBodyTxt);
        //Verifying Requesting Info Text
        accountSummary.verifyTextByLocatorAndExpectedText(requestingInfoTxt, LocaleWeb.OSFIPrompt.requestingInfoTxt);
        //Verifying the Regulations Text
        accountSummary.verifyTextByLocatorAndExpectedText(regulationsTxt, LocaleWeb.OSFIPrompt.regulationsTxt);
        //Verifying the Accuracy Text
        accountSummary.verifyTextByLocatorAndExpectedText(accuracyTxt, LocaleWeb.OSFIPrompt.accuracyTxt);
        //Verifying the Security Text
        accountSummary.verifyTextByLocatorAndExpectedText(securityTxt, LocaleWeb.OSFIPrompt.securityTxt);
    }

    @Override
    public void clickOnAddPhysicalAddressBtnOnAddressPrompt() throws Exception{
        //Clicking on Add Physical address button on Yes it's right screen of 5.2 prompt
        Logger.logComment("Clicking on Add Physical Address button on Yes it's right screen of 5.2 Prompt");
        waitForAnElementPresenceToBeLocatedBy(addPhysicalAddressBtn, AutomationData.WAIT_TIME_10S);
        scrollToElement(addPhysicalAddressBtn);
        clickElement(addPhysicalAddressBtn);
    }

    @Override
    public void clickOnUpdateInfoButton() throws Exception {
        //Clicking on UpdateInfo button from No its no Right screen of 5.2 Prompt
        Logger.logComment("Clicking on UpdateInfo button from No it's Not Right screen of 5.2 Prompt");
        clickElement(updateInfo);
    }

    @Override
    public void clickOnConfirmOfOSFIPrompt() throws Exception {
        Logger.logComment("Scrolling down and clicking on Confirm Button");
        clickElementBy(osfiConfirmBtn,30);
    }

    @Override
    public void clickOnRemindMeLaterIncorrectAddressOnAddressPrompt() throws Exception{
        Logger.logComment("Clicking on Remind Me Later button on Incorect address screen of 5.2 prompt");
        clickElementBy(addressPromptIncorrectAddressRemindMeLaterBtn,30);
    }

    @Override
    public void clickOnGoToAccountsPageOnProfilePromptFullError() throws Exception{
        Logger.logComment("Clicking on Go to accounts link on 1.4 Full Error page ");
        clickElementBy(osfiProfilePromptAPIFailGoToAccounts,30);
    }
    @Override
    public void clickOnGoToAccountsPageOnAddressPromptError() throws Exception{
        Logger.logComment("Clicking on Go to accounts link on 5.2 Error");
        clickElementBy(osfiAddressPromptAPIFailGoToAccounts,30);
    }
}
