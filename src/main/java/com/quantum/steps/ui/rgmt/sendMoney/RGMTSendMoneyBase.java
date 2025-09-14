/**
 * RGMT related common methods to be defined in here. Created by Aydin Mustafayev - 12th December 2022
 */
package com.quantum.steps.ui.rgmt.sendMoney;
import com.github.javafaker.Faker;
import com.quantum.interfaces.RGMTSendMoneyInterface;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.rgmt.*;
import com.quantum.steps.ui.common.CommonFunctionsBase;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import com.quantum.steps.ui.rgmt.landingPage.RGMTLandingBase;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RGMTSendMoneyBase extends PageObject_Base implements RGMTSendMoneyInterface {
    private static final By takeOverXpath = By.xpath("//app-inline-takeover//div[@class='inline-takeover']");
    private Takeover takeover = new Takeover(takeOverXpath, 1);
    private static final By recipientCardXpath = By.xpath("//app-rgmt-contacts//div[@class='content']");
    private static final By rgmtGlobalMoneyTransferTitleXpath = By.xpath(".//*[@id='rgmt-transfer-flow-takeover-title']");
    private static final By rgmtSelectTakeOverBodyXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By rgmtGotItButtonXpath = By.xpath("//fdc-button[contains(@id,'rgmt-transfer-flow-takeover-primary-button')]");
    private static final By rgmtCancelButtonXpath = By.xpath("//fdc-button[contains(@id,'rgmt-transfer-flow-takeover-bottom-link')]");
    private static final By rgmtBackButtonXpath = By.xpath("//fdc-button[contains(@id,'rgmt-transfer-flow-takeover-secondary-button')]");
    private static final By rgmtTransferMoneyTitleXpath = By.xpath(".//*[@id='rgmt-transfer-flow-takeover-title']");
    private static final By rgmtStepTakeOverBodyXpath = By.xpath(".//*[@id='rgmt-transfer-flow-takeover-stepper']");
    private static final By rgmtRecipientFullNameXpath = By.xpath("//div[@class='full-name']");
    private static final By rgmtFromAccountDropDownXpath = By.xpath("//fdc-dropdown[@id='fromlist']");
    private static final By rgmtSelectFromAccountDropDown = By.xpath("//app-accounts-dropdown//select[contains(@class,'select')]");
    private static final By rgmtSelectReasonForSendingDropDown = By.xpath("//select[@id='purposeofpayment']");
    private static final By rgmtSelectAlertDropDown = By.xpath("(//select[@class='select'])[2]");
    private static final By rgmtYouSendXpath = By.xpath("//fdc-currency-input[@id='sendid']");
    private static final By rgmtTheyReceiveXpath = By.xpath("//fdc-currency-input[@id='destid']");
    private static final By rgmtFXQuoteButtonXpath = By.xpath("//div[@class='toggle-container']/button[@class='revert']");
    private static final By rgmtReasonForSendingXpath = By.xpath("//select[@id='purposeofpayment']/ancestor::fdc-dropdown[contains(@class,'ng-dirty')]");
    private static final By rgmtAmountInputXpath = By.xpath(".//input[contains(@class,'input text')]");
    private static final By rgmtExchangeButtonXpath = By.xpath("//fdc-button//button[@id='fdc-bFXQUOTE']");
    private static final By rgmtTotalAmountXpath = By.xpath("//p[@class='fdc-heading2 light']");
    private static final By rgmtCollapsedYourInformationXpath = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.RGMT.rgmtYourInformation));
    private static final By rgmtCollapsedYourContactInformationXpath = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.RGMT.rgmtContactsInformation));
    private static final By rgmtHomeAddressValueDetailXpath = By.xpath("//span[@class='detail']");
    private static final By rgmtYellowBannerXpath = By.xpath("//fdc-notification-banner[contains(@class,'card-bottom')]");
    private static final By rgmtTheyNeedToReceiveAmountXpath = By.xpath("//*[@class='font-switch currency-ext']");
    private static final By rgmtTheyNeedToSendAmountXpath = By.xpath("//*[@class='font-switch']");
    private static final By rgmtLoadingTextXpath = By.xpath("//fdc-button//span[contains(text(),'Loading')]");
    private static final By rgmtFormExchangeRate = By.xpath("//div[contains(@class,'switch-section exchange-left')]");
    private static final By rgmtTheyReceiveCurrencyXpath = By.xpath("(//div[@class='currency'])[2]");
    private static final By rgmtYouSendCurrencyXpath = By.xpath("(//div[@class='currency'])[1]");
    private static final By rgmtContactReceivesAmountXpath = By.xpath(String.format("//*[contains(text(),'%s')]/following-sibling::p", LocaleWeb.RGMT.rgmtContactReceives));
    private static final By rgmtExchangeRateAmountXpath = By.xpath(String.format("//*[contains(text(),'%s')]/following-sibling::p", LocaleWeb.RGMT.rgmtExchangeRate));
    private static final By rgmtSubtitleTextXpath = By.xpath("//fdc-info-bar//div[contains(@class,'fdc-subtitle1')]");
    private static final By rgmtConfirmTransferXpath = By.xpath("//app-confirm-transfer");
    private static final By rgmtGTHLinkXpath = By.xpath("//app-confirm-transfer//p//fdc-link//a");
    private static final By rgmtConfirmationImgXpath = By.xpath("//img[contains(@id,'make-transfer-illustration-cheque')]");
    private static final By rgmtPrintXpath = By.xpath(String.format("//*[@id='print-mssage-link']"));
    private static final By rgmtPrintLinkXpath = By.xpath("//*[@id='make-transfer-print-button-link']");
    private static final By rgmtConfirmNumberXpath = By.xpath("(//app-confirm-transfer//div//p)[5]");
    private static final By rgmtFirstRowInGTHXpath = By.xpath("(//tr)[2]");
    private static final By rgmtTransferDetailsPageXpath = By.xpath("//app-transfer-details//div[@class='content']");
    private static final By rgmtMoneyTransferHistoryLinkXpath = By.xpath("//fdc-breadcrumb//a");
    private static final By rgmtLogoXpath = By.xpath("//app-contact-card-logo//img");
    private static final By rgmtAmountInTransferDetailsPage = By.xpath("//*[contains(@class,'light slate fdc-heading1 value-row')]");
    private static final By rgmtContactInformationXpath = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.RGMT.rgmtContactInformation));
    private static final By rgmtAddressInTransferPage = By.xpath(String.format("//*[text()='%s']/parent::div//div[contains(@class,'slate')]", LocaleWeb.RGMT.rgmtAddressInViewContactPage));
    private static final By selectDropDownPurposeOfPaymentXpath = By.xpath("//fdc-dropdown//*[@id='purposeofpayment']");
    private static final By selectDropDownNationalityXpath = By.xpath("//fdc-dropdown//*[@id='sendernationalitycountrycode']");
    private static final By selectDropDownSenderSourceOfInfoXpath = By.xpath("//fdc-dropdown//*[@id='sendersourceofincome']");
    private static final By senderPhoneNumberInputFieldXpath = By.xpath(".//fdc-input[@id='sendermobilenumber']//input[contains(@id,'input')]");
    private static final By selectDropDownOccupationXpath = By.xpath("//fdc-dropdown//*[@id='senderoccupation']");
    @Override
    public void clickOnLastAddedContact() throws Exception {
        List<WebElement> recipientCardLst = findElementsBy(recipientCardXpath);
        String recipientName = rgmtContacts.getContactName();
        Logger.logComment("recipientName: " + recipientName);
        for (WebElement recipientCard : recipientCardLst) {
            String recipientCardTxt = replaceNBSP(recipientCard.getText());
            Logger.logComment("recipientCardTxt: " + recipientCardTxt);
            if (recipientName.contains(recipientCardTxt)) {
                common.scrollAndClickElement(recipientCard);
                break;
            }
        }
    }

    @Override
    public void verifyGMTPage() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtGlobalMoneyTransferTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtGlobalMoneyTransfer, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtGlobalMoneyTransfer, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        waitForElementToPresentAndDisplayed(rgmtGotItButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(rgmtCancelButtonXpath, AutomationData.WAIT_TIME_60S);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtSendingMoneyText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtEmergencyText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtOnlinePurchaseText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtLoanFeeText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtPrizeWinningText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAntiVirusText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtJobText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtShoppingText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtRentalPropertyText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtDonationText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtTaxesText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtImmigrationText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
    }

    @Override
    public void clickGotItButton() throws Exception {
        waitForElementToPresentAndDisplayed(rgmtGotItButtonXpath, AutomationData.WAIT_TIME_60S);
        WebElement rgmtGotItButtonElem = findElementBy(rgmtGotItButtonXpath);
        rgmtGotItButtonElem.click();
    }

    @Override
    public void verifyStep1Page() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtTransferMoneyTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtTranferMoneyTitleText, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String recipientFullName = findElementBy(rgmtRecipientFullNameXpath).getText();
        Assert.assertTrue(recipientFullName.contains(rgmtContacts.getContactName()), String.format("'%s' expected name not seen in actual content '%s'", recipientFullName, rgmtContacts.getContactName()));
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep1TransferMoney);
        takeOverStep.add(LocaleWeb.RGMT.rgmtSendingMoney);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtSendingMoneyTo);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtGTDetails);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFromAccount);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtExchangeText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYouSend);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtTheyReceive);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtExchangeRate);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAlertIsSuccessfulText);
        String countryName = rgmtContacts.getCountryName();
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMoroco)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryThailand)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJapan)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySouthAfrica))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReasonForSending);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReasonForSending);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderSourceOfIncome);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReasonForSending);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderOccupation);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderSourceOfIncome);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReasonForSending);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderNationality);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderSourceOfIncome);
        }
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        Map<String,String> dailyTransactionLimit = BOS_getTransactionLimit.getRGMTTransactionLimit();
        String dailyLimitAPI = dailyTransactionLimit.get(BOS_Base.Key.rgmtAvailableFundTransferBalance);
        String dailyLimitUI = null;
        if (LocaleWeb.isFrench()){
            dailyLimitAPI = dailyLimitAPI.replace(".",",");
            dailyLimitUI = findElementBy(rgmtSubtitleTextXpath).getText();
        }else{dailyLimitUI = findElementBy(rgmtSubtitleTextXpath).getText().replaceAll(",","");}
        Assert.assertTrue(dailyLimitUI.replaceAll(" ","").contains(dailyLimitAPI), String.format("'%s' expected amount not seen in actual content '%s'", dailyLimitUI, dailyLimitAPI));
        Assert.assertTrue(dailyLimitUI.contains(LocaleWeb.RGMT.rgmtNeedToKnow), String.format("'%s' expected text not seen in actual content '%s'", dailyLimitUI, LocaleWeb.RGMT.rgmtNeedToKnow));
        Assert.assertTrue(dailyLimitUI.contains(LocaleWeb.RGMT.rgmtTransferArriveText), String.format("'%s' expected amount not seen in actual content '%s'", dailyLimitUI, LocaleWeb.RGMT.rgmtTransferArriveText));
        waitForElementToPresentAndDisplayed(rgmtGotItButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(rgmtCancelButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    public void verifyStep1PageWithOutTransactionFees() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtTransferMoneyTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtTranferMoneyTitleText, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String recipientFullName = findElementBy(rgmtRecipientFullNameXpath).getText();
        Assert.assertTrue(recipientFullName.contains(rgmtContacts.getContactName()), String.format("'%s' expected name not seen in actual content '%s'", recipientFullName, rgmtContacts.getContactName()));
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep1TransferMoney);
        takeOverStep.add(LocaleWeb.RGMT.rgmtSendingMoney);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtSendingMoneyTo);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtGTDetails);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFromAccount);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtExchangeText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYouSend);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtTheyReceive);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtExchangeRate);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAlertIsSuccessfulText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtNoTransactionFeesMessage);
        String countryName = rgmtContacts.getCountryName();
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        Map<String,String> dailyTransactionLimit = BOS_getTransactionLimit.getRGMTTransactionLimit();
        String dailyLimitAPI = dailyTransactionLimit.get(BOS_Base.Key.rgmtAvailableFundTransferBalance);
        String dailyLimitUI = null;
        if (LocaleWeb.isFrench()){
            dailyLimitAPI = dailyLimitAPI.replace(".",",");
            dailyLimitUI = findElementBy(rgmtSubtitleTextXpath).getText();
        }else{dailyLimitUI = findElementBy(rgmtSubtitleTextXpath).getText().replaceAll(",","");}
        Assert.assertTrue(dailyLimitUI.replaceAll(" ","").contains(dailyLimitAPI), String.format("'%s' expected amount not seen in actual content '%s'", dailyLimitUI, dailyLimitAPI));
        Assert.assertTrue(dailyLimitUI.contains(LocaleWeb.RGMT.rgmtNeedToKnow), String.format("'%s' expected text not seen in actual content '%s'", dailyLimitUI, LocaleWeb.RGMT.rgmtNeedToKnow));
        Assert.assertTrue(dailyLimitUI.contains(LocaleWeb.RGMT.rgmtTransferArriveText), String.format("'%s' expected amount not seen in actual content '%s'", dailyLimitUI, LocaleWeb.RGMT.rgmtTransferArriveText));
        waitForElementToPresentAndDisplayed(rgmtGotItButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(rgmtCancelButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyFromAccountInlineError() throws Exception {
        ElementInLineErrors fromAccountDropDown = new ElementInLineErrors(rgmtFromAccountDropDownXpath);
        scrollToElement(new ByChained(rgmtFromAccountDropDownXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtFromAccountInlineError));
        fromAccountDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyYouSendInlineError() throws Exception {
        ElementInLineErrors youSend = new ElementInLineErrors(rgmtYouSendXpath);
        scrollToElement(new ByChained(rgmtYouSendXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSendAndReceiveInlineError));
        youSend.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void clickFXQuoteButton() throws Exception {
        waitForElementToPresentAndDisplayed(rgmtFXQuoteButtonXpath, AutomationData.WAIT_TIME_60S);
        WebElement rgmtFXQuoteButtonElem = findElementBy(rgmtFXQuoteButtonXpath);
        rgmtFXQuoteButtonElem.click();
    }

    @Override
    public void verifyTheyReceiveInlineError() throws Exception {
        ElementInLineErrors theyReceive = new ElementInLineErrors(rgmtTheyReceiveXpath);
        scrollToElement(new ByChained(rgmtTheyReceiveXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSendAndReceiveInlineError));
        theyReceive.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyReasonForSendingInlineError() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if (LocaleWeb.RGMT.rgmtCountriesRequiredSenderInfo.contains(countryName)){
            ElementInLineErrors reasonForSending = new ElementInLineErrors(rgmtReasonForSendingXpath);
            scrollToElement(new ByChained(rgmtReasonForSendingXpath, GlobalsWeb.inLineErrors));
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtReasonForSendingInlineError));
            reasonForSending.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        }
    }

    @Override
    public void selectAccountInDropDown(int index) throws Exception {
        Select selectAccount = new Select(findElementBy(rgmtSelectFromAccountDropDown));
        selectAccount.selectByIndex(index);
        String[] displayedAccountTxt = selectAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        rgmtSendMoneys.setAccount(displayedAccountTxt[0]);
        Logger.logComment("displayedAccountTxt: " + displayedAccountTxt[0]);
    }

    @Override
    public void selectReasonInDropDown(int index) throws Exception {
        Select selectAccount = new Select(findElementBy(rgmtSelectReasonForSendingDropDown));
        selectAccount.selectByIndex(index);
        String[] displayedReasonTxt = selectAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        rgmtSendMoneys.setReason(displayedReasonTxt[0]);
        Logger.logComment("displayedReasonTxt: " + displayedReasonTxt[0]);
    }

    @Override
    public void enterAmount(String amount) throws Exception {
        WebElement forwardInput = takeover.getElementFromModal(rgmtAmountInputXpath, AutomationData.WAIT_TIME_60S);
        forwardInput.clear();
        if (LocaleWeb.isFrench()){amount = amount.replace(".",",");}
        forwardInput.sendKeys(amount);
        rgmtSendMoneys.setTransferAmount(amount);
    }

    @Override
    public void verifyMinLimitInlineErrorInForward() throws Exception {
        ElementInLineErrors youSend = new ElementInLineErrors(rgmtYouSendXpath);
        scrollToElement(new ByChained(rgmtYouSendXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtForwardMinAmountInlineErrorText));
        youSend.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMinLimitInlineErrorInReverse() throws Exception {
        ElementInLineErrors theyReceive = new ElementInLineErrors(rgmtTheyReceiveXpath);
        scrollToElement(new ByChained(rgmtTheyReceiveXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtReverseMinAmountInlineErrorText));
        theyReceive.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMaxLimitInlineErrorInForward() throws Exception {
        ElementInLineErrors youSend = new ElementInLineErrors(rgmtYouSendXpath);
        scrollToElement(new ByChained(rgmtYouSendXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtMaxAmountInlineErrorText));
        youSend.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMaxLimitInlineErrorInReverse() throws Exception {
        ElementInLineErrors theyReceive = new ElementInLineErrors(rgmtTheyReceiveXpath);
        scrollToElement(new ByChained(rgmtTheyReceiveXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtMaxAmountInlineErrorText));
        theyReceive.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void selectAlertInDropDown(int index) throws Exception {
        Select selectAccount = new Select(findElementBy(rgmtSelectAlertDropDown));
        selectAccount.selectByIndex(index);
        String[] displayedAlertTxt = selectAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        rgmtSendMoneys.setAlert(displayedAlertTxt[0]);
        Logger.logComment("displayedAlertTxt: " + displayedAlertTxt[0]);
    }

    @Override
    public void clickExchangeButton() throws Exception {
        waitForElementToPresentAndDisplayed(rgmtFXQuoteButtonXpath, AutomationData.WAIT_TIME_60S);
        WebElement rgmtExchangeButtonElem = findElementBy(rgmtExchangeButtonXpath);
        rgmtExchangeButtonElem.click();
        waitForElementToDisappearBy(rgmtLoadingTextXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyStep2Page() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_90S);
        String title = takeover.getElementFromModal(rgmtTransferMoneyTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtTranferMoneyTitleText, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String totalAmount = findElementBy(rgmtTotalAmountXpath).getText();
        DecimalFormat df = new DecimalFormat("0.00");
        String transferFee = LocaleWeb.RGMT.rgmtTransferFees;
        String rgmtCAD = " " + LocaleWeb.RGMT.rgmtCAD;
        String rgmtUSD = " " + LocaleWeb.RGMT.rgmtUSD;
        double transferAmount = Double.parseDouble(rgmtSendMoneys.getTransferAmount().replace("$","").replace(rgmtCAD,"").replace(rgmtUSD,"")) + Double.parseDouble(transferFee);
        String strTransferAmount = df.format(transferAmount);
        if (LocaleWeb.isFrench()){strTransferAmount = strTransferAmount.replace(",","").replace(".",",");}
        Assert.assertTrue(totalAmount.contains(strTransferAmount), String.format("'%s' expected name not seen in actual content '%s'", totalAmount, strTransferAmount));
        if (LocaleWeb.RGMT.rgmtCountriesRequiredSenderInfo.contains(rgmtContacts.getCountryName())){
            waitForElementToPresentAndDisplayed(rgmtCollapsedYourInformationXpath, AutomationData.WAIT_TIME_60S);
            WebElement rgmtCollapasedYourInformationLinkElem = findElementBy(rgmtCollapsedYourInformationXpath);
            rgmtCollapasedYourInformationLinkElem.click();
        }
        waitForElementToPresentAndDisplayed(rgmtCollapsedYourContactInformationXpath, AutomationData.WAIT_TIME_60S);
        WebElement rgmtCollapasedYourContactInformationLinkElem = findElementBy(rgmtCollapsedYourContactInformationXpath);
        rgmtCollapasedYourContactInformationLinkElem.click();
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep2TransferMoney);
        takeOverStep.add(LocaleWeb.RGMT.rgmtReviewConfirm);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourTotalAmount);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtTransferAmount);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFromAccount);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactLabel);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactReceives);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtExchangeRate);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAlertMethod);
        String countryName = rgmtContacts.getCountryName();
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMoroco)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryThailand)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJapan)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySouthAfrica))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReasonForSending);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtYourInformation);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReasonForSending);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderSourceOfIncome);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtYourInformation);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReasonForSending);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderOccupation);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderSourceOfIncome);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtYourInformation);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReasonForSending);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderNationality);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderSourceOfIncome);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtYourInformation);
        }
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactsInformation);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHomeAddress);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtBankCodeText);
        String countryCode = BOS_retrieveRDMDataset.getCountryCodeFromName(countryName);
        String recipientBankIdType = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtBankIdType);
        if (!(recipientBankIdType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtIBAN))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);}
        takeOverLabel.add(LocaleWeb.RGMT.rgmtBankAddressText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUp);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtPleaseDoubleCheckText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtWhatsYouNeedToKnow);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtNotifyText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        strTransferAmount = rgmtSendMoneys.getTransferAmount();
        transferAmount = Double.parseDouble(strTransferAmount.replace("$","").replace(rgmtCAD,"").replace(rgmtUSD,""));
        strTransferAmount = df.format(transferAmount);
        if (LocaleWeb.isFrench()){strTransferAmount = strTransferAmount.replace(".",",");}
        Assert.assertTrue(formContent.contains(strTransferAmount), String.format("'%s' expected label not seen in actual content '%s'", formContent, strTransferAmount));
        String contactReceivesAmountText = findElementBy(rgmtContactReceivesAmountXpath).getText();
        String exchangeRateText = findElementBy(rgmtExchangeRateAmountXpath).getText();
        String strcontactreceivesAmount = null;
        String strSendCurrency = null;
        String strExchangeRate = null;
        String strExchangeTxt = null;
        if (LocaleWeb.isFrench()){
            String strTransferFees = (df.format(Double.parseDouble(transferFee))).replace(".",",");
            Assert.assertTrue(formContent.contains(strTransferFees + " $ " + rgmtSendMoneys.getSendCurrency()), String.format("'%s' expected label not seen in actual content '%s'",
                    formContent, strTransferFees + " $ " + rgmtSendMoneys.getSendCurrency()));
            contactReceivesAmountText = contactReceivesAmountText.replaceFirst(" ","");
            strcontactreceivesAmount = rgmtSendMoneys.getContactReceives().replace(".",",");
            Assert.assertTrue(contactReceivesAmountText.replaceAll(" ","").contains(strcontactreceivesAmount.replaceAll(" ","") + rgmtSendMoneys.getRecieveCurrency()), String.format("'%s' expected label not seen in actual content '%s'",
                    contactReceivesAmountText, strcontactreceivesAmount + " " + rgmtSendMoneys.getRecieveCurrency()));
            strExchangeRate = df.format(Double.parseDouble(rgmtSendMoneys.getExchangeRate())).replace(".",",");
            if (rgmtSendMoneys.getSendCurrency().equalsIgnoreCase(LocaleWeb.RGMT.rgmtSenderLocalCurrency)) {
                strSendCurrency = LocaleWeb.RGMT.rgmtSenderFrenchCurrency;}
            else{strSendCurrency = rgmtSendMoneys.getSendCurrency();}
            strExchangeTxt = "1 " + strSendCurrency + " = " + strExchangeRate + " " + rgmtSendMoneys.getRecieveCurrency();
            Assert.assertTrue(exchangeRateText.replaceAll(" ","").contains(strExchangeTxt.replaceAll(" ","")), String.format("'%s' expected label not seen in actual content '%s'",
                    exchangeRateText, strExchangeTxt));
        }else {
            Assert.assertTrue(formContent.contains("$" + df.format(Double.parseDouble(transferFee)) + " " + rgmtSendMoneys.getSendCurrency()), String.format("'%s' expected label not seen in actual content '%s'",
                    formContent, "$" + df.format(Double.parseDouble(transferFee)) + " " + rgmtSendMoneys.getSendCurrency()));
            contactReceivesAmountText = contactReceivesAmountText.replaceFirst(",","");
            Assert.assertTrue(contactReceivesAmountText.contains(rgmtSendMoneys.getContactReceives() + " " + rgmtSendMoneys.getRecieveCurrency()), String.format("'%s' expected label not seen in actual content '%s'",
                    contactReceivesAmountText, rgmtSendMoneys.getContactReceives() + " " + rgmtSendMoneys.getRecieveCurrency()));
            strExchangeTxt = "1 " + rgmtSendMoneys.getSendCurrency() + " = " + df.format(Double.parseDouble(rgmtSendMoneys.getExchangeRate())) + " " + rgmtSendMoneys.getRecieveCurrency();
            Assert.assertTrue(exchangeRateText.replaceAll(",","").contains(strExchangeTxt.replaceAll(",","")), String.format("'%s' expected label not seen in actual content '%s'",
                    exchangeRateText, strExchangeTxt));
        }
        Assert.assertTrue(formContent.contains(rgmtSendMoneys.getAccount()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getAccount()));
        Assert.assertTrue(formContent.contains(rgmtContacts.getContactName()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtContacts.getContactName()));
        if (!(rgmtSendMoneys.getAlert() == null)) {
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getAlert()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getAlert()));
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMoroco)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryThailand)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJapan)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySouthAfrica))){
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getReason()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getReason()));
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getReason()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getReason()));
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getSenderSourceOfIncome()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getSenderSourceOfIncome()));
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getReason()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getReason()));
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getSenderOccupation()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getSenderOccupation()));
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getSenderSourceOfIncome()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getSenderSourceOfIncome()));
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getReason()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getReason()));
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getSenderPhoneNumber()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getSenderPhoneNumber()));
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getSenderNationality()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getSenderNationality()));
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getSenderSourceOfIncome()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getSenderSourceOfIncome()));
        }
        String homeAddressDetail = findElementBy(rgmtHomeAddressValueDetailXpath).getText();
        if ((!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea))) && (!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)))){
            Assert.assertTrue(homeAddressDetail.replaceAll(" ", "").contains(rgmtContacts.getContactAddress().replaceAll(" ", "") + "," + rgmtContacts.getCountryName().replaceAll(" ","")), String.format("'%s' expected label not seen in actual content '%s'",
                    homeAddressDetail.replaceAll(" ", ""), rgmtContacts.getContactAddress().replaceAll(" ", "") + "," + rgmtContacts.getCountryName()));
        }
        Assert.assertTrue(formContent.contains(rgmtContacts.getBankCode()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtContacts.getBankCode()));
        if (!(recipientBankIdType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtIBAN))) {
            Assert.assertTrue(formContent.contains(rgmtContacts.getBankAccountNumber()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtContacts.getBankAccountNumber()));
        }
        if ((!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka))) && (!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)))) {
            Map<String, String> bankMap = BOS_getBankDetails.getRGMTBankDetails();
            String bankNameAPI = bankMap.get(BOS_Base.Key.rgmtInstitutionTitle);
            String branchAddressAPI = bankMap.get(BOS_Base.Key.rgmtAddressOne);
            String cityAPI = bankMap.get(BOS_Base.Key.rgmtCity);
            String countryISOAPI = bankMap.get(BOS_Base.Key.rgmtCountryISO);
            Assert.assertTrue(formContent.contains(bankNameAPI), String.format("'%s' expected label not seen in actual content '%s'", formContent, bankNameAPI));
            if (!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS))) {
                if (!(branchAddressAPI == null)) {
                    Assert.assertTrue(formContent.contains(branchAddressAPI), String.format("'%s' expected label not seen in actual content '%s'", formContent, branchAddressAPI));
                }
                if (!(cityAPI == null)) {
                    Assert.assertTrue(formContent.contains(cityAPI), String.format("'%s' expected label not seen in actual content '%s'", formContent, cityAPI));
                }
            }
            if (!(countryISOAPI == null)) {
                Assert.assertTrue(formContent.contains(countryISOAPI), String.format("'%s' expected label not seen in actual content '%s'", formContent, countryISOAPI));
            }
        }
        waitForElementToPresentAndDisplayed(rgmtGotItButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(rgmtCancelButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(rgmtBackButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    public void verifyStep2PageWithOutTransactionFees() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtTransferMoneyTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtTranferMoneyTitleText, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String totalAmount = findElementBy(rgmtTotalAmountXpath).getText();
        DecimalFormat df = new DecimalFormat("0.00");
        String transferFee = LocaleWeb.RGMT.rgmtZeroTransferFees;
        String rgmtCAD = " " + LocaleWeb.RGMT.rgmtCAD;
        String rgmtUSD = " " + LocaleWeb.RGMT.rgmtUSD;
        Map<String,String> rateMap = BOS_getFXQuote.getRGMTFXQuote();
        String youSendAmountApi = rateMap.get(BOS_Base.Key.rgmtPrincipalAmount);
        double transferAmount = Double.parseDouble(youSendAmountApi.replace("$","").replace(rgmtCAD,"").replace(rgmtUSD,"")) + Double.parseDouble(transferFee);
        String strTransferAmount = df.format(transferAmount);
        if (LocaleWeb.isFrench()){strTransferAmount = strTransferAmount.replace(",","").replace(".",",");}
        Assert.assertTrue(totalAmount.contains(strTransferAmount), String.format("'%s' expected name not seen in actual content '%s'", totalAmount, strTransferAmount));
        if (LocaleWeb.RGMT.rgmtCountriesRequiredSenderInfo.contains(rgmtContacts.getCountryName())){
            waitForElementToPresentAndDisplayed(rgmtCollapsedYourInformationXpath, AutomationData.WAIT_TIME_60S);
            WebElement rgmtCollpasedYourInformationLinkElem = findElementBy(rgmtCollapsedYourInformationXpath);
            rgmtCollpasedYourInformationLinkElem.click();
        }
        waitForElementToPresentAndDisplayed(rgmtCollapsedYourContactInformationXpath, AutomationData.WAIT_TIME_60S);
        WebElement rgmtCollpasedYourContactInformationLinkElem = findElementBy(rgmtCollapsedYourContactInformationXpath);
        rgmtCollpasedYourContactInformationLinkElem.click();
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep2TransferMoney);
        takeOverStep.add(LocaleWeb.RGMT.rgmtReviewConfirm);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourTotalAmount);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtTransferAmount);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFromAccount);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactLabel);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactReceives);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtExchangeRate);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAlertMethod);
        String countryName = rgmtContacts.getCountryName();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactsInformation);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHomeAddress);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtBankCodeText);
        String countryCode = BOS_retrieveRDMDataset.getCountryCodeFromName(countryName);
        String recipientBankIdType = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtBankIdType);
        if (!(recipientBankIdType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtIBAN))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);}
        takeOverLabel.add(LocaleWeb.RGMT.rgmtBankAddressText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUp);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtPleaseDoubleCheckText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtWhatsYouNeedToKnow);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtNotifyText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        strTransferAmount = youSendAmountApi;
        transferAmount = Double.parseDouble(strTransferAmount.replace("$","").replace(rgmtCAD,"").replace(rgmtUSD,""));
        strTransferAmount = df.format(transferAmount);
        if (LocaleWeb.isFrench()){strTransferAmount = strTransferAmount.replace(".",",");}
        Assert.assertTrue(formContent.contains(strTransferAmount), String.format("'%s' expected label not seen in actual content '%s'", formContent, strTransferAmount));
        String contactReceivesAmountText = findElementBy(rgmtContactReceivesAmountXpath).getText();
        String exchangeRateText = findElementBy(rgmtExchangeRateAmountXpath).getText();
        if (LocaleWeb.isFrench()){
            String strTransferFees = (df.format(Double.parseDouble(transferFee))).replace(".",",");
            if (rgmtSendMoneys.getSendCurrency() == null){
                Assert.assertTrue(formContent.contains(strTransferFees + " $ " ), String.format("'%s' expected label not seen in actual content '%s'",
                        formContent, strTransferFees + " $ "));
            }else {
                Assert.assertTrue(formContent.contains(strTransferFees + " $ " + rgmtSendMoneys.getSendCurrency()), String.format("'%s' expected label not seen in actual content '%s'",
                        formContent, strTransferFees + " $ " + rgmtSendMoneys.getSendCurrency()));
            }
        }else {
            if (rgmtSendMoneys.getSendCurrency() == null){
                Assert.assertTrue(formContent.contains("$" + df.format(Double.parseDouble(transferFee))), String.format("'%s' expected label not seen in actual content '%s'",
                        formContent, "$" + df.format(Double.parseDouble(transferFee))));
            }else {
                Assert.assertTrue(formContent.contains("$" + df.format(Double.parseDouble(transferFee)) + " " + rgmtSendMoneys.getSendCurrency()), String.format("'%s' expected label not seen in actual content '%s'",
                        formContent, "$" + df.format(Double.parseDouble(transferFee)) + " " + rgmtSendMoneys.getSendCurrency()));
            }
        }
        Assert.assertTrue(formContent.contains(rgmtSendMoneys.getAccount()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getAccount()));
        Assert.assertTrue(formContent.contains(rgmtContacts.getContactName()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtContacts.getContactName()));
        if (!(rgmtSendMoneys.getAlert() == null)) {
            Assert.assertTrue(formContent.contains(rgmtSendMoneys.getAlert()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtSendMoneys.getAlert()));
        }
        String homeAddressDetail = findElementBy(rgmtHomeAddressValueDetailXpath).getText();
        if ((!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea))) && (!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)))){
            Assert.assertTrue(homeAddressDetail.replaceAll(" ", "").contains(rgmtContacts.getContactAddress().replaceAll(" ", "") + "," + rgmtContacts.getCountryName().replaceAll(" ","")), String.format("'%s' expected label not seen in actual content '%s'",
                    homeAddressDetail.replaceAll(" ", ""), rgmtContacts.getContactAddress().replaceAll(" ", "") + "," + rgmtContacts.getCountryName()));
        }
        Assert.assertTrue(formContent.contains(rgmtContacts.getBankCode()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtContacts.getBankCode()));
        if (!(recipientBankIdType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtIBAN))) {
            Assert.assertTrue(formContent.contains(rgmtContacts.getBankAccountNumber()), String.format("'%s' expected label not seen in actual content '%s'", formContent, rgmtContacts.getBankAccountNumber()));
        }
        if ((!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka))) && (!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)))) {
            Map<String, String> bankMap = BOS_getBankDetails.getRGMTBankDetails();
            String bankNameAPI = bankMap.get(BOS_Base.Key.rgmtInstitutionTitle);
            String branchAddressAPI = bankMap.get(BOS_Base.Key.rgmtAddressOne);
            String cityAPI = bankMap.get(BOS_Base.Key.rgmtCity);
            String countryISOAPI = bankMap.get(BOS_Base.Key.rgmtCountryISO);
            Assert.assertTrue(formContent.contains(bankNameAPI.replace(LocaleWeb.RGMT.rgmtNationalAssociation,"")), String.format("'%s' expected label not seen in actual content '%s'", formContent, bankNameAPI));
            if (!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS))) {
                if (!(branchAddressAPI == null)) {
                    Assert.assertTrue(formContent.contains(branchAddressAPI), String.format("'%s' expected label not seen in actual content '%s'", formContent, branchAddressAPI));
                }
                if (!(cityAPI == null)) {
                    Assert.assertTrue(formContent.contains(cityAPI), String.format("'%s' expected label not seen in actual content '%s'", formContent, cityAPI));
                }
            }
            if (!(countryISOAPI == null)) {
                Assert.assertTrue(formContent.contains(countryISOAPI), String.format("'%s' expected label not seen in actual content '%s'", formContent, countryISOAPI));
            }
        }
        waitForElementToPresentAndDisplayed(rgmtGotItButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(rgmtCancelButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(rgmtBackButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyYellowBanner() throws Exception {
        waitForElementToPresentAndDisplayed(rgmtYellowBannerXpath, AutomationData.WAIT_TIME_60S);
        String yellowBanner = findElementBy(rgmtYellowBannerXpath).getText();
        Assert.assertTrue(yellowBanner.contains(LocaleWeb.RGMT.rgmtYelloBannerText), String.format("'%s' expected label not seen in actual content '%s'", yellowBanner, LocaleWeb.RGMT.rgmtYelloBannerText));
    }

    @Override
    public void verifyHowMuch() throws Exception {
        Map<String,String> rateMap = BOS_getFXQuote.getRGMTFXQuote();
        String theyReceiveAmountApi = rateMap.get(BOS_Base.Key.rgmtCreditedAmount);
        String theyReceiveCurrencyApi = rateMap.get(BOS_Base.Key.rgmtCredCurrencyKey);
        String theyReceiveAmountUI = findElementBy(rgmtTheyNeedToReceiveAmountXpath).getText();
        if (LocaleWeb.isFrench()){
            theyReceiveAmountUI = theyReceiveAmountUI.replace(" ","");
        }else{theyReceiveAmountUI = theyReceiveAmountUI.replace(",","");}
        rgmtSendMoneys.setContactReceives(theyReceiveAmountUI);
        Logger.logComment("theyReceiveAmountUI: " + theyReceiveAmountUI);
        Logger.logComment("theyReceiveAmountApi: " + theyReceiveAmountApi);
        String theyReceiveCurrencyUI = findElementBy(rgmtTheyReceiveCurrencyXpath).getText();
        Logger.logComment("theyRecieveCurrencyUI: " + theyReceiveCurrencyUI);
        Logger.logComment("theyReceiveCurrencyApi: " + theyReceiveCurrencyApi);
        if (LocaleWeb.isFrench()) {theyReceiveAmountApi = theyReceiveAmountApi.replace(",","").replace(".",",");}
        Assert.assertTrue(theyReceiveAmountUI.contains(theyReceiveAmountApi), String.format("'%s' expected amount not seen in actual content '%s'", theyReceiveAmountUI, theyReceiveAmountApi));
        Assert.assertTrue(theyReceiveCurrencyUI.contains(theyReceiveCurrencyApi), String.format("'%s' expected currency not seen in actual content '%s'", theyReceiveAmountUI, theyReceiveAmountApi));
    }

    @Override
    public void verifyHowMuchTheyReceive() throws Exception {
        Map<String,String> rateMap = BOS_getFXQuote.getRGMTFXQuote();
        String youSendAmountApi = rateMap.get(BOS_Base.Key.rgmtPrincipalAmount);
        String youSendCurrencyApi = rateMap.get(BOS_Base.Key.rgmtPrincipleCurrencyKey);
        String youSendAmountUI = findElementBy(rgmtTheyNeedToSendAmountXpath).getText();
        if (LocaleWeb.isFrench()){
            youSendAmountUI = youSendAmountUI.replaceAll(" ","");
        }else{youSendAmountUI = youSendAmountUI.replaceAll(",","");}
        rgmtSendMoneys.setContactReceives(youSendAmountUI);
        Logger.logComment("youSendAmountUI: " + youSendAmountUI);
        Logger.logComment("youSendAmountApi: " + youSendAmountApi);
        String youSendCurrencyUI = findElementBy(rgmtYouSendCurrencyXpath).getText();
        Logger.logComment("youSendCurrencyUI: " + youSendCurrencyUI);
        Logger.logComment("youSendCurrencyApi: " + youSendCurrencyApi);
        if (LocaleWeb.isFrench()) {youSendAmountApi = youSendAmountApi.replace(",","").replace(".",",");}
        Assert.assertTrue(youSendAmountUI.contains(youSendAmountApi), String.format("'%s' expected amount not seen in actual content '%s'", youSendAmountUI, youSendAmountApi));
        Assert.assertTrue(youSendCurrencyUI.contains(youSendCurrencyApi), String.format("'%s' expected currency not seen in actual content '%s'", youSendCurrencyUI, youSendCurrencyApi));
    }

    @Override
    public void verifyExchangeRate() throws Exception {
        Map<String,String> rateMap = BOS_getFXQuote.getRGMTFXQuote();
        String quoteFxRateApi = rateMap.get(BOS_Base.Key.rgmtQuoteFxRate);
        rgmtSendMoneys.setExchangeRate(quoteFxRateApi);
        String theyReceiveCurrencyApi = rateMap.get(BOS_Base.Key.rgmtCredCurrencyKey);
        rgmtSendMoneys.setRecieveCurrency(theyReceiveCurrencyApi);
        String youSendCurrencyApi = rateMap.get(BOS_Base.Key.rgmtPrincipleCurrencyKey);
        if ((LocaleWeb.isFrench()) && (youSendCurrencyApi.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSenderLocalCurrency))) { youSendCurrencyApi= LocaleWeb.RGMT.rgmtSenderFrenchCurrency;}
        rgmtSendMoneys.setSendCurrency(youSendCurrencyApi);
        String exchangeRate = findElementBy(rgmtFormExchangeRate).getText();
        Logger.logComment("exchangeRate: " + exchangeRate);
        if (LocaleWeb.isFrench()) {quoteFxRateApi = quoteFxRateApi.replace(",","").replace(".",",");}
        Assert.assertTrue(exchangeRate.contains(quoteFxRateApi), String.format("'%s' expected rate not seen in actual content '%s'", exchangeRate, quoteFxRateApi));
        Assert.assertTrue(exchangeRate.contains(youSendCurrencyApi), String.format("'%s' expected currency not seen in actual content '%s'", exchangeRate, youSendCurrencyApi));
        Assert.assertTrue(exchangeRate.contains(theyReceiveCurrencyApi), String.format("'%s' expected currency not seen in actual content '%s'", exchangeRate, theyReceiveCurrencyApi));
        Assert.assertTrue(exchangeRate.contains(LocaleWeb.RGMT.rgmtExchangeRate), String.format("'%s' expected text not seen in actual content '%s'", exchangeRate, LocaleWeb.RGMT.rgmtExchangeRate));
    }

    @Override
    public void clickBackButtonInRgmt() throws Exception {
        waitForElementToPresentAndDisplayed(rgmtBackButtonXpath, AutomationData.WAIT_TIME_60S);
        WebElement rgmtBackButtonElem = findElementBy(rgmtBackButtonXpath);
        rgmtBackButtonElem.click();
    }

    @Override
    public void verifyStep3Page() throws Exception {
        String confirmTransfer = findElementByAndTime(rgmtConfirmTransferXpath,AutomationData.WAIT_TIME_90S).getText();
        if (LocaleWeb.isEnglish()){confirmTransfer = confirmTransfer.replaceAll(",","");}
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtTransferMoneyTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtTranferMoneyTitleText, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep3TransferMoney);
        takeOverStep.add(LocaleWeb.RGMT.rgmtConformationTransferMoney);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.rgmtDoneTransferMoney), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.rgmtDoneTransferMoney));
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.rgmtShouldReceive), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.rgmtShouldReceive));
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.rgmtYouCanCheck), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.rgmtYouCanCheck));
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.globalTransferHistoryLink), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.globalTransferHistory));
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.rgmtConfirmationNumber), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.rgmtConfirmationNumber));
        Assert.assertTrue(findElementBy(rgmtPrintLinkXpath).isDisplayed(), "Print link is not displayed");
        Assert.assertTrue(findElementBy(rgmtGTHLinkXpath).isDisplayed(), "Global transfer history link is not displayed");
        Assert.assertTrue(findElementBy(rgmtConfirmationImgXpath).isDisplayed(), "Confirmation image link is not displayed");
        DecimalFormat df = new DecimalFormat("0.00");
        String strTransferAmount = rgmtSendMoneys.getTransferAmount();
        String rgmtCAD = " " + LocaleWeb.RGMT.rgmtCAD;
        String rgmtUSD = " " + LocaleWeb.RGMT.rgmtUSD;
        Double transferAmount = Double.parseDouble(strTransferAmount.replace("$","").replace(rgmtCAD,"").replace(rgmtUSD,""));
        strTransferAmount = df.format(transferAmount);
        if (LocaleWeb.isFrench()){strTransferAmount = strTransferAmount.replace(".",",");}
        Assert.assertTrue(confirmTransfer.contains(strTransferAmount), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, strTransferAmount));
        if (LocaleWeb.isFrench()){
            String strContactReceivesTxt = rgmtSendMoneys.getContactReceives() + " " + rgmtSendMoneys.getRecieveCurrency();
            Assert.assertTrue(confirmTransfer.replaceAll(" ","").contains(strContactReceivesTxt.replaceAll(" ","")),
                    String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, strContactReceivesTxt));
        }else{
            Assert.assertTrue(confirmTransfer.contains(rgmtSendMoneys.getContactReceives() + " " + rgmtSendMoneys.getRecieveCurrency()),
                    String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, rgmtSendMoneys.getContactReceives() + " " + rgmtSendMoneys.getRecieveCurrency()));
        }
        Assert.assertTrue(confirmTransfer.contains(rgmtContacts.getContactName()), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, rgmtContacts.getContactName()));
        String confirmationNumber = findElementBy(rgmtConfirmNumberXpath).getText();
        Pattern pattern = Pattern.compile("[.\\s\\S]+[0-9]{6,15}");
        Matcher matcher = pattern.matcher(confirmationNumber);
        if (!matcher.find()){
            Assert.assertTrue(false, "Confirmation number not correct or not available");
        }
        waitForElementToPresentAndDisplayed(rgmtGotItButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(rgmtCancelButtonXpath, AutomationData.WAIT_TIME_60S);
        // After 2 minutes we can see in Global transfer history last transaction
        TimeUnit.MINUTES.sleep(2);
    }

    public void verifyStep3PageWithOutTransactionFees() throws Exception {
        String confirmTransfer = findElementByAndTime(rgmtConfirmTransferXpath,AutomationData.WAIT_TIME_60S).getText();
        if (LocaleWeb.isEnglish()){confirmTransfer = confirmTransfer.replaceAll(",","");}
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtTransferMoneyTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtTranferMoneyTitleText, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep3TransferMoney);
        takeOverStep.add(LocaleWeb.RGMT.rgmtConformationTransferMoney);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.rgmtDoneTransferMoney), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.rgmtDoneTransferMoney));
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.rgmtShouldReceive), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.rgmtShouldReceive));
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.rgmtYouCanCheck), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.rgmtYouCanCheck));
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.globalTransferHistory), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.globalTransferHistory));
        Assert.assertTrue(confirmTransfer.contains(LocaleWeb.RGMT.rgmtConfirmationNumber), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, LocaleWeb.RGMT.rgmtConfirmationNumber));
        Assert.assertTrue(findElementBy(rgmtPrintLinkXpath).isDisplayed(), "Print link is not displayed");
        Assert.assertTrue(findElementBy(rgmtGTHLinkXpath).isDisplayed(), "Global transfer history link is not displayed");
        Assert.assertTrue(findElementBy(rgmtConfirmationImgXpath).isDisplayed(), "Confirmation image link is not displayed");
        DecimalFormat df = new DecimalFormat("0.00");
        Map<String,String> rateMap = BOS_getFXQuote.getRGMTFXQuote();
        String youSendAmountApi = rateMap.get(BOS_Base.Key.rgmtPrincipalAmount);
        String strTransferAmount = youSendAmountApi;
        String rgmtCAD = " " + LocaleWeb.RGMT.rgmtCAD;
        String rgmtUSD = " " + LocaleWeb.RGMT.rgmtUSD;
        Double transferAmount = Double.parseDouble(strTransferAmount.replace("$","").replace(rgmtCAD,"").replace(rgmtUSD,""));
        strTransferAmount = df.format(transferAmount);
        if (LocaleWeb.isFrench()){strTransferAmount = strTransferAmount.replace(".",",");}
        Assert.assertTrue(confirmTransfer.contains(strTransferAmount), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, strTransferAmount));
        if (rgmtSendMoneys.getRecieveCurrency() == null){
            Assert.assertTrue(confirmTransfer.contains(rgmtSendMoneys.getContactReceives()), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, rgmtSendMoneys.getContactReceives()));
        }else {
            Assert.assertTrue(confirmTransfer.contains(rgmtSendMoneys.getContactReceives() + " " + rgmtSendMoneys.getRecieveCurrency()),
                    String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, rgmtSendMoneys.getContactReceives() + " " + rgmtSendMoneys.getRecieveCurrency()));
        }
        Assert.assertTrue(confirmTransfer.contains(rgmtContacts.getContactName()), String.format("'%s' expected text not seen in actual content '%s'", confirmTransfer, rgmtContacts.getContactName()));
        String confirmationNumber = findElementBy(rgmtConfirmNumberXpath).getText();
        Pattern pattern = Pattern.compile("[.\\s\\S]+[0-9]{6,15}");
        Matcher matcher = pattern.matcher(confirmationNumber);
        if (!matcher.find()){
            Assert.assertTrue(false, "Confirmation number not correct or not available");
        }
        waitForElementToPresentAndDisplayed(rgmtGotItButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(rgmtCancelButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickCheckStatus() throws Exception {
        waitForElementToPresentAndDisplayed(rgmtCancelButtonXpath, AutomationData.WAIT_TIME_60S);
        WebElement rgmtCancelButtonElem = findElementBy(rgmtCancelButtonXpath);
        rgmtCancelButtonElem.click();
    }

    @Override
    public void searchAndClickLastContact() throws Exception {
        waitForElementToPresentAndDisplayed(rgmtFirstRowInGTHXpath, AutomationData.WAIT_TIME_90S);
        String firstRow = findElementByAndTime(rgmtFirstRowInGTHXpath, AutomationData.WAIT_TIME_30S).getText();
        List<Map> rgmtHistoryList = BOS_getRGMTPaymentHistory.getRGMTPaymentHistoryList();
        Map rgmtHistory = rgmtHistoryList.get(0);
        String firstName = (String) rgmtHistory.get(BOS_Base.Key.rgmtHistoryFirstName);
        String lastName = (String) rgmtHistory.get(BOS_Base.Key.rgmtHistoryLastName);
        String status = rgmtHistory.get(BOS_Base.Key.rgmtStatus).toString();
        rgmtSendMoneys.setStatus(status);
        String transactionDate = rgmtHistory.get(BOS_Base.Key.rgmtTransactionDate).toString();
        Date date = new SimpleDateFormat("yyyy-MM-dd").parse(transactionDate.split(" ")[0]);
        String sendRGMTDate = replaceNBSP(common.getShortDateFormat(date));
        rgmtSendMoneys.setSendDate(sendRGMTDate);
        String remittanceAmount = (String) rgmtHistory.get(BOS_Base.Key.rgmtRemittanceAmount);
        String transactionAmount = (String) rgmtHistory.get(BOS_Base.Key.rgmtTransactionAmount);
        if(LocaleBase.isFrench()) {
            remittanceAmount = remittanceAmount.replace(" ", "").replace(".",",");
            transactionAmount = transactionAmount.replace(" ", "").replace(".",",");
        }else{
            remittanceAmount = remittanceAmount.replace(",", "");
            transactionAmount = transactionAmount.replace(",", "");
        }
        String remittanceAmountCurrencyCode = (String) rgmtHistory.get(BOS_Base.Key.rgmtRemittanceAmountCurrencyCode);
        String transactionAmountCurrencyCode = (String) rgmtHistory.get(BOS_Base.Key.rgmtRemittanceAmountCurrencyCode);
        String rgmtStatus = StringUtils.capitalize(RGMTLandingBase.rgmtMapOfStatus.get(status));
        Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", firstName));
        Assert.assertTrue(firstRow.contains(firstName), String.format("'%s' RGMT Transaction History doesn't contain expected text '%s'", firstRow, firstName));
        Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", lastName));
        Assert.assertTrue(firstRow.contains(lastName), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", firstRow, lastName));
        Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", rgmtStatus));
        Assert.assertTrue(firstRow.toLowerCase().contains(rgmtStatus.toLowerCase()), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", firstRow, rgmtStatus));
        Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", sendRGMTDate));
        Assert.assertTrue(firstRow.contains(sendRGMTDate), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", firstRow, sendRGMTDate));
        Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", remittanceAmount));
        if(LocaleBase.isFrench()) {
            Assert.assertTrue(firstRow.replace(" ", "").contains(remittanceAmount), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", firstRow, remittanceAmount));
        }else{
            Assert.assertTrue(firstRow.replace(",", "").contains(remittanceAmount), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", firstRow, remittanceAmount));
        }
        Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", transactionAmount));
        if(LocaleBase.isFrench()) {
            Assert.assertTrue(firstRow.replace(" ","").replaceAll(" -", "").contains(transactionAmount), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", firstRow, transactionAmount));
        }else{
            Assert.assertTrue(firstRow.replace(",","").replaceAll(" -", "").contains(transactionAmount), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", firstRow, transactionAmount));
        }
        Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", remittanceAmountCurrencyCode));
        Assert.assertTrue(firstRow.contains(remittanceAmountCurrencyCode), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", firstRow, remittanceAmountCurrencyCode));
        Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", transactionAmountCurrencyCode));
        Assert.assertTrue(firstRow.contains(transactionAmountCurrencyCode), String.format("'%s' EMT Transaction doesn't contain expected text '%s'", firstRow, transactionAmountCurrencyCode));
        if(firstRow.contains(rgmtContacts.getContactName())){
            WebElement contactNameElem = findElementBy(By.xpath(String.format("(//fdc-link//a[contains(@aria-label,'%s')])[1]", rgmtContacts.getContactName())));
            contactNameElem.click();
        } else{
            Logger.logComment("Can not find last transaction contact name");
        }
    }

    @Override
    public void verifyTransferDetailsPage() throws Exception {
        waitForElementToPresentAndDisplayed(rgmtContactInformationXpath, AutomationData.WAIT_TIME_90S);
        WebElement rgmtContactInformationElem = findElementBy(rgmtContactInformationXpath);
        rgmtContactInformationElem.click();
        if (LocaleWeb.RGMT.rgmtCountriesRequiredSenderInfo.contains(rgmtContacts.getCountryName())){
            WebElement rgmtCollapsedYourInformationElem = findElementBy(rgmtCollapsedYourInformationXpath);
            rgmtCollapsedYourInformationElem.click();
        }
        String form = findElementBy(rgmtTransferDetailsPageXpath).getText();
        ArrayList<String> transferDetails = new ArrayList<>();
        transferDetails.add(LocaleWeb.RGMT.rgmtTransferDetails);
        transferDetails.add(LocaleWeb.RGMT.rgmtStatusLabel);
        transferDetails.add(LocaleWeb.RGMT.rgmtDataSent);
        String countryName = rgmtContacts.getCountryName();
        if (LocaleWeb.RGMT.rgmtCountriesRequiredSenderInfo.contains(countryName)){
            transferDetails.add(LocaleWeb.RGMT.rgmtYourInformation);
            transferDetails.add(LocaleWeb.RGMT.rgmtReasonForSendingInTransferDetails);
        }
        transferDetails.add(LocaleWeb.RGMT.rgmtContactInformation);
        transferDetails.add(LocaleWeb.RGMT.rgmtAddressInViewContactPage);
        if (!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS))) {
            transferDetails.add(LocaleWeb.RGMT.rgmtBankAddressInViewContactPage); }
        transferDetails.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        transferDetails.add(LocaleWeb.RGMT.rgmtLastUpdate);
        if (!(form.contains(LocaleWeb.RGMT.rgmtRejected))){ transferDetails.add(LocaleWeb.RGMT.rgmtTransferProcessedText);}
        transferDetails.forEach(details -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", details));
            Assert.assertTrue(form.contains(details), String.format("'%s' expected label not seen in actual content '%s'", details, form));
        });
        String countryISOAPI = null;
        String provinceAPI = null;
        String branchAddressAPI = null;
        String cityAPI = null;
        if ((!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka))) && (!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))) && (!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)))) {
            Map<String, String> bankMap = BOS_getBankDetails.getRGMTBankDetails();
            provinceAPI = bankMap.get(BOS_Base.Key.rgmtStateProvinceRegion);
            branchAddressAPI = bankMap.get(BOS_Base.Key.rgmtAddressOne);
            cityAPI = bankMap.get(BOS_Base.Key.rgmtCity);
            countryISOAPI = bankMap.get(BOS_Base.Key.rgmtCountryISO);
        }
        String addressInformation = findElementBy(rgmtAddressInTransferPage).getText().replaceAll("\n", " ").replaceAll(" ", "").replaceAll(",", "");
        Logger.logComment("addressInformation: " + addressInformation);
        String addressInformationData = null;
        if (countryISOAPI == null) {
            addressInformationData = rgmtContacts.getContactAddress().replaceAll(",", "").replaceAll(" ", "");
        } else {
            addressInformationData = rgmtContacts.getContactAddress().replaceAll(",", "").replaceAll(" ", "") + countryISOAPI;
        }
        Logger.logComment("addressInformationData: " + addressInformationData);
        String logo = findElementBy(rgmtLogoXpath).getAttribute("src");
        Logger.logComment("logo: " + logo);
        Assert.assertTrue(logo.contains(rgmtContacts.getContactName().substring(0,1)), String.format("'%s' expected label not seen in actual content '%s'", logo, rgmtContacts.getContactName().substring(0,2)));
        Logger.logComment("logoName: " + rgmtContacts.getContactName().substring(0,1));
        String transferAmountLoc = findElementBy(rgmtAmountInTransferDetailsPage).getText();
        if (LocaleWeb.isEnglish()){transferAmountLoc = transferAmountLoc.replaceAll(",","");}
        DecimalFormat df = new DecimalFormat("0.00");
        String strTransferAmount = rgmtSendMoneys.getTransferAmount();
        String rgmtCAD = " " + LocaleWeb.RGMT.rgmtCAD;
        String rgmtUSD = " " + LocaleWeb.RGMT.rgmtUSD;
        String senderCurrency = LocaleWeb.RGMT.rgmtCAD;
        if ((strTransferAmount.contains(LocaleWeb.RGMT.rgmtSenderLocalCurrency)) || (strTransferAmount.contains(LocaleWeb.RGMT.rgmtSenderFrenchCurrency))){
            senderCurrency = LocaleWeb.RGMT.rgmtCAD;
        }
        else {senderCurrency = LocaleWeb.RGMT.rgmtUSD;}
        Double transferAmount1 = Double.parseDouble(strTransferAmount.replace("$","").replace(rgmtCAD,"").replace(rgmtUSD,""));
        strTransferAmount = df.format(transferAmount1);
        String transferAmount = null;
        if (LocaleWeb.isFrench()) {
            transferAmount = strTransferAmount.replace(".",",") + " $ " + senderCurrency + " = " + rgmtSendMoneys.getContactReceives() + " " + rgmtSendMoneys.getRecieveCurrency();
            Assert.assertTrue(transferAmountLoc.replaceAll(" ","").contains(transferAmount.replaceAll(" ","")), String.format("'%s' expected label not seen in actual content '%s'", transferAmountLoc, transferAmount));
        }else{
            transferAmount = "$" + strTransferAmount + " " + senderCurrency + " = " + rgmtSendMoneys.getContactReceives() + " " + rgmtSendMoneys.getRecieveCurrency();
            Assert.assertTrue(transferAmountLoc.contains(transferAmount), String.format("'%s' expected label not seen in actual content '%s'", transferAmountLoc, transferAmount));
        }
        Assert.assertTrue(form.contains(rgmtContacts.getContactName()), String.format("'%s' expected label not seen in actual content '%s'", form, rgmtContacts.getContactName()));
        String strStatus = rgmtSendMoneys.getStatus();
        String strDate = rgmtSendMoneys.getSendDate();
        if (LocaleWeb.isFrench()){
            if (strStatus.contains(LocaleWeb.RGMT.rgmtRejectStatus)){strStatus = LocaleWeb.RGMT.rgmtRejected;}
            if (strStatus.contains(LocaleWeb.RGMT.rgmtInProgressStatus)){strStatus = LocaleWeb.RGMT.rgmtInProgress;}
            if (strStatus.contains(LocaleWeb.RGMT.rgmtCancelledStatus)){strStatus = LocaleWeb.RGMT.rgmtCancelled;}
        }
        Assert.assertTrue(form.toLowerCase().contains(strStatus.toLowerCase()), String.format("'%s' expected label not seen in actual content '%s'", form, strStatus));
        Assert.assertTrue(form.contains(strDate), String.format("'%s' expected label not seen in actual content '%s'", form, strDate));
        countryName = rgmtContacts.getCountryName();
        if (LocaleWeb.RGMT.rgmtCountriesRequiredSenderInfo.contains(countryName)){
            Assert.assertTrue(form.contains(rgmtSendMoneys.getReason()), String.format("'%s' expected label not seen in actual content '%s'", form, rgmtSendMoneys.getReason()));
        }
        Assert.assertTrue(addressInformation.contains(addressInformationData), String.format("'%s' expected label not seen in actual content '%s'", addressInformation, addressInformationData));
        if (!(provinceAPI == null)) {
            Assert.assertTrue(form.contains(provinceAPI), String.format("'%s' expected label not seen in actual content '%s'", form, provinceAPI));
        }
        if (!(branchAddressAPI == null)) {
            Assert.assertTrue(form.contains(branchAddressAPI), String.format("'%s' expected label not seen in actual content '%s'", form, branchAddressAPI));
        }
        if (!(cityAPI == null)) {
            Assert.assertTrue(form.contains(cityAPI), String.format("'%s' expected label not seen in actual content '%s'", form, cityAPI));
        }
        if (!(countryISOAPI == null)) {
            Assert.assertTrue(form.contains(countryISOAPI), String.format("'%s' expected label not seen in actual content '%s'", form, countryISOAPI));
        }
        Assert.assertTrue(findElementBy(rgmtMoneyTransferHistoryLinkXpath).isDisplayed(), "Transfer History link is not displayed");
        Assert.assertTrue(findElementBy(rgmtPrintXpath).isDisplayed(), "Print link is not displayed");
    }

    @Override
    public void clickLink() throws Exception {
        waitForElementToPresentAndDisplayed(rgmtMoneyTransferHistoryLinkXpath, AutomationData.WAIT_TIME_90S);
        WebElement rgmtMoneyTransferHistoryElem = findElementBy(rgmtMoneyTransferHistoryLinkXpath);
        rgmtMoneyTransferHistoryElem.click();
    }

    public void enterSenderInfoInTransferScreen() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMoroco)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryThailand)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJapan)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySouthAfrica))){
            rgmtSendMoney.selectReasonInDropDown(2);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            rgmtSendMoney.selectReasonInDropDown(3);
            rgmtSendMoney.selectSenderSourceOfIncomeInDropDown(2);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
            rgmtSendMoney.selectReasonInDropDown(4);
            rgmtSendMoney.selectOccupationInDropDown(3);
            rgmtSendMoney.selectSenderSourceOfIncomeInDropDown(3);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            rgmtSendMoney.selectReasonInDropDown(2);
            Faker faker = AutomationData.getFakeData();
            rgmtSendMoney.enterSenderPhoneNumber(faker.number().digits(10));
            rgmtSendMoney.selectNationalityInDropDown(4);
            rgmtSendMoney.selectSenderSourceOfIncomeInDropDown(3);
        }
    }

    public void enterSenderPhoneNumber(String phoneNumber) throws Exception {
        WebElement phoneNumberInput = takeover.getElementFromModal(senderPhoneNumberInputFieldXpath, AutomationData.WAIT_TIME_60S);
        phoneNumberInput.clear();
        phoneNumberInput.sendKeys(phoneNumber);
        rgmtSendMoneys.setSenderPhoneNumber(phoneNumber);
    }

    public void selectPurposeOfPayment(String purposeOfPayment) throws Exception {
        WebElement selectPurposeOfPayment = findElementBy(selectDropDownPurposeOfPaymentXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(purposeOfPayment , selectPurposeOfPayment);
        rgmtSendMoneys.setReason(purposeOfPayment);
    }

    public void selectNationality(String nationality) throws Exception {
        WebElement selectNationality = findElementBy(selectDropDownNationalityXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(nationality , selectNationality);
        rgmtSendMoneys.setSenderNationality(nationality);
    }

    public void selectNationalityInDropDown(int index) throws Exception {
        Select selectNationality = new Select(findElementBy(selectDropDownNationalityXpath));
        selectNationality.selectByIndex(index);
        String[] displayedNationalityTxt = selectNationality.getFirstSelectedOption().getAttribute("innerText").split(" ");
        rgmtSendMoneys.setSenderNationality(displayedNationalityTxt[0]);
        Logger.logComment("displayedNationalityTxt: " + displayedNationalityTxt[0]);
    }

    public void selectSenderSourceOfIncome(String sourceOfIncome) throws Exception {
        WebElement selectSourceOfIncome = findElementBy(selectDropDownSenderSourceOfInfoXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(sourceOfIncome , selectSourceOfIncome);
        rgmtSendMoneys.setSenderSourceOfIncome(sourceOfIncome);
    }

    public void selectSenderSourceOfIncomeInDropDown(int index) throws Exception {
        Select selectSenderSourceOfIncome = new Select(findElementBy(selectDropDownSenderSourceOfInfoXpath));
        selectSenderSourceOfIncome.selectByIndex(index);
        String[] displayedSourceOfIncomeTxt = selectSenderSourceOfIncome.getFirstSelectedOption().getAttribute("innerText").split(" ");
        rgmtSendMoneys.setSenderSourceOfIncome(displayedSourceOfIncomeTxt[0]);
        Logger.logComment("displayedSourceOfIncomeTxt: " + displayedSourceOfIncomeTxt[0]);
    }

    public void selectOccupation(String occupation) throws Exception {
        WebElement selectOccupation = findElementBy(selectDropDownOccupationXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(occupation , selectOccupation);
        rgmtSendMoneys.setSenderOccupation(occupation);
    }

    public void selectOccupationInDropDown(int index) throws Exception {
        Select selectOccupation = new Select(findElementBy(selectDropDownOccupationXpath));
        selectOccupation.selectByIndex(index);
        String[] displayedOccupationTxt = selectOccupation.getFirstSelectedOption().getAttribute("innerText").split(" ");
        rgmtSendMoneys.setSenderOccupation(displayedOccupationTxt[0]);
        Logger.logComment("displayedOccupationTxt: " + displayedOccupationTxt[0]);
    }
}