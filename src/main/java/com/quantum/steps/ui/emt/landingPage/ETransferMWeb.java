package com.quantum.steps.ui.emt.landingPage;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.emt.autoDeposit.form.AutoDepositFormBase;
import com.quantum.steps.ui.emt.history.cancel.CancelMoneyTransferMobile;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class ETransferMWeb extends ETransferBase {

    protected static String sendMoney = LocaleMobile.EMTLanding.sendMoney;
    protected static String requestMoney = LocaleMobile.EMTLanding.requestMoney;
    private static String manageContacts = LocaleMobile.EMTLanding.manageContacts;
    private static String manageAutoDeposit = LocaleMobile.EMTLanding.manageAutoDeposit;
    private static String viewHistory = LocaleMobile.EMTLanding.viewHistory;

    private static String sendMoneyLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.EMTLanding.sendMoney);
    private static String contactUsLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.EMTLanding.contactUs);
    private static String eTransferLocator = String.format("//*[contains(@aria-label,'%s')]", LocaleMobile.EMTLanding.eTransferOption);
    private static String eTransferHistoryLocator = String.format("//*[contains(@ng-reflect-line1,\"%s\")]", LocaleMobile.EMTLanding.viewHistory);

    @Override
    public void navigateToETransfer() throws Exception {
        Logger.logAction("Navigate to eTransfer menu options");
        common.selectTabBarMoreMenu();
        waitForElementToLoadByLocator(eTransferLocator, AutomationData.WAIT_TIME_5_MS);
        clickElementByXPath(eTransferLocator);
        common.waitForLoadingIndicatorToDisappear();
    }

    @Override
    public void waitForEMTLandingScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(sendMoneyLocator);
    }

    @Override
    public void waitForEMTScreenToLoad() throws Exception {
        Logger.logAction(String.format("Wait for %s Form elements to be available in the screen", eTransfer.getEMTTransactionType()));
        String emtOptionLocator, emtOption;
        emtOption = eTransfer.getEMTTransactionType();
        if (emtOption.equalsIgnoreCase(sendMoney)) {
            emtOptionLocator = String.format("//*[contains(text(),'%s')]", sendMoney);
        } else if (emtOption.equalsIgnoreCase(requestMoney)) {
            emtOptionLocator = String.format("//*[contains(text(),'%s')]", requestMoney);
        } else if (emtOption.equalsIgnoreCase(EMT_OPTION_MANAGE_AUTO_DEPOSIT)) {
            emtOptionLocator = String.format("//*[contains(text(),'%s')]", EMT_OPTION_MANAGE_AUTO_DEPOSIT);
        } else if (emtOption.equalsIgnoreCase(AutoDepositFormBase.autoDepositFormTitle)) {
            emtOptionLocator = String.format("//*[contains(text(),'%s')]", AutoDepositFormBase.autoDepositFormTitle);
        } else if (emtOption.equalsIgnoreCase(CancelMoneyTransferMobile.cancelTransferTitle)) {
            emtOptionLocator = String.format("//*[contains(text(),'%s')]", emtOption);
        } else if (emtOption.equals(LocaleMobile.EMTLanding.receiveMoney)) {
            emtOptionLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.ReceiveMoney.formTitle);
        } else if (emtOption.equals(LocaleMobile.EMTLanding.fulFillRequest)) {
            emtOptionLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.FulFillMoney.formTitle);
        } else {
            throw new Exception(String.format("Provided EMT option - %s is not added to waitForEMTScreenToLoad method so add this option", emtOption));
        }
        waitForElementToLoadByLocator(emtOptionLocator, AutomationData.WAIT_TIME_30_MS);
    }

    @Override
    public void waitForEMTScreenToLoad(String emtOption) throws Exception {
        Logger.logAction(String.format("Wait for - %s form to load", emtOption));
        String emtOptionLocator = String.format("//*[contains(text(),'%s')]", emtOption);
        waitForElementToLoadByLocator(emtOptionLocator, AutomationData.WAIT_TIME_60_MS);
    }

    @Override
    public WebElement verifyETransferMenuItemExists(String option) throws Exception {
        option = getEMTOption(option);
        waitForEMTScreenToLoad(option);
        WebElement menuElement = findElementByText(option);
        Assert.assertNotNull(menuElement, String.format("EMT option not found: '%s'", option));
        return menuElement;
    }

    @Override
    public void selectEMTTypeMenuOption(String option) throws Exception {
        Logger.logComment(String.format("Selecting eTransfer option: '%s'", option));
        option = getEMTOption(option);
        findElementAndClickByText(option);
        // For EMT option selected as 'Manage AutoDeposit', the form is 'Register for Autodeposit'
        if (option.equals(manageAutoDeposit)) {
            option = AutoDepositFormBase.autoDepositFormTitle;
        }
        eTransfer.setEMTTransactionType(option);
        common.waitForLoadingIndicatorToDisappear();
    }

    /**
     * get language agnostic EMT option
     *
     * @param option - EMT menu option
     * @return - EMT Menu option based on user's language
     */
    private String getEMTOption(String option) throws Exception {
        String emtOption;
        if (option.equalsIgnoreCase(EMT_OPTION_SEND_MONEY) || option.equalsIgnoreCase(sendMoney)) {
            emtOption = sendMoney;
        } else if (option.equalsIgnoreCase(EMT_OPTION_MANAGE_AUTO_DEPOSIT) || option.equalsIgnoreCase(manageAutoDeposit)) {
            emtOption = manageAutoDeposit;
        } else if (option.equalsIgnoreCase(EMT_OPTION_MANAGE_CONTACTS) || option.equalsIgnoreCase(manageContacts)) {
            emtOption = manageContacts;
        } else if (option.equalsIgnoreCase(EMT_OPTION_REQUEST_MONEY) || option.equalsIgnoreCase(requestMoney)) {
            emtOption = requestMoney;
        } else if (option.equalsIgnoreCase(EMT_OPTION_REVIEW_HISTORY) || option.equalsIgnoreCase(viewHistory)) {
            emtOption = viewHistory;
        } else {
            Logger.logWarning(String.format("Unable to Identify EMT Option: %s", option));
            throw new Exception(String.format("Unable to Identify EMT Option: %s", option));
        }
        return emtOption;
    }

    @Override
    public void navigateToManageAutoDeposit() throws Exception {

    }

    @Override
    public void verifyEMTAmountInLineError() throws Exception {

    }

    @Override
    public void verifyEMTAccountInLineError() throws Exception {

    }

    @Override
    public void verifySecurityQuestionInLineError() throws Exception {

    }

    @Override
    public void verifyEMTMaxAmountLimitInlineError() throws Exception {

    }

    @Override
    public boolean isMoneyRequest() throws Exception {
        return eTransfer.getEMTTransactionType().equalsIgnoreCase(ETransferBase.requestMoney);
    }

    @Override
    public boolean isMoneyTransfer() throws Exception {
        return eTransfer.getEMTTransactionType().equalsIgnoreCase(ETransferMobile.sendMoney);
    }

    @Override
    public boolean isAutoDepositRegistration() throws Exception {
        return eTransfer.getEMTTransactionType().equalsIgnoreCase(AutoDepositFormBase.autoDepositFormTitle);
    }

    @Override
    public boolean isManageContacts() throws Exception {
        return eTransfer.getEMTTransactionType().equalsIgnoreCase(EMT_OPTION_MANAGE_CONTACTS);
    }

    @Override
    public boolean isEMTReviewHistory() throws Exception {
        return eTransfer.getEMTTransactionType().equalsIgnoreCase(EMT_OPTION_REVIEW_HISTORY);
    }

    @Override
    public boolean isCancelETransfer() throws Exception {
        throw new Exception("isCancelETransfer() Not yet implemented for Mobile Web");
    }

    @Override
    public void verifyETransfersTabsLoaded() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnSendOrRequestMoneyTab() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnETransferHistoryTab() throws Exception {
        waitForElementToLoadByLocator(eTransferHistoryLocator, AutomationData.WAIT_TIME_5_MS);
        clickElementByXPath(eTransferHistoryLocator);
    }

    @Override
    public void clickOnManageAutoDepositTab() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyEMTRecipientCardOnETransfer() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyEMTHistoryOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyETransferEmailAddressOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyAddSearchAContactOnSendOrRequestMoney() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyAutoDepositSettingTileOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyExpandedContactCard(int index) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyCollapsedContactCard(int index) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void enterSearchContactChar(String inputTxt) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyContactsPredictiveSearchResults() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clearSearchContactInput() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void selectContactsPredictiveSearchResult(int index) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnContactCard(int index) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnAddContactLink() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyAddContactTakeOver() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void enterContactName(String name) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void enterEmail(String email) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void resetContactDataObject() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnAddContactButtonOnTakeOver() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyAddContactSuccessModal() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnAllDoneButtonOnModal() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyNewAddedEMTRecipientCardOnETransfer() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnEditYourEMTEmailAddress() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyEditEmailAddressModal() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clearEditYourEMTEmailAddress() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void enterEditYourEMTEmailAddress(String email) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnUpdateEmailButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyMandatoryYourEMTEmailAddressError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyInvalidYourEMTEmailAddressError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void getRegisteredEMTEmailAddress() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnRequestMoneyButton(int index) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnSendMoneyButton(int index) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyEditContactTakeOver() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void updateLanguageOtherThanDefault(String existingEmail) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnSendMoneyOnAutoDepositContactCard() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnAddAutoDepositEmail() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyPendingADCreatedInSessionOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyDeletedADInSessionOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyEditedADInSessionOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnAddAutoDepositEmailButtonOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyNoAccountToCreditErrorBanner() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyOpenAnAccountStateLandingPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyErrorStateLandingPage(List<String> expectedContentList) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyMandatoryNameInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyMandatoryEmailInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifySpecialCharNameInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifySpecialCharEmailInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void enterDuplicateContactName() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void enterDuplicateEmail() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyDuplicateRecipientNameErrorBanner() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyDuplicateRecipientEmailErrorBanner() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clearContactName() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clearContactEmail() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnSendMoneyButtonOnModal() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnRequestMoneyButtonOnModal() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void updateContactName(String existingName, String updatedName) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void updateEmail(String existingEmail, String updatedEmail) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public boolean isReceiveMoney() {
        try {
            return eTransfer.getEMTTransactionType().equalsIgnoreCase(LocaleMobile.EMTLanding.receiveMoney);
        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public void verifyEmptyEMTLandingPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnShowMoreContacts() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnShowLessContacts() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyShowMoreShowLess() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }
}
