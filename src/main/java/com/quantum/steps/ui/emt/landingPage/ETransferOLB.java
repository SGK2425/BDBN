/**
 * eTransfer olb methods to be defined in here. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.emt.landingPage;

import com.quantum.locale.LocaleOLB;
import com.quantum.steps.Logger;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ETransferOLB extends ETransferBase {

    public final String paymentAndTransfersTabID = "menuPT";
    public final String interacETransfers = "//*[@title='Interac e-Transfers']|//a[contains(.,'Interac e-Transfers')]|//*[@id='sideMenu']//a[contains(.,'Virements')]";
    public final String eTransferHeaderID = "mainHeader";
    public final String EMT_MENU_ITEM = "//*[@id='sideMenu']//a[contains(.,'%s')]";
    public final String ETRANSFER_HISTORY_HEADER = "Interac e-Transfer History";
    public final String ETRANSFER_HISTORY_MENU = "e-Transfer History";

    private static String menuSendMoney = "Send e-Transfer";
    private static String menuManageRecipients = "Manage Tecipients";
    private static String menuHistory = "e-Transfer History";

    private static String titleSendMoney = "Send e-transfer";
    private static String titleManageRecipients = "Manage recipients";
    private static String titleHistory = "Interac e-Transfer History";

    protected static String requestMoney = LocaleOLB.EMTLanding.requestMoney;
    protected static String cancelEtransfer = LocaleOLB.EMTLanding.cancelEtransfer;
    protected static String sendMoney = LocaleOLB.EMTLanding.sendMoney;
    protected static String autoDepositRegistration = LocaleOLB.EMTLanding.manageAutoDeposit;


    /**
     * Get the e-Transfer Screen Header texts based on menu option selected
     *
     * @param option e-Transfer option selected
     * @return expected header text
     * @throws Exception
     */
    private String getETransferHeaderTitle(String option) throws Exception {
        if (option.equals(menuSendMoney)) {
            return titleSendMoney;
        } else if (option.equals(menuManageRecipients)) {
            return titleManageRecipients;
        } else if (option.equals(menuHistory)) {
            return titleHistory;
        } else {
            return option;
        }
    }

    @Override
    public void navigateToETransfer() throws Exception {
        Logger.logComment("Navigating to INTERAC e-Transfer page");
        findElementAndClickByID(paymentAndTransfersTabID);
        findElementAndClickByXpath(interacETransfers);
    }

    @Override
    public void waitForEMTLandingScreenToLoad() throws Exception {
        waitForElementToLoadByID(eTransferHeaderID);
    }

    @Override
    public void waitForEMTScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForEMTScreenToLoad(String emtOption) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public WebElement verifyETransferMenuItemExists(String option) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectEMTTypeMenuOption(String option) throws Exception {
        String emtMenuItem = String.format(EMT_MENU_ITEM, option);
        findElementAndClickByXpath(emtMenuItem);
        String expectedHeader = option;

        // EMT history menu item and page header is different
        if (option.equals(ETRANSFER_HISTORY_MENU)) {
            expectedHeader = ETRANSFER_HISTORY_HEADER;
        }
        // Verify that header is loaded
        verifyElementIDHasText(eTransferHeaderID, getETransferHeaderTitle(option));
        eTransfer.setEMTTransactionType(option);
    }

    @Override
    public void navigateToManageAutoDeposit() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEMTAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEMTAccountInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifySecurityQuestionInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEMTMaxAmountLimitInlineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public boolean isMoneyRequest() throws Exception {
        return eTransfer.getEMTTransactionType().equalsIgnoreCase(ETransferOLB.requestMoney);
    }

    @Override
    public boolean isMoneyTransfer() throws Exception {
        return eTransfer.getEMTTransactionType().equalsIgnoreCase(ETransferOLB.sendMoney);
    }

    @Override
    public boolean isAutoDepositRegistration() throws Exception {
        return eTransfer.getEMTTransactionType().equalsIgnoreCase(ETransferOLB.autoDepositRegistration);
    }

    @Override
    public boolean isManageContacts() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public boolean isEMTReviewHistory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public boolean isCancelETransfer() throws Exception {
        return eTransfer.getEMTTransactionType().equalsIgnoreCase(ETransferOLB.cancelEtransfer);
    }

    @Override
    public void verifyETransfersTabsLoaded() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnSendOrRequestMoneyTab() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnETransferHistoryTab() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnManageAutoDepositTab() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEMTRecipientCardOnETransfer() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEMTHistoryOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyETransferEmailAddressOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAddSearchAContactOnSendOrRequestMoney() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAutoDepositSettingTileOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyExpandedContactCard(int index) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyCollapsedContactCard(int index) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterSearchContactChar(String inputTxt) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyContactsPredictiveSearchResults() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clearSearchContactInput() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectContactsPredictiveSearchResult(int index) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnContactCard(int index) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnAddContactLink() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAddContactTakeOver() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterContactName(String name) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterEmail(String email) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void resetContactDataObject() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnAddContactButtonOnTakeOver() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAddContactSuccessModal() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnAllDoneButtonOnModal() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyNewAddedEMTRecipientCardOnETransfer() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnEditYourEMTEmailAddress() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEditEmailAddressModal() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clearEditYourEMTEmailAddress() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterEditYourEMTEmailAddress(String email) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnUpdateEmailButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMandatoryYourEMTEmailAddressError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyInvalidYourEMTEmailAddressError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getRegisteredEMTEmailAddress() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnRequestMoneyButton(int index) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnSendMoneyButton(int index) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEditContactTakeOver() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void updateLanguageOtherThanDefault(String existingEmail) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnSendMoneyOnAutoDepositContactCard() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnAddAutoDepositEmail() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyPendingADCreatedInSessionOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyDeletedADInSessionOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEditedADInSessionOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnAddAutoDepositEmailButtonOnLandingPage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyNoAccountToCreditErrorBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyOpenAnAccountStateLandingPage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyErrorStateLandingPage(List<String> expectedContentList) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMandatoryNameInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMandatoryEmailInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifySpecialCharNameInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifySpecialCharEmailInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterDuplicateContactName() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterDuplicateEmail() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyDuplicateRecipientNameErrorBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyDuplicateRecipientEmailErrorBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clearContactName() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clearContactEmail() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnSendMoneyButtonOnModal() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnRequestMoneyButtonOnModal() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void updateContactName(String existingName, String updatedName) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void updateEmail(String existingEmail, String updatedEmail) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnShowMoreContacts() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnShowLessContacts() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public boolean isReceiveMoney() {
        Logger.logComment("Not yet implemented for OLB");
        return false;
    }

    @Override
    public void verifyShowMoreShowLess() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }
}
