package com.quantum.steps.ui.billPayment.managePayees;

import com.quantum.interfaces.ManagePayeesInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.billPayment.BOS_GetCustomerPayeeList;
import com.quantum.steps.transactions.PayeeTransactions;
import com.quantum.steps.ui.billPayment.makeAPayment.MakeAPaymentWeb;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsBase;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public abstract class ManagePayeesBase extends PageObject_Base implements ManagePayeesInterface {

    public static final By managePayeesTabXpath = By.xpath(String.format("//li//span[contains(text(),'%s')]",LocaleWeb.BillPayments.managePayeeTab));
    public static final By managePayeeIcon = By.xpath("//div[@class='tab-list-mobile']//*/fdc-icon/span");
    public static final By managePayeeTableXpath = By.xpath("//table[contains(@id,'fdc-table')]");
    private static final By managePayeeTxtXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.BillPayments.managePayeeTxt));
    private static final By managePayeeAddPayeeButtonXpath = By.xpath("//fdc-button[starts-with(@id,'add-payee')]//button");
    private static final By takeOverXpath = By.xpath("//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 1);
    private static final By takeOverTitleXpath = By.xpath(".//*[@id='select-rewards-card-takeover-title']");
    private static final By takeOverBodyXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By nickNameInputXpath = By.xpath(String.format("//label[contains(text(),'%s')]//ancestor::fdc-input//input", LocaleWeb.BillPayments.nickNameColHdr));
    private static final By nickNameXpath = By.xpath(String.format("//label[contains(text(),'%s')]//ancestor::fdc-input", LocaleWeb.BillPayments.nickNameColHdr));
    private static final By payeeAccountNumberInputXpath = By.xpath(String.format("//label[contains(text(),'%s')]//ancestor::fdc-input//input", LocaleWeb.BillPayments.accountNumberLabel));
    private static final By payeeAccountNumberXpath = By.xpath(String.format("//label[contains(text(),'%s')]//ancestor::fdc-input", LocaleWeb.BillPayments.accountNumberLabel));
    private static final By updatePayeeButtonXpath = By.xpath(".//*[@id='select-rewards-card-takeover-primary-button']//button");
    private static final By payeeCardXpath = By.xpath("//app-inline-takeover//app-payee-card");
    private static final By snackBarAlert = By.xpath("//fdc-snackbar//*[contains(@class,'trigger-inOutAnimation')and (@role='alert')]");
    private static final By errorBannerXpath = By.xpath("//app-inline-takeover//fdc-notification-banner//div[contains(@class,'alert')]");
    private static final By nothingChangedErrorBannerXpath = new ByChained(takeOverXpath, By.xpath(".//fdc-notification-banner//div[contains(@class,'alert')]"));
    private static final By deletePayeeBannerHeaderXpath = By.xpath("//*[@id='delete-payee-takeover-banner-banner-header']");
    private static final By deletePayeeBannerContentXpath = By.xpath("//*[@id='delete-payee-takeover-banner-banner-content']");
    private static final By deletePayeeButtonOnBannerXpath = By.xpath("//*[@id='delete-payee-takeover-banner-primary-button']//button");
    private static final By keepPayeeButtonOnBannerXpath = By.xpath("//*[@id='delete-payee-takeover-banner-secondary-button']//button");
    //TODO: Once BDBN-11971 fixed remove the @aria-hidden attribute below
    private static final By payeeDetailsPageXpath = By.xpath("//app-payee-details[not(@aria-hidden)]");
    private static final By payeeDetailsTitleXpath = By.xpath(String.format(".//h1[contains(text(),'%s')]", LocaleWeb.BillPayments.payeeDetailsTitle));
    private static final By payeeDetailsContentXpath = By.xpath(".//div[@class='content']");
    private static final By editPayeeButtonXpath = By.xpath(String.format(".//*[contains(text(),'%s')]//ancestor::fdc-button[@id='payee-detail-edit-button']//button", LocaleWeb.BillPayments.editButton));
    private static final By deletePayeeButtonXpath = By.xpath(String.format(".//*[contains(text(),'%s')]//ancestor::fdc-button[@id='payee-detail-delete-button']//button", LocaleWeb.BillPayments.deleteButton));
    private static final By payeeDetailsBreadCrumb = By.xpath(".//fdc-breadcrumb//a");

    /**
     * To Add Payee Object
     */
    public void addPayeeObject() throws Exception {
        Logger.logAction("Adding Payee Transaction Object");
        JSONObject sendBillPaymentObj = payee.addTransaction(payee.getPayeeName(), payee.getPayeeBillerID(), payee.getPayeeNickName(), payee.getPayeeAccountNumber(),
                payee.getPayeeMasked(), PayeeTransactions.payeeStatus.ADDED.toString());
        payee.createTransactionObject(sendBillPaymentObj);
        Logger.logComment("JSON Transaction: " + payee.getAddedStatusTransactions().toJSONString());
        payee.resetAll();
    }

    @Override
    public void verifyManagePayeeTab() throws Exception {
        waitForElementToPresentAndDisplayed(managePayeeTxtXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(managePayeeAddPayeeButtonXpath, AutomationData.WAIT_TIME_60S);
    }


    @Override
    public void clickOnManagePayeesTab() throws Exception {
        waitForElementToPresentAndDisplayed(managePayeesTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(managePayeesTabXpath);
        verifyManagePayeeTab();
    }

    @Override
    public void clickOnAddPayeeButtonOnManagePayee() throws Exception {
        waitForElementToPresentAndDisplayed(managePayeeAddPayeeButtonXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(managePayeeAddPayeeButtonXpath).click();
    }

    @Override
    public void verifyEditPayeeScreen(String payeeName, String payeeNickName, String payeeAccountNumber) throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String takeOverTitle = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_30S);
        Assert.assertEquals(takeOverTitle, LocaleWeb.BillPayments.editPayeeTitle, String.format("'%s' expected Title not seen in actual '%s'", LocaleWeb.BillPayments.editPayeeTitle, takeOverTitle));
        common.verifyPageTitle(LocaleWeb.BillPayments.editPayeePageTitle);
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverBodyXpath, AutomationData.WAIT_TIME_60S));
        ArrayList<String> takeOverLabels = new ArrayList<>();
        WebElement payeeCard = findElementBy(payeeCardXpath);
        //Logo for each of Payee Card should be displayed
        Assert.assertTrue(payeeCard.findElement(MakeAPaymentWeb.appPayeeCardLogoXpath).isDisplayed(), String.format("Payee Logo '%s' is expected " +
                "but not displayed", MakeAPaymentWeb.appPayeeCardLogoXpath));
        String payeeCardTxt = replaceNBSP(payeeCard.getText());
        Assert.assertTrue(payeeCardTxt.contains(payeeName), String.format(
                "Expected txt '%s' not found in actual text '%s'", payeeName, payeeCardTxt));
        takeOverLabels.add(LocaleWeb.BillPayments.headsUPTitle);
        takeOverLabels.add(LocaleWeb.BillPayments.editPayeeTxt);
        takeOverLabels.add(LocaleWeb.BillPayments.mandatoryFieldTxt);
        takeOverLabels.add(LocaleWeb.BillPayments.accountNumberLabel);
        takeOverLabels.add(LocaleWeb.BillPayments.nickNameLabel);
        takeOverLabels.add(LocaleWeb.BillPayments.nickNameHelperText);
        for (String label : takeOverLabels) {
            Logger.logComment(String.format("Verifying Label '%s'", label));
            Assert.assertTrue(takeOverContent.contains(label), String.format("'%s' expected label not seen in takeover content '%s'", label, takeOverContent));
        }
        String accountNumber = findElementBy(payeeAccountNumberInputXpath).getAttribute("value");
        String nickName = findElementBy(nickNameInputXpath).getAttribute("value");
        Assert.assertEquals(accountNumber, payeeAccountNumber, String.format("'%s' expected label not seen in takeover content '%s'", payeeAccountNumber, accountNumber));
        Assert.assertEquals(nickName, payeeNickName, String.format("'%s' expected label not seen in takeover content '%s'", payeeNickName, nickName));
    }

    @Override
    public void clearAccountNumberInput() throws Exception {
        ElementInLineErrors accountNumber = new ElementInLineErrors(payeeAccountNumberXpath);
        accountNumber.wipeOutText(payeeAccountNumberInputXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clearNickNameInput() throws Exception {
        ElementInLineErrors nickName = new ElementInLineErrors(nickNameXpath);
        nickName.wipeOutText(nickNameInputXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void enterEditPayeeNickName(String payeeAccountNumber, String payeeNickName) throws Exception {
        waitForElementToPresentAndDisplayed(nickNameInputXpath, AutomationData.WAIT_TIME_30S);
        ElementInLineErrors nickName = new ElementInLineErrors(nickNameXpath);
        nickName.wipeOutText(nickNameInputXpath, AutomationData.WAIT_TIME_60S);
        takeover.getElementFromModal(nickNameInputXpath).sendKeys(payeeNickName);
        payee.updateNickNameOfTransaction(payeeAccountNumber, payeeNickName);
    }


    @Override
    public void clickOnUpdatePayee() throws Exception {
        String updatePayeeLabel = takeover.getElementFromModal(updatePayeeButtonXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText").trim().toLowerCase();
        Assert.assertEquals(updatePayeeLabel, LocaleWeb.BillPayments.updatePayeeLabel.trim().toLowerCase(), String.format("'%s' expected label doesn't match actual '%s'", LocaleWeb.BillPayments.updatePayeeLabel.toLowerCase(), updatePayeeLabel));
        takeover.clickOnPrimaryButton(updatePayeeButtonXpath);
    }

    @Override
    public void verifyMandatoryAccountNumberInLineError() throws Exception {
        ElementInLineErrors accountNumber = new ElementInLineErrors(payeeAccountNumberXpath);
        waitForAnElementPresenceToBeLocatedBy(payeeAccountNumberXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.mandatoryAccountNumber));
        accountNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(payeeAccountNumberXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
    }

    @Override
    public void verifyInvalidAccountNumberInLineError() throws Exception {
        ElementInLineErrors accountNumber = new ElementInLineErrors(payeeAccountNumberXpath);
        waitForElementToPresentAndDisplayed(payeeAccountNumberXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.invalidAccountNumber));
        accountNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(payeeAccountNumberXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
    }

    @Override
    public void verifyDeletePayeeBanner() throws Exception {
        waitForElementToPresentAndDisplayed(deletePayeeBannerHeaderXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(deletePayeeBannerContentXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(deletePayeeButtonOnBannerXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(keepPayeeButtonOnBannerXpath, AutomationData.WAIT_TIME_60S);
        String bannerHeaderTxt = findElementBy(deletePayeeBannerHeaderXpath).getAttribute("innerText");
        Assert.assertTrue(bannerHeaderTxt.contains(LocaleWeb.BillPayments.deletePayeeBannerTitle),
                String.format("'%s' expected txt not seen on Banner Txt '%s'", LocaleWeb.BillPayments.deletePayeeBannerTitle, bannerHeaderTxt));
        String bannerContentTxt = findElementBy(deletePayeeBannerContentXpath).getAttribute("innerText");
        Assert.assertTrue(bannerContentTxt.contains(LocaleWeb.BillPayments.deletePayeeBannerTxt),
                String.format("'%s' expected txt not seen on Banner Txt '%s'", LocaleWeb.BillPayments.deletePayeeBannerTxt, bannerContentTxt));
    }

    @Override
    public void clickOnKeepPayeeButton() throws Exception {
        waitForElementToPresentAndDisplayed(keepPayeeButtonOnBannerXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(keepPayeeButtonOnBannerXpath);
    }

    @Override
    public void clickOnDeletePayeeButton(String payeeAccountNumber) throws Exception {
        waitForElementToPresentAndDisplayed(deletePayeeButtonOnBannerXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(deletePayeeButtonOnBannerXpath);
        payee.updateStatusOfTransaction(payeeAccountNumber, PayeeTransactions.payeeStatus.DELETED.toString());
    }

    @Override
    public void verifyDuplicatePayeeNickNameErrorBannerAlert() throws Exception {
        waitForElementToPresentAndDisplayed(errorBannerXpath, AutomationData.WAIT_TIME_60S);
        String bannerContent = findElementBy(errorBannerXpath).getAttribute("innerText");
        String duplicatePayeeNickNameErr = LocaleWeb.BillPayments.duplicatePayeeNickNameErr;
        Logger.logComment(String.format("Verifying Banner Txt contains '%s'", duplicatePayeeNickNameErr));
        Assert.assertTrue(bannerContent.contains(duplicatePayeeNickNameErr),
                String.format("Banner Txt '%s' doesn't contains Txt '%s'", bannerContent, duplicatePayeeNickNameErr));
        Logger.logComment(String.format("Verifying Banner Txt contains '%s'", LocaleWeb.BillPayments.duplicatePayeeNickNameRetry));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.BillPayments.duplicatePayeeNickNameRetry),
                String.format("Banner Txt '%s' doesn't contains Txt '%s'", bannerContent, LocaleWeb.BillPayments.duplicatePayeeNickNameRetry));
        Logger.logComment(String.format("Verifying Banner Txt contains '%s'", BOS_Base.ErrorCodes.MT056));
        Assert.assertTrue(bannerContent.contains(BOS_Base.ErrorCodes.MT056), String.format("Banner Txt '%s' doesn't contains Error code '%s'", bannerContent, BOS_Base.ErrorCodes.MT056));
    }

    @Override
    public void verifyDuplicatePayeeErrorBannerAlert() throws Exception {
        waitForElementToPresentAndDisplayed(errorBannerXpath, AutomationData.WAIT_TIME_60S);
        String bannerContent = findElementBy(errorBannerXpath).getAttribute("innerText");
        String duplicatePayeeErr = LocaleWeb.BillPayments.duplicatePayeeErr;
        Logger.logComment(String.format("Verifying Banner Txt contains '%s'", duplicatePayeeErr));
        Assert.assertTrue(bannerContent.contains(duplicatePayeeErr),
                String.format("Banner Txt '%s' doesn't contains Txt '%s'", bannerContent, duplicatePayeeErr));
        Logger.logComment(String.format("Verifying Banner Txt contains '%s'", BOS_Base.ErrorCodes.BAMT10015));
        Assert.assertTrue(bannerContent.contains(BOS_Base.ErrorCodes.BAMT10015), String.format("Banner Txt '%s' doesn't contains Error code '%s'", bannerContent, BOS_Base.ErrorCodes.BAMT10015));
    }

    @Override
    public void enterDuplicatePayeeNickName(String existingPayeeNickName) throws Exception {
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        String payeeNickName = "";
        Logger.logComment(String.format("Existing PayeeNick Name : '%s'", existingPayeeNickName));
        for (Map payee : payeeList) {
            payeeNickName = (String) payee.get(BOS_Base.Key.nickName);
            if (payeeNickName.trim().length() > 0 && !payeeNickName.equalsIgnoreCase(existingPayeeNickName)) {
                Logger.logComment(String.format("PayeeNick Name to be entered: '%s'", payeeNickName));
                break;
            }
        }
        waitForElementToPresentAndDisplayed(nickNameInputXpath, AutomationData.WAIT_TIME_30S);
        ElementInLineErrors nickName = new ElementInLineErrors(nickNameXpath);
        nickName.wipeOutText(nickNameInputXpath, AutomationData.WAIT_TIME_60S);
        takeover.getElementFromModal(nickNameInputXpath).sendKeys(payeeNickName);
    }

    @Override
    public void enterPayeeAccountNumberOnEditPayee(String accountNumber, boolean maskedPayee) throws Exception {
        waitForElementToPresentAndDisplayed(payeeAccountNumberInputXpath, AutomationData.WAIT_TIME_30S);
        takeover.getElementFromModal(MakeAPaymentWeb.accountNumberInfoIconXpath).click();
        waitForElementToPresentAndDisplayed(MakeAPaymentWeb.accountNumberPopOverXpath, AutomationData.WAIT_TIME_30S);
        String popOverTxt = findElementBy(MakeAPaymentWeb.accountNumberPopOverXpath).getAttribute("innerText").trim();
        waitForElementToPresentAndDisplayed(MakeAPaymentWeb.accountNumberPopOverCloseXpath, AutomationData.WAIT_TIME_30S);
        Assert.assertEquals(popOverTxt, LocaleWeb.BillPayments.accountNumberPopUpContent,
                String.format("'%s' popOver content doesn't contain expected txt '%s'", popOverTxt, LocaleWeb.BillPayments.accountNumberPopUpContent));
        findElementBy(MakeAPaymentWeb.accountNumberPopOverCloseXpath).click();
        takeover.getElementFromModal(payeeAccountNumberInputXpath).sendKeys(accountNumber);
    }

    @Override
    public void updateEditPayeeAccountNumber(String oldAccountNumber, String accountNumber, boolean maskedPayee) throws Exception {
        enterPayeeAccountNumberOnEditPayee(accountNumber, maskedPayee);
        payee.updateMaskedStatusOfTransaction(oldAccountNumber, maskedPayee);
        payee.updateAccountNumberOfTransaction(oldAccountNumber, accountNumber);
    }

    @Override
    public void verifySnackBarAlert() throws Exception {
        /** if OTP is not present, verify the snack bar alert is present
         * if OTP is present, fill in OTP and then verify snack bar alert is there
        */
        try {
            waitForAnElementPresenceToBeLocatedBy(snackBarAlert, AutomationData.WAIT_TIME_30S);
            waitForElementToDisappearBy(snackBarAlert, AutomationData.WAIT_TIME_10S);
            Logger.logComment("OTP Modal is not launched and snack bar shows up");

        } catch (Exception e) {
            if (otpModal.isOTPLogin()) {
                otpModal.authenticateWithOTP(false);
                waitForAnElementPresenceToBeLocatedBy(snackBarAlert, AutomationData.WAIT_TIME_10S);
                waitForElementToDisappearBy(snackBarAlert, AutomationData.WAIT_TIME_10S);
                Logger.logComment("OTP Modal is launched and snack bar shows up after the OTP");
            } else {
                Logger.logWarning("Could not detect snack bar");
                throw e;
            }
        }
    }

    @Override
    public void verifyNothingChangedErrorBannerAlert() throws Exception {
        waitForElementToPresentAndDisplayed(nothingChangedErrorBannerXpath, AutomationData.WAIT_TIME_60S);
        String bannerContent = findElementBy(nothingChangedErrorBannerXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying Banner Txt contains '%s'", LocaleWeb.BillPayments.nothingChangedTxt));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.BillPayments.nothingChangedTxt));
        Logger.logComment(String.format("Verifying Banner Txt contains '%s'", LocaleWeb.BillPayments.retryTxt));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.BillPayments.retryTxt));
    }

    @Override
    public void verifyPayeeDetailsScreen(String payeeName, String payeeNickName, String payeeAccountNumber) throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(payeeDetailsPageXpath, payeeDetailsTitleXpath), AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(new ByChained(payeeDetailsPageXpath, payeeDetailsBreadCrumb), AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(new ByChained(payeeDetailsPageXpath, deletePayeeButtonXpath), AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(payeeDetailsPageXpath, editPayeeButtonXpath), AutomationData.WAIT_TIME_5S);
        common.verifyPageTitle(LocaleWeb.BillPayments.payeeDetailsPageTitle);
        String detailsPageContent = findElementBy(new ByChained(payeeDetailsPageXpath, payeeDetailsContentXpath)).getAttribute("innerText");
        ArrayList<String> expectedContentList = new ArrayList<>(List.of(LocaleWeb.BillPayments.payeeColHdr, LocaleWeb.BillPayments.accountNumberColHdr, LocaleWeb.BillPayments.nickNameColHdr,
                payeeName, payeeAccountNumber));
        if (payeeNickName != null && !payeeNickName.equals("")) {
            expectedContentList.add(payeeNickName);
        } else {
            expectedContentList.add(LocaleWeb.BillPayments.NA);
        }
        expectedContentList.forEach(label -> {
            Logger.logComment(String.format("Verifying the text '%s' on Details Page", label));
            Pattern pattern = Pattern.compile(label);
            boolean stringContainsFnd = pattern.matcher(detailsPageContent).find();
            Assert.assertTrue(stringContainsFnd, String.format("'%s' expected text not seen on on Details Page '%s'", label, detailsPageContent));
        });
    }

    @Override
    public void clickOnEditPayee() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(payeeDetailsPageXpath, editPayeeButtonXpath), AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(new ByChained(payeeDetailsPageXpath, editPayeeButtonXpath));
    }

    @Override
    public void clickOnPayeeDetailsBreadCrumb() throws Exception {
        scrollToElement(new ByChained(payeeDetailsPageXpath, payeeDetailsTitleXpath));
        waitForAnElementPresenceToBeLocatedBy(new ByChained(payeeDetailsPageXpath, payeeDetailsBreadCrumb), AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(new ByChained(payeeDetailsPageXpath, payeeDetailsBreadCrumb));
    }

    @Override
    public void clickOnDeleteButtonForPayee() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(payeeDetailsPageXpath, deletePayeeButtonXpath), AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(new ByChained(payeeDetailsPageXpath, deletePayeeButtonXpath));
    }


}
