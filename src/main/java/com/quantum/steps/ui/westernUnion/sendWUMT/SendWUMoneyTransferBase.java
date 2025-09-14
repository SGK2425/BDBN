package com.quantum.steps.ui.westernUnion.sendWUMT;

import com.quantum.interfaces.SendWUMoneyTransferInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.westernUnion.*;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import com.quantum.steps.ui.westernUnion.transferHistory.WUTransferHistoryBase;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class SendWUMoneyTransferBase extends PageObject_Base implements SendWUMoneyTransferInterface {

    private static String restrictionMessage,acctToDisplay;
    private static int countryIndex;
    private final String countryWithProvinceAndCityFields = "Mexico";
    private final String textWithSpecialCharacters = "Test$p$#%@#$Charact_(&(&*";

    private final By sendWUMTPageTitle = By.id("intl-remit-send-money-takeover-title");
    private final By sendWUBodyBy = By.xpath("//*[@class='takeover-body']");
    private final By sendWUStep1AccountFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='accountSelectControl']");
    private final By sendWUStep1AccountFDCSelectDropDownBy = By.xpath("//fdc-dropdown[@formcontrolname='accountSelectControl']//select[contains(@class,'select')]");
    private final By sendWUStep1IntroHeading = By.xpath(String.format("//app-inline-takeover//b[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferIntroHeading));
    private final By sendWUStep1IntroMsg = By.xpath(String.format("//app-inline-takeover//b[contains(text(),\"%s\")]//parent::div",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferIntroHeading));
    private final By sendWUStep1FindLink = By.id("intl-remit-send-money-link");
    private final By sendWUStep1FindLinkTxt = By.xpath("//fdc-link//span[@class='fdc-body1']");
    private final By sendWUStep1ContactLabel = By.xpath(String.format("//form//b[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferContactInfoHeading));
    private final By sendWUStep1FullName = By.xpath(String.format("//form//b[contains(text(),'%s')]//following::div[1]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferContactInfoHeading));
    private final By sendWUStep1Address = By.xpath(String.format("//form//b[contains(text(),'%s')]//following::div[2]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferContactInfoHeading));
    private final By sendWUStep1PhoneNum = By.xpath(String.format("//form//b[contains(text(),'%s')]//following::div[3]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferContactInfoHeading));
    private final By sendWUStep1AddressHeadsUpHeader = By.xpath(String.format("//form//div[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferAddressHeadsUpHeader));
    private final By sendWUStep1AddressHeadsUpBody = By.xpath(String.format("//form//p[contains(text(),\"%s\")]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferAddressHeadsUpMsg));
    private final By sendWUStep1CountryLabel = By.xpath("//fdc-dropdown[@id='intl-remit-send-money-country-selection']//label");
    private final By sendWUStep1CountryDefaultValue = By.xpath(String.format("//fdc-dropdown[@id='intl-remit-send-money-country-selection']//option[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCountryDrpdownDefaultTxt));
    private final By sendWUStep1ProvinceDefaultValue = By.xpath(String.format("//fdc-dropdown[@id='intl-remit-send-money-province-selection']//option[contains(text(),\"%s\")]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferProvinceDrpdownDefaultTxt));
    private final By sendWUStep1CurrencyLabel = By.xpath("//fdc-dropdown[@id='intl-remit-send-money-currency-selection']//label");
    private final By sendWUStep1CurrencyDefaultValue = By.xpath(String.format("//fdc-dropdown[@id='intl-remit-send-money-currency-selection']//option[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCurrencyDefaultVal));
    private final By sendWUStep1PromotionCodeLabel = By.xpath("//fdc-input[@id='intl-remit-send-money-promo-input']//label");
    private final By sendWUStep1PromotionCodeInput = By.xpath("//fdc-input[@id='intl-remit-send-money-promo-input']//input");
    private final By sendWUStep1PromoCodeTooltipBtn = By.xpath("//fdc-button//button[@id='intl-remit-send-moneypromo-details-info-ariaDescribedby-btn']");
    private final By sendWUStep1FeeLabel = By.id("intl-remit-send-money-fee-label");
    private final By sendWUStep1FeeCalcluated = By.id("intl-remit-send-money-fee-val");
    private final By sendWUStep1PromoCodeDiscountLabel = By.id("intl-remit-send-money-discount-label");
    private final By sendWUStep1PromoCodeDiscountCalculated = By.id("intl-remit-send-money-discount-val");
    private final By sendWUStep1PromoCodeMsg = By.xpath("//fdc-input[@id='intl-remit-send-money-promo-input']//parent::div//following-sibling::div[contains(@class,'fdc-body2')]");
    private final By sendWUStep1TotalAmountLabel = By.id("intl-remit-send-money-total-label");
    private final By sendWUStep1TotalAmountCalulated = By.id("intl-remit-send-money-total-val");
    private final By sendWUStep1TotalAmountTooltipBtn = By.xpath("//fdc-button//button[@id='intl-remit-send-moneytotal-ariaDescribedby-btn']");
    private final By sendWUStep1FromAccountLabel = By.xpath("//fdc-dropdown[@id='intl-remit-send-money-account-selection']//label");
    private final By sendWUStep1FromAccountDefaultValue = By.xpath(String.format("//fdc-dropdown[@id='intl-remit-send-money-account-selection']//option[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFromAccountDefaultVal));
    private final By sendWUStep1InfoMsgHeader = By.xpath("//fdc-info-bar[@id='intl-remit-send-money-info-bar']//div[contains(@class,'bold')]");
    private final By sendWUStep1InfoMsgBody = By.xpath("//fdc-info-bar[@id='intl-remit-send-money-info-bar']//span[contains(@class,'fdc-body1')]");
    private final By sendWUStep1RecipientInfoLabel = By.xpath(String.format("//form//b[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientInfoLabel));
    private final By sendWUStep1FirstNameLabel = By.xpath("//fdc-input[@id='intl-remit-send-money-first-name-input']//label");
    private final By sendWUStep1FirstNameInput = By.xpath("//fdc-input[@id='intl-remit-send-money-first-name-input']//input");
    private final By sendWUStep1LastNameLabel = By.xpath("//fdc-input[@id='intl-remit-send-money-last-name-input']//label");
    private final By sendWUStep1LastNameInput = By.xpath("//fdc-input[@id='intl-remit-send-money-last-name-input']//input");
    private final By sendWUStep1NotifyCheckbox = By.xpath("//fdc-checkbox-refresh//input[@id='intl-remit-send-money-email-check']");
    private final By sendWUStep1EmailInput = By.xpath("//fdc-input[@id='intl-remit-send-money-email-input']//input");
    private final By sendWUStep1NotifyCheckboxTxt = By.xpath("//fdc-checkbox-refresh//span[contains(@class,'fdc-body1')]");
    private final By sendWUStep1NotifyTooltipBtn = By.xpath("//fdc-button//button[@id='intl-remit-send-moneysendEmail-ariaDescribedby-btn']");
    private final By sendWUStep1ProvinceFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='provinceSelectControl']");
    private final By sendWUStep1ProvinceFDCSelectDropDownBy = By.xpath("//fdc-dropdown[@formcontrolname='provinceSelectControl']//select[contains(@class,'select')]");
    private final By sendWUStep1CityFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='citySelectControl']");
    private final By sendWUStep1CityFDCSelectDropDownBy = By.xpath("//fdc-dropdown[@formcontrolname='citySelectControl']//select[contains(@class,'select')]");
    private final By sendWUStep1CountryFDCSelectDropDownBy = By.xpath("//fdc-dropdown[@formcontrolname='countrySelectControl']//select[contains(@class,'select')]");
    private final By sendWUStep1RestrictionLabel = By.xpath(String.format("//fdc-info-bar//div[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRestrictionHeader));
    private final By sendWUStep1RestrictionBody = By.xpath(String.format("//fdc-info-bar//div[contains(text(),'%s')]//following-sibling::p",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRestrictionHeader));
    private final By sendWUStep1CityDefaultValue = By.xpath(String.format("//fdc-dropdown[@id='intl-remit-send-money-city-selection']//option[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCityDrpdownDefaultTxt));
    private final By sendWUStep1CurrencyFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='currencySelectControl']");
    private final By sendWUStep1CurrencyFDCSelectDropDownBy = By.xpath("//fdc-dropdown[@formcontrolname='currencySelectControl']//select[contains(@class,'select')]");
    private final By sendWUTransferMessage = By.xpath(String.format("//div[contains(text(),\"%s\")]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferTransactionMsg));
    private final By sendWUSendingCurrencyToggleBtn = By.xpath("//button[@role='tab'][1]");
    private final By sendWUReceivingCurrencyToggleBtn = By.xpath("//button[@role='tab'][2]");
    private final By sendWUYourSendingLabel = By.xpath("//fdc-currency-input[@id='intl-remit-send-money-send-amount']//label");
    private final By sendWUYourSendingInput = By.xpath("//fdc-currency-input[@id='intl-remit-send-money-send-amount']//input");

    private final By sendWUTheyAreReceivingLabel = By.xpath(String.format("//label[contains(text(),\"%s\")]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferReceivingLabel));
    private final By sendWUReceivingAmountCalculated = By.xpath(String.format("//label[contains(text(),\"%s\")]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferReceivingLabel));
    private final By sendWUSendingAmountCalculated = By.xpath(String.format("//label[contains(text(),\"%s\")]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSendingLabel));
    private final By sendWUTheyAreReceivingInput = By.xpath("//fdc-currency-input[@id='intl-remit-send-money-receive-amount']//input");
    private final By sendWUReceivingCurrency = By.xpath(String.format("//label[contains(text(),\"%s\")]//parent::div//following-sibling::div[@class='currency']",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferReceivingLabel));
    private final By sendWUSendingCurrency = By.xpath(String.format("//div[@class='currency' and contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendingCurrency));
    private final By sendWUExchangeLabel = By.xpath(String.format("//div[@class='label' and contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferExchangeLabel));
    private final By sendWUExchangeBtn = By.xpath("//button[@id='fdc-bFXQUOTE']");
    private final By sendWUExchangeSpinner = By.id("fdc-bFXQUOTE-spinner");
    private final By sendWUExchangeRate = By.xpath("//div[@class='rate']");
    private final By sendWUCalculatedExchangeRate = By.xpath("//div[@class='rate']//span[2]");
    private final By sendWUStep1SecurityHeader = By.xpath(String.format("//div[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSecurityInfoHeader));
    private final By sendWUStep1SecurityQuestionLabel = By.xpath("//fdc-input[@id='intl-remit-send-money-security-question-input']//label");
    private final By sendWUStep1SecurityQuestionInput = By.xpath("//fdc-input[@id='intl-remit-send-money-security-question-input']//input");
    private final By sendWUStep1SecurityQuestionTooltip = By.xpath("//fdc-button//button[@id='intl-remit-send-money-security-question-info-ariaDescribedby-btn']");
    private final By sendWUStep1SecurityAnswerLabel = By.xpath("//fdc-input[@id='intl-remit-send-money-security-answer-input']//label");
    private final By sendWUStep1SecurityAnswerInput = By.xpath("//fdc-input[@id='intl-remit-send-money-security-answer-input']//input");
    private final By sendWUStep1SecurityAnswerTooltip = By.xpath("//fdc-button//button[@id='intl-remit-send-money-security-answer-info-ariaDescribedby-btn']");
    private final By sendWUStep1SecurityAnswerReEnterLabel = By.xpath("//fdc-input[@id='intl-remit-send-money-security-answer-confirm-input']//label");
    private final By sendWUStep1SecurityAnswerReEnterInput = By.xpath("//fdc-input[@id='intl-remit-send-money-security-answer-confirm-input']//input");
    private final By sendWUStep1PromoCodeLoader = By.xpath("//div[contains(@class,'wu-loader-container')]");
    private final By sendWUStep1CountryMissingErr = By.xpath("//fdc-dropdown[@formcontrolname='countrySelectControl']//fdc-inline-error//span");
    private final By sendWUStep1ProvinceMissingErr = By.xpath("//fdc-dropdown[@formcontrolname='provinceSelectControl']//fdc-inline-error//span");
    private final By sendWUStep1CityMissingErr = By.xpath("//fdc-dropdown[@formcontrolname='citySelectControl']//fdc-inline-error//span");
    private final By sendWUStep1CurrencyMissingErr = By.xpath("//fdc-dropdown[@formcontrolname='currencySelectControl']//fdc-inline-error//span");
    private final By sendWUStep1AccountMissingErr = By.xpath("//fdc-dropdown[@formcontrolname='accountSelectControl']//fdc-inline-error//span");
    private final By sendWUFirstNameErr = By.xpath("//fdc-input[@id='intl-remit-send-money-first-name-input']//fdc-inline-error//span");
    private final By sendWULastNameErr = By.xpath("//fdc-input[@id='intl-remit-send-money-last-name-input']//fdc-inline-error//span");
    private final By sendWUEmailErr = By.xpath("//fdc-input[@id='intl-remit-send-money-email-input']//fdc-inline-error//span");
    private final By sendWUSecurityQuestionErr = By.xpath("//fdc-input[@id='intl-remit-send-money-security-question-input']//fdc-inline-error//span");
    private final By sendWUSecurityAnswerErr = By.xpath("//fdc-input[@id='intl-remit-send-money-security-answer-input']//fdc-inline-error//span");
    private final By sendWUSecurityReEnterAnsErr = By.xpath("//fdc-input[@id='intl-remit-send-money-security-answer-confirm-input']//fdc-inline-error//span");
    private final By sendWUCADAmountErr = By.xpath("//fdc-currency-input[@id='intl-remit-send-money-send-amount']//fdc-inline-error//span");
    private final By sendWUDestinationAmountErr = By.xpath("//fdc-currency-input[@id='intl-remit-send-money-receive-amount']//fdc-inline-error//span");
    private final By sendWUTopNotifyDestAmtRangeErr = By.xpath(String.format("//fdc-notification-banner[@id='intl-remit-send-money-error-banner']//p[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.destinationAmountRangeErr));
    private final By sendWUPromoCodeErr = By.xpath("//fdc-input[@id='intl-remit-send-money-promo-input']//fdc-inline-error//span");
    private final By sendWUExchangeWarningBanner = By.xpath("//fdc-notification-banner[@type='warning']//p");
    private final By sendWUTopNotificationBanner = By.xpath("//app-inline-error-summary//fdc-notification-banner");
    private final By sendWUTopNotifyErrMissingCountry = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.countrySelectionMissingErr));
    private final By sendWUTopNotifyErrMissingProvince = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.provinceSelectionMissingErr));
    private final By sendWUTopNotifyErrMissingCity = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.citySelectionMissingErr));
    private final By sendWUTopNotifyErrMissingAccount = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.accountSelectionMissingErr));
    private final By sendWUTopNotifyErrMissingCurrency = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.currencySelectionMissingErr));
    private final By sendWUTopNotifyErrMissingFirstName = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.recipientFirstNameMissingErr));
    private final By sendWUTopNotifyErrMissingLastName = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.recipientLastNameMissingWithSpace));
    private final By sendWUTopNotifyErrMissingEmail = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.wuEmailMandatoryErr));
    private final By sendWUTopNotifyErrFNameSplChar = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.recipientFirstNameSplCharErr));
    private final By sendWUTopNotifyErrLNameSplChar = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.recipientLastNameSplCharErr));
    private final By sendWUTopNotifyEmailFormatErr = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.wuEmailFormatErr));
    private final By sendWUTopNotifyEmailSplCharsErr = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.wuEmailSplCharsErr));
    private final By sendWUTopNotifyErrMissingSecurityQues = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.securityQuestionMissingErr));
    private final By sendWUTopNotifyErrMissingSecurityAns = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.securityAnswerMissingErr));
    private final By sendWUTopNotifyErrSecurityQuesSplChar = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.securityQuestionSplCharsErr));
    private final By sendWUTopNotifyErrSecurityQuesLimit = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.securityQuestionCharLimitErr));
    private final By sendWUTopNotifyErrSecurityAnsSplChar = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.securityAnswerSplCharsErr));
    private final By sendWUTopNotifyErrSecurityAnsLimit = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.securityAnswerCharLimitErr));
    private final By sendWUTopNotifyErrSecurityAnsMismatch = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.securityAnswerDontMatchErr));
    private final By continueBtn = By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@color='primary']//button");
    private final By cancelBtn = By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@color='tertiary']//button");
    private final By step2YourSendingLabel = By.xpath(String.format("//div[contains(text(),\"%s\")]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSendingLabel));

    //Step 2:
    private final By reviewPageIntroXpath = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuReviewPageHeading));
    private final By reviewYouAreSendingAmt = By.xpath("//div[contains(@class,'fdc-heading1')]");
    private final By reviewRecipientName = By.xpath("//div[contains(@class,' medium break-word')]");
    private final By reviewRecipientEmail = By.xpath("//div[contains(@class,' medium break-word')]//following-sibling::div");
    private final By wuDestinationCountryValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuCountryLabel));
    private final By wuRestrictionsHeading = By.xpath(String.format("//div[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRestrictionHeader));
    private final By wuRestrictionsBody = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::p",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRestrictionHeader));
    private final By wuCADAmtValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuCanadianAmountLabel));
    private final By wuForeignCurrAmtValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuForeignCurrencyLabel));
    private final By wuExchangeValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuExchangeRateLabel));
    private final By wuPromoCodeValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferPromotionCodeLabel));
    private final By wuFeeValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFeeLabel));
    private final By wuPromoCodeDiscountValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuPromotionCodeDiscountLabel));
    private final By wuTotalAmountValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferTotalAmountLabel));
    private final By wuAcctToDebitValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuAcctToDebitLabel));
    private final By wuSecurityQuestionValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuSecurityQuestionLabel));
    private final By wuSecurityAnsValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuSecurityAnswerLabel));
    private final By wuContactInfo = By.xpath(String.format("//b[contains(text(),'%s')]//following::div[2]", LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferContactInfoHeading));
    private final By wuName = By.xpath(String.format("//b[contains(text(),'%s')]//following::div[1]", LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferContactInfoHeading));
    private final By wuPhone = By.xpath(String.format("//b[contains(text(),'%s')]//following::div[3]", LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferContactInfoHeading));
    private final By reviewTermsAndConditions = By.xpath("//label[contains(@class,'regular')]//span[contains(@class,'fdc-body1')]");
    private final By reviewTCLink = By.xpath(String.format("//fdc-checkbox-refresh[@name='agreeTerms']//a[@href='%s']", LocaleWeb.WesternUnionMoneyTransfer.wuTCLink));
    private final By reviewPrivacyPolicyLink = By.xpath(String.format("//fdc-checkbox-refresh[@name='agreeTerms']//a[@href='%s']", LocaleWeb.WesternUnionMoneyTransfer.wuPrivacyLink));
    private final By reviewFraudLink = By.xpath("//fdc-info-bar//fdc-link");
    private final By reviewFraudMsg = By.xpath(String.format("//fdc-info-bar//div[contains(text(),'%s')]//following-sibling::span", LocaleWeb.WesternUnionMoneyTransfer.wuImportantInfo));
    private final By reviewEditBtn = By.id("intl-remit-send-money-confirmation-takeover-secondary-button");
    private final By reviewContinueBtn = By.id("intl-remit-send-money-confirmation-takeover-primary-button");
    private final By reviewCancelBtn = By.id("intl-remit-send-money-confirmation-takeover-bottom-link");
    private final By reviewTermsCheckbox = By.xpath("//fdc-checkbox-refresh//input[@name='agreeTerms']");

    //Step 3:
    private final By successMsg = By.xpath(String.format("//div[contains(@class,'fdc-body1')]//div[contains(text(),\"%s\")]",LocaleWeb.WesternUnionMoneyTransfer.wuSendSuccessMsg));
    private final By wuRecipientInfoValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientInfoLabel));
    private final By wuSuccessPrintLink = By.xpath("//app-send-money-final//fdc-print-button//fdc-link");
    private final By wuMTControlNumberValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuControlNumLabel));
    private final By wuConfirmationValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.wuConfirmationNumLabel));
    private final By wuDoneBtn = By.xpath("//fdc-button[@id='takeover-primary-button']//button");

    private List<Takeover> takeovers =
            List.of(new Takeover(By.xpath("//app-send-money-wu//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-send-money-wu//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-send-money-confiration//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-send-money-confiration//div[contains(@class,'inline-takeover')]"), 3));

    /**
     * Get all the necessary details from the API to be used in the execution
     * @throws Exception
     */
    @Override
    public void setupExecutionDataForWU() throws Exception {
        wuMoneyTransaction.setAcctList(BOS_InitSendMoneyTransfer.getAccountNamesFromAPI());
        wuMoneyTransaction.setAddress(BOS_InitSendMoneyTransfer.getAddress());
        wuMoneyTransaction.setPhone(BOS_InitSendMoneyTransfer.getPhoneDetails());
        wuMoneyTransaction.setName(BOS_InitSendMoneyTransfer.getNameInfo());
    }

    /**
     * Verify the content on Send Western Union Money Transfer Step 1
     * @throws Exception
     */
    @Override
    public void validateSendMoneyTransferStep1Content() throws Exception{
        Logger.logAction("Verifying the content of Send Western Union Money Transfer");
        String addressToValidate = wuMoneyTransaction.getAddress();
        String nameToValidate = wuMoneyTransaction.getName();
        String phoneToValidate = wuMoneyTransaction.getPhone();
        //Validating Page Title
        common.verifyTextByLocatorAndExpectedText(sendWUMTPageTitle,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFormTitle);
        //Validating Intro Message
        common.verifyTextByLocatorAndExpectedText(sendWUStep1IntroHeading,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferIntroHeading);
       WebElement introMsg = getElementChainedByAndTime(sendWUBodyBy, sendWUStep1IntroMsg,
                AutomationData.WAIT_TIME_3S);
        verifyElementAttributeTextAlphanumeric(introMsg,"innerText",LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferIntroMsg,true);
        //Validating Find Link Text
        common.verifyTextByLocatorAndExpectedText(sendWUStep1FindLinkTxt,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferWUFindLinkTxt);

        //Validating Contact Info (Name, Address and Phone #)
        common.verifyTextByLocatorAndExpectedText(sendWUStep1ContactLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferContactInfoHeading);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1FullName,nameToValidate);
        WebElement address = getElementChainedByAndTime(sendWUBodyBy, sendWUStep1Address,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(address,addressToValidate,true);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1PhoneNum,phoneToValidate);

        //Validating Address Heads Up Message
        common.verifyTextByLocatorAndExpectedText(sendWUStep1AddressHeadsUpHeader,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferAddressHeadsUpHeader);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1AddressHeadsUpBody,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferAddressHeadsUpMsg);

        //Validating Country Dropdown
        common.verifyTextByLocatorAndExpectedText(sendWUStep1CountryLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCountryLabel);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1CountryDefaultValue,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCountryDrpdownDefaultTxt);

        //Validating Promotion Code field and tooltip
        common.verifyTextByLocatorAndExpectedText(sendWUStep1PromotionCodeLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferPromotionCodeLabel);
        clickElement(sendWUStep1PromoCodeTooltipBtn);
        WebElement promoCodeTooltip = getElementChainedByAndTime(sendWUBodyBy, sendWUStep1PromoCodeTooltipBtn,
                AutomationData.WAIT_TIME_3S);
        verifyAriaLabel(promoCodeTooltip,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferPromotionCodeTooltip,true);

        //Validating Fee and Promo Code discount
        common.verifyTextByLocatorAndExpectedText(sendWUStep1FeeLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFeeLabel);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1PromoCodeDiscountLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferPromoCodeDiscountLabel);

        //Validating Total Amount, tooltip  and Information Headsup
        common.verifyTextByLocatorAndExpectedText(sendWUStep1TotalAmountLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferTotalAmountLabel);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1FromAccountLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFromAccountLabel);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1FromAccountDefaultValue,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFromAccountDefaultVal);
        clickElement(sendWUStep1TotalAmountTooltipBtn);
        WebElement totalAmountTooltip = getElementChainedByAndTime(sendWUBodyBy, sendWUStep1TotalAmountTooltipBtn,
                AutomationData.WAIT_TIME_3S);
        verifyAriaLabel(totalAmountTooltip,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferTotalAmountTooltip,true);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1InfoMsgHeader,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferInfoMsgHeader);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1InfoMsgBody,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferInfoMsgBody);

        //Validating Recipient Info and NotifyTooltip
        common.verifyTextByLocatorAndExpectedText(sendWUStep1RecipientInfoLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientInfoLabel);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1FirstNameLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFirstNameLabel);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1LastNameLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferLastNameLabel);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1NotifyCheckboxTxt,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientChkboxTxt);
        clickElement(sendWUStep1NotifyTooltipBtn);
        WebElement notifyTooltip = getElementChainedByAndTime(sendWUBodyBy, sendWUStep1NotifyTooltipBtn,
                AutomationData.WAIT_TIME_3S);
        verifyAriaLabel(notifyTooltip,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientNotifTooltip,true);

    }

    /**
     * Verify user is on Send Western Union Money Transfer Step 1
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnSendWUStep1() throws Exception {
        Logger.logAction("Verifying user is on Send Western Union Money Transfer");
        waitForAnElementPresenceToBeLocatedBy(sendWUStep1IntroHeading, AutomationData.WAIT_TIME_30S);
    }

    /**
     * User selects "Account" in Send Western Union Money Transfer form
     * @throws Exception
     */
    @Override
    public void selectAccountInSendWUForm() throws Exception {
        Logger.logAction("Selecting Account from the account dropdown");
        List<String> acctListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFromAccountDefaultVal).stream(),
                                wuMoneyTransaction.getAcctList().stream())
                        .collect(Collectors.toList());
        String acctList = acctListDrop.get(1);
        Logger.logComment(String.format("Account to be selected is '%s'",acctList));
        selectDropdownByIndex(sendWUStep1AccountFDCSelectDropDownBy,1, true);
        String accountSelected = common.getSelectedDropDownValue(new ByChained(sendWUBodyBy, sendWUStep1AccountFDCSelectBy, sendWUStep1AccountFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        wuMoneyTransaction.setAccountSelected(accountSelected);
    }


    /**
     * Select countryToBeSelected from Country dropdown
     * @param countryToBeSelected
     * @throws Exception
     */
    @Override
    public void selectCountryFromDropdownInSendWUForm(String countryToBeSelected) throws Exception {
        Logger.logAction("Selecting the Country from the dropdown");
        wuMoneyTransaction.resetWUForm();
        if(LocaleWeb.isFrench()){
            wuMoneyTransaction.setCountrySelected(BOS_InitSendMoneyTransfer.getCountryNameInFrench(countryToBeSelected));
        } else {
            wuMoneyTransaction.setCountrySelected(countryToBeSelected);
        }
        countryIndex = BOS_InitSendMoneyTransfer.getCountryIndexBasedOnName(countryToBeSelected);
        scrollToElement(sendWUStep1CountryFDCSelectDropDownBy);
        selectDropdownByIndex(sendWUStep1CountryFDCSelectDropDownBy,countryIndex+1,true);
    }

    /**
     * Verify the restriction message displayed when a country is selected.
     * @throws Exception
     */
    @Override
    public void verifyRestrictionMessage() throws Exception {
        Logger.logAction("Verifying Restriction message displayed");
        restrictionMessage = BOS_GetCountryInfo.getRestrictionInfo();
        waitForAnElementPresenceToBeLocatedBy(sendWUStep1RestrictionLabel,AutomationData.WAIT_TIME_30S);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1RestrictionLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRestrictionHeader);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1RestrictionBody,restrictionMessage);
    }

    /**
     * Select Province from the dropdown
     * @throws Exception
     */
    public void selectProvinceInSendWUForm() throws Exception {
        Logger.logAction("Selecting Province from the Province dropdown");
        wuMoneyTransaction.setProvinceList(BOS_GetCountryInfo.getProvinceNamesFromAPI());
        common.verifyTextByLocatorAndExpectedText(sendWUStep1ProvinceDefaultValue,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferProvinceDrpdownDefaultTxt);
        List<String> acctListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferProvinceDrpdownDefaultTxt).stream(),
                                wuMoneyTransaction.getProvinceList().stream())
                        .collect(Collectors.toList());
        String acctList = acctListDrop.get(1);
        Logger.logComment(String.format("Province to be selected is '%s'",acctList));
        scrollToElement(sendWUStep1ProvinceFDCSelectDropDownBy);
        common.selectMenuAndClickOnOption(new ByChained(sendWUBodyBy,sendWUStep1ProvinceFDCSelectBy, sendWUStep1ProvinceFDCSelectDropDownBy), 1,
                acctList, AutomationData.WAIT_TIME_3S);
        String provinceSelected = common.getSelectedDropDownValue(new ByChained(sendWUBodyBy, sendWUStep1ProvinceFDCSelectBy, sendWUStep1ProvinceFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        wuMoneyTransaction.setProvinceSelected(provinceSelected);
    }

    /**
     * Select City from the dropdown
     * @throws Exception
     */
    public void selectCityInSendWUForm() throws Exception {
        Logger.logAction("Selecting City from the city dropdown");
        wuMoneyTransaction.setCityList(BOS_GetDestinationCities.getCityNamesFromAPI(String.valueOf(countryIndex),"0"));
        common.verifyTextByLocatorAndExpectedText(sendWUStep1CityDefaultValue, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCityDrpdownDefaultTxt);
        List<String> cityListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCityDrpdownDefaultTxt).stream(),
                                wuMoneyTransaction.getCityList().stream())
                        .collect(Collectors.toList());
        String cityName = cityListDrop.get(1);
        Logger.logComment(String.format("City to be selected is '%s'",cityName));
        common.selectMenuAndClickOnOption(new ByChained(sendWUBodyBy,sendWUStep1CityFDCSelectBy, sendWUStep1CityFDCSelectDropDownBy), 1,
                cityName, AutomationData.WAIT_TIME_3S);
        String citySelected = common.getSelectedDropDownValue(new ByChained(sendWUBodyBy, sendWUStep1CityFDCSelectBy, sendWUStep1CityFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        wuMoneyTransaction.setCitySelected(citySelected);
    }

    /**
     * Select Province and City on Send Western Union Money Transfer
     * @throws Exception
     */
    @Override
    public void selectProvinceAndCityOnSendWU() throws Exception {
        if(!BOS_GetCountryInfo.getProvinceNamesFromAPI().isEmpty()) {
            waitForAnElementPresenceToBeLocatedBy(sendWUStep1ProvinceFDCSelectBy,AutomationData.WAIT_TIME_60S);
            if (isElementExistsOnScreenBy(sendWUStep1ProvinceFDCSelectBy, AutomationData.WAIT_TIME_3S)) {
                Logger.logComment("Selecting Province from the dropdown");
                selectProvinceInSendWUForm();
                if (!BOS_GetDestinationCities.getCityNamesFromAPI(String.valueOf(countryIndex),"0").isEmpty()) {
                    waitForAnElementPresenceToBeLocatedBy(sendWUStep1CityFDCSelectBy,AutomationData.WAIT_TIME_60S);
                    if (isElementExistsOnScreenBy(sendWUStep1CityFDCSelectBy, AutomationData.WAIT_TIME_3S)) {
                        Logger.logComment("Selecting City from the dropdown");
                        selectCityInSendWUForm();
                    }
                    else {
                        Assert.fail("City dropdown expected but not displayed");
                    }
                }
            }
            else {
                Assert.fail("Province dropdown expected but not displayed");
            }
        }
        else {
            Logger.logComment("No Province/State to display for the selected Country");
        }
    }


    /**
     * Select Currency from the dropdown
     * @throws Exception
     */
    @Override
    public void selectCurrencyInSendWUForm() throws Exception {
        Logger.logAction("Selecting Currency from the Currency dropdown");
        waitForElementToLoadBy(sendWUStep1CurrencyLabel, AutomationData.WAIT_TIME_30S);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1CurrencyLabel,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCurrencyLabel);
        wuMoneyTransaction.setCurrencyList(BOS_GetCountryInfo.getCurrencyDetails());
        common.verifyTextByLocatorAndExpectedText(sendWUStep1CurrencyDefaultValue,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCurrencyDefaultVal);
        List<String> currencyListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferCurrencyDefaultVal).stream(),
                                wuMoneyTransaction.getCurrencyList().stream())
                        .collect(Collectors.toList());
        String currencyToBeSelected = currencyListDrop.get(1);
        Logger.logComment(String.format("Currency to be selected is '%s'",currencyToBeSelected));
        common.selectMenuAndClickOnOption(new ByChained(sendWUBodyBy,sendWUStep1CurrencyFDCSelectBy, sendWUStep1CurrencyFDCSelectDropDownBy), 1,
                currencyToBeSelected, AutomationData.WAIT_TIME_3S);
        String currencySelected = common.getSelectedDropDownValue(new ByChained(sendWUBodyBy, sendWUStep1CurrencyFDCSelectBy, sendWUStep1CurrencyFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        wuMoneyTransaction.setCurrencySelected(currencySelected);
    }

    /**
     * Get the currency code based on the Currency selected.
     * @throws Exception
     */
    @Override
    public void getCurrencyCodeForSelectedCurrency() throws Exception {
        List<Map> currencyListFromAPI = BOS_GetCountryInfo.getCurrencyList();
        for(Map code : currencyListFromAPI)
        {
            String currencyName =((String)code.get("currencyName"));
            if(currencyName.equalsIgnoreCase(wuMoneyTransaction.getCurrencySelected())){
                wuMoneyTransaction.setDestinationCurrency((String)code.get("currencyCode"));
                break;
            }
        }
    }

    /**
     * Verifying the content after Currency is selected from the dropdown
     * @throws Exception
     */
    @Override
    public void verifyCurrencySelectionContent() throws Exception {
        String expectedRate;
        Logger.logAction("Verifying content when the currency is selected from the dropdown");
        common.verifyTextByLocatorAndExpectedText(sendWUTransferMessage, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferTransactionMsg);
        common.verifyTextByLocatorAndExpectedText(sendWUSendingCurrencyToggleBtn, LocaleWeb.WesternUnionMoneyTransfer.sendingCurrency);
        common.verifyTextByLocatorAndExpectedText(sendWUReceivingCurrencyToggleBtn, wuMoneyTransaction.getDestinationCurrencyCode());
        common.verifyTextByLocatorAndExpectedText(sendWUYourSendingLabel, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSendingLabel);
        common.verifyTextByLocatorAndExpectedText(sendWUTheyAreReceivingLabel, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferReceivingLabel);
        common.verifyTextByLocatorAndExpectedText(sendWUSendingCurrency, LocaleWeb.WesternUnionMoneyTransfer.sendingCurrency);
        common.verifyTextByLocatorAndExpectedText(sendWUReceivingCurrency, wuMoneyTransaction.getDestinationCurrencyCode());
        common.verifyTextByLocatorAndExpectedText(sendWUExchangeLabel, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferExchangeLabel);
        WebElement exchangeRateDefaultTxt = getElementChainedByAndTime(sendWUBodyBy, sendWUExchangeRate,
                AutomationData.WAIT_TIME_3S);
        if(LocaleWeb.isFrench())
        {
            expectedRate = String.format("1 CA = -- -- %s",wuMoneyTransaction.getDestinationCurrencyCode());
        }
        else {
            expectedRate = String.format("1 %s= -- -- %s",LocaleWeb.WesternUnionMoneyTransfer.sendingCurrency,wuMoneyTransaction.getDestinationCurrencyCode());
        }
        verifyElementAttributeTextAlphanumeric(exchangeRateDefaultTxt, "innerText", expectedRate,true);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUExchangeBtn, AutomationData.WAIT_TIME_3S));
    }

    /**
     * Enter "Amount" in You're Sending Input field
     * @param amount
     * @throws Exception
     */
    @Override
    public void enterAmountInSenderCurrencyInput(String amount) throws Exception {
        Logger.logAction(String.format("Entering '%s' amount in the CAD input field",amount));
        scrollToElement(sendWUYourSendingInput);
        clearAndSendKeysToCurrencyInput(sendWUYourSendingInput, amount, true);
    }

    /**
     * Enter "Amount" in They're Receiving Input field
     * @param amount
     * @throws Exception
     */
    @Override
    public void enterAmountInDestinationCurrencyInput(String amount) throws Exception {
        Logger.logAction(String.format("Entering '%s' amount in the destination input field",amount));
        clearAndSendKeysToCurrencyInput(sendWUTheyAreReceivingInput, amount, true);
    }

    /**
     * Enter promo code in Promotion Code Input field
     * @param promoCode
     * @throws Exception
     */
    @Override
    public void enterPromoCode(String promoCode) throws Exception {
        Logger.logAction(String.format("Entering '%s' amount in the Promotion Code input field",promoCode));
        clearTextBox(sendWUStep1PromotionCodeInput, findElementBy(sendWUStep1PromotionCodeInput).getAttribute("value").length(), true);
        clearAndSendKeysToTextBox(sendWUStep1PromotionCodeInput, promoCode,15);
        wuMoneyTransaction.setPromoCode(promoCode);
    }

    /**
     * Calculate the exchange based on the country, province, city, promo code amd amount.
     * @param amount
     * @param source
     * @throws Exception
     */
    @Override
    public void getExchangeDetails(String amount, String source) throws Exception {
        Logger.logAction("Entering amount and calculating Exchange Rate");
        Map<String,String> exchangeDetails;
        Double exchangeRate ;
        switch (source){
            case "Sender":
                Logger.logAction(String.format("Entering amount '%s' in You're sending field",amount));
                enterAmountInSenderCurrencyInput(amount);
                clickElement(sendWUExchangeBtn);
                BOS_GetRemittanceQuotation.bosGetRemittanceQuotation(Integer.toString(countryIndex), amount,null, wuMoneyTransaction.getCitySelected(), wuMoneyTransaction.getDestinationCurrencyCode(), wuMoneyTransaction.getProvinceSelected(), wuMoneyTransaction.getPromoCode());
                exchangeDetails=  BOS_GetRemittanceQuotation.getQuotationDetails();
                    wuMoneyTransaction.setCanadianAmt(exchangeDetails.get(BOS_Base.Key.canadianAmount));
                    wuMoneyTransaction.setDestinationAmt(exchangeDetails.get(BOS_Base.Key.destinationAmount));
                    exchangeRate = Double.parseDouble(exchangeDetails.get(BOS_Base.Key.exchangeRate));
                    wuMoneyTransaction.setExchangeRate(common.currencyFormatterFixedDecimalDigits(BigDecimal.valueOf(exchangeRate), Locale.CANADA,2).replace("$",""));
                    wuMoneyTransaction.setDiscountAmt(exchangeDetails.get(BOS_Base.Key.couponDiscountAmount));
                    wuMoneyTransaction.setOriginalFeeAmount(exchangeDetails.get(BOS_Base.Key.originalFeeAmount));
                    wuMoneyTransaction.setTotalAmount(exchangeDetails.get(BOS_Base.Key.totalAmount));
                    wuMoneyTransaction.setPromoCodeMsg(exchangeDetails.get(BOS_Base.Key.promoCodeMsg));
                break;
            case "Destination" :
                Logger.logAction(String.format("Entering amount '%s' in They're receiving field",amount));
                clickElement(sendWUReceivingCurrencyToggleBtn);
                enterAmountInDestinationCurrencyInput(amount);
                clickElement(sendWUExchangeBtn);
                BOS_GetRemittanceQuotation.bosGetRemittanceQuotation(Integer.toString(countryIndex),null, amount, wuMoneyTransaction.getCitySelected(), wuMoneyTransaction.getDestinationCurrencyCode(), wuMoneyTransaction.getProvinceSelected(), wuMoneyTransaction.getPromoCode());
                exchangeDetails=  BOS_GetRemittanceQuotation.getQuotationDetails();
                    wuMoneyTransaction.setCanadianAmt(exchangeDetails.get(BOS_Base.Key.canadianAmount));
                    wuMoneyTransaction.setDestinationAmt(exchangeDetails.get(BOS_Base.Key.destinationAmount));
                     exchangeRate = Double.parseDouble(exchangeDetails.get(BOS_Base.Key.exchangeRate));
                    wuMoneyTransaction.setExchangeRate(common.currencyFormatterFixedDecimalDigits(BigDecimal.valueOf(exchangeRate), Locale.CANADA,2).replace("$",""));
                    wuMoneyTransaction.setDiscountAmt(exchangeDetails.get(BOS_Base.Key.couponDiscountAmount));
                    wuMoneyTransaction.setOriginalFeeAmount(exchangeDetails.get(BOS_Base.Key.originalFeeAmount));
                    wuMoneyTransaction.setTotalAmount(exchangeDetails.get(BOS_Base.Key.totalAmount));
                    wuMoneyTransaction.setPromoCodeMsg(exchangeDetails.get(BOS_Base.Key.promoCodeMsg));
                    break;
            default: Assert.fail(String.format("Selection made '%s' for Source - is NOT a supported option", source));
        }

    }

    /**
     * Verify the Calculated Exchange Details is displayed correctly.
     * @param amount
     * @param source
     * @throws Exception
     */
    @Override
    public void verifyExchangeCTAFunctionality(String amount, String source) throws Exception {
        Logger.logAction("Verifying the calculated exchange details are displayed");
        getExchangeDetails(amount,source);
        switch (source)
        {
            case "Sender":if(LocaleWeb.isFrench()) {
                            common.verifyTextByLocatorAndExpectedText(sendWUReceivingAmountCalculated,wuMoneyTransaction.getDestinationAmt().replace(".",","));
                            common.verifyTextByLocatorAndExpectedText(sendWUCalculatedExchangeRate, wuMoneyTransaction.getExchangeRate().replace(".",","));
                            common.verifyTextByLocatorAndExpectedText(sendWUStep1FeeCalcluated,wuMoneyTransaction.getOriginalFeeAmount().replace(".",","));
                            common.verifyTextByLocatorAndExpectedText(sendWUStep1TotalAmountCalulated,wuMoneyTransaction.getTotalAmount().replace(".",","));
                            common.verifyTextByLocatorAndExpectedText(sendWUStep1PromoCodeDiscountCalculated,wuMoneyTransaction.getDiscountAmt().replace(".",","));
                            } else {
                                common.verifyTextByLocatorAndExpectedText(sendWUReceivingAmountCalculated, wuMoneyTransaction.getDestinationAmt());
                                common.verifyTextByLocatorAndExpectedText(sendWUCalculatedExchangeRate, wuMoneyTransaction.getExchangeRate());
                                common.verifyTextByLocatorAndExpectedText(sendWUStep1FeeCalcluated,wuMoneyTransaction.getOriginalFeeAmount());
                                common.verifyTextByLocatorAndExpectedText(sendWUStep1TotalAmountCalulated,wuMoneyTransaction.getTotalAmount());
                                common.verifyTextByLocatorAndExpectedText(sendWUStep1PromoCodeDiscountCalculated,wuMoneyTransaction.getDiscountAmt());
                            }
                            break;
            case "Destination": if(LocaleWeb.isFrench()) {
                                    common.verifyTextByLocatorAndExpectedText(sendWUSendingAmountCalculated, wuMoneyTransaction.getCanadianAmt().replace(".",","));
                                    common.verifyTextByLocatorAndExpectedText(sendWUCalculatedExchangeRate, wuMoneyTransaction.getExchangeRate().replace(".",","));
                                    common.verifyTextByLocatorAndExpectedText(sendWUStep1FeeCalcluated,wuMoneyTransaction.getOriginalFeeAmount().replace(".",","));
                                    common.verifyTextByLocatorAndExpectedText(sendWUStep1TotalAmountCalulated,wuMoneyTransaction.getTotalAmount().replace(".",","));
                                    common.verifyTextByLocatorAndExpectedText(sendWUStep1PromoCodeDiscountCalculated,wuMoneyTransaction.getDiscountAmt().replace(".",","));
                                } else {
                                    common.verifyTextByLocatorAndExpectedText(sendWUSendingAmountCalculated, wuMoneyTransaction.getCanadianAmt());
                                    common.verifyTextByLocatorAndExpectedText(sendWUCalculatedExchangeRate, wuMoneyTransaction.getExchangeRate());
                                    common.verifyTextByLocatorAndExpectedText(sendWUStep1FeeCalcluated,wuMoneyTransaction.getOriginalFeeAmount());
                                    common.verifyTextByLocatorAndExpectedText(sendWUStep1TotalAmountCalulated,wuMoneyTransaction.getTotalAmount());
                                    common.verifyTextByLocatorAndExpectedText(sendWUStep1PromoCodeDiscountCalculated,wuMoneyTransaction.getDiscountAmt());
                                }
                break;
            default: Assert.fail(String.format("Selection made '%s' for Source - is NOT a supported option", source));
        }
        common.verifyTextByLocatorAndExpectedText(sendWUStep1PromoCodeMsg,wuMoneyTransaction.getPromoCodeMsg());
    }

    /**
     * Verify the Promotion code details are displayed correctly.
     * @param amount
     * @param source
     * @throws Exception
     */
    @Override
    public void verifyPromoCode(String amount, String source) throws Exception {
        Logger.logAction("Verifying the Promo Code display");
        getExchangeDetails(amount,source);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1PromoCodeDiscountCalculated, wuMoneyTransaction.getDiscountAmt());
        common.verifyTextByLocatorAndExpectedText(sendWUStep1PromoCodeMsg, wuMoneyTransaction.getPromoCodeMsg());
    }

    /**
     * Enter FirstName in the Recipient's First Name field
     * @param firstName
     * @throws Exception
     */
    @Override
    public void enterRecipientFirstNameWU(String firstName) throws Exception {
        Logger.logAction(String.format("Entering '%s' to the First Name field",firstName));
        wuMoneyTransaction.setRecipientFirstName(firstName);
        clearAndSendKeysToTextBox(sendWUStep1FirstNameInput, firstName, 20);
    }

    /**
     * Enter LastName in the Recipient's Last Name field
     * @param lastName
     * @throws Exception
     */
    @Override
    public void enterRecipientLastNameWU(String lastName) throws Exception {
        Logger.logAction(String.format("Entering '%s' to the Last Name field",lastName));
        wuMoneyTransaction.setRecipientLastName(lastName);
        clearAndSendKeysToTextBox(sendWUStep1LastNameInput, lastName, 20);
    }

    /**
     * Enter Email address in the Recipient's Email field
     * @param email
     * @throws Exception
     */
    @Override
    public void enterRecipientEmailWU(String email) throws Exception {
        Logger.logAction(String.format("Entering '%s' to the Email field",email));
        wuMoneyTransaction.setRecipientEmail(email);
        clearAndSendKeysToTextBox(sendWUStep1EmailInput, email, 30);
    }

    /**
     * Click on "Send your recipient a notification email? checkbox" checkbox
     * @throws Exception
     */
    @Override
    public void clickNotifyCheckbox() throws Exception {
        Logger.logAction("Clicking on - Send your recipient a notification email? checkbox");
        scrollToElement(sendWUStep1NotifyCheckbox);
        clickElementBy(sendWUStep1NotifyCheckbox, AutomationData.WAIT_TIME_3S);
    }

    /**
     * Verify Security Info section
     * @throws Exception
     */
    @Override
    public void verifySecurityQuestionSection() throws Exception {
        Logger.logAction("Verifying the display of Security Question Section based on the security question type");
        if(BOS_GetCountryInfo.getSecurityQuestionType().equalsIgnoreCase("Y") || BOS_GetCountryInfo.getSecurityQuestionType().equalsIgnoreCase("N")){
            common.verifyTextByLocatorAndExpectedText(sendWUStep1SecurityHeader, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSecurityInfoHeader);
            common.verifyTextByLocatorAndExpectedText(sendWUStep1SecurityQuestionLabel, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSecurityQuestionLabel);
            clickElement(sendWUStep1SecurityQuestionTooltip);
            WebElement securityQuesTooltip = getElementChainedByAndTime(sendWUBodyBy, sendWUStep1SecurityQuestionTooltip,
                    AutomationData.WAIT_TIME_3S);
            verifyAriaLabel(securityQuesTooltip,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSecurityQuesTooltip,true);
            common.verifyTextByLocatorAndExpectedText(sendWUStep1SecurityAnswerLabel, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSecurityAnswerLabel);
            clickElement(sendWUStep1SecurityAnswerTooltip);
            WebElement securityAnsTooltip = getElementChainedByAndTime(sendWUBodyBy, sendWUStep1SecurityAnswerTooltip,
                    AutomationData.WAIT_TIME_3S);
            verifyAriaLabel(securityAnsTooltip, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSecurityAnsTooltip, true);
            common.verifyTextByLocatorAndExpectedText(sendWUStep1SecurityAnswerReEnterLabel, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSecurityAnswerReenterdLabel);
        } else if (BOS_GetCountryInfo.getSecurityQuestionType().equalsIgnoreCase("P")) {
            Assert.assertFalse(isElementExistsOnScreenBy(sendWUStep1SecurityHeader, AutomationData.WAIT_TIME_10S));
        }
    }

    /**
     * Enter Security question in the "Security Question" field
     * @param question
     * @throws Exception
     */
    @Override
    public void enterSecurityQuestionWU(String question) throws Exception {
        Logger.logAction(String.format("Entering '%s' to the Security Question field",question));
        wuMoneyTransaction.setSecurityQuestion(question);
        clearAndSendKeysToTextBox(sendWUStep1SecurityQuestionInput, question, 20);
    }

    /**
     * Enter Security answer in the "Security Answer" field
     * @param answer
     * @throws Exception
     */
    @Override
    public void enterSecurityAnswerWU(String answer) throws Exception {
        Logger.logAction(String.format("Entering '%s' to the Security Answer field",answer));
        wuMoneyTransaction.setSecurityAnswer(answer);
        clearAndSendKeysToTextBox(sendWUStep1SecurityAnswerInput, answer, 30);
    }

    /**
     * Re-enter the Security Answer in the "Reenter Security Answer" field
     * @param securityAnswer
     * @throws Exception
     */
    @Override
    public void enterSecurityAnswerReEnteredWU(String securityAnswer) throws Exception {
        Logger.logAction(String.format("Entering '%s' to the Security Answer ReEntered  field",securityAnswer));
        clearAndSendKeysToTextBox(sendWUStep1SecurityAnswerReEnterInput, securityAnswer, 30);
    }

    /**
     * Verify the Exchange Rate Information text based on the flag in the API
     * @throws Exception
     */
    @Override
    public void verifyExchangeRateInformation() throws Exception {
        Logger.logAction("Verifying the exchange rate information based on the Country selected");
        if(BOS_GetCountryInfo.getFloatingExchangeRateIndicator()){
            common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.floatingRateInfo);
        }else {
            common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.fixedRateInfo);
        }
    }

    /**
     * Click on Continue Button on Send WU form
     * @throws Exception
     */
    @Override
    public void clickOnSendWUContinueBtn() throws Exception {
        Logger.logAction("Clicking on Continue button on Send Western Union Money Transfer");
        clickElementBy(continueBtn, AutomationData.WAIT_TIME_20S);
    }

    /**
     * Click on Cancel Button on Send WU form
     * @throws Exception
     */
    @Override
    public void clickOnSendWUCancelBtn() throws Exception {
        Logger.logAction("Clicking on Cancel button on Send Western Union Money Transfer");
        clickElementBy(cancelBtn, AutomationData.WAIT_TIME_20S);
    }

    /**
     * Verify all the dropdown errors on Send WU form
     * @throws Exception
     */
    @Override
    public void verifyDropdownErrorsOnWUForm() throws Exception {
        Logger.logAction("Verifying all the inline and top notification error messages when the dropdown values are not selected");
        Logger.logComment("Verifying Country Inline Error and top notification error");
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_30S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingCountry, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingCountry);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1CountryMissingErr, LocaleWeb.WesternUnionMoneyTransfer.countrySelectionMissingErr);
        selectCountryFromDropdownInSendWUForm(countryWithProvinceAndCityFields);
        waitForAnElementPresenceToBeLocatedBy(sendWUStep1ProvinceDefaultValue, AutomationData.WAIT_TIME_60S);
        clickOnSendWUContinueBtn();

        Logger.logComment("Verifying Province Inline Error and top notification error");
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_5S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingProvince, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingProvince);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1ProvinceMissingErr, LocaleWeb.WesternUnionMoneyTransfer.provinceSelectionMissingErr);
        BOS_GetCountryInfo.bosGetCountryInfo(countryWithProvinceAndCityFields);
        selectProvinceInSendWUForm();

        Logger.logComment("Verifying City Inline Error and top notification error");
        clickOnSendWUContinueBtn();
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_3S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingCity, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingCity);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1CityMissingErr, LocaleWeb.WesternUnionMoneyTransfer.citySelectionMissingErr);

        Logger.logComment("Verifying Currency Inline Error and top notification error");
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingCurrency, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingCurrency);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1CurrencyMissingErr, LocaleWeb.WesternUnionMoneyTransfer.currencySelectionMissingErr);

        Logger.logComment("Verifying Account Inline Error and top notification error");
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingAccount, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingAccount);
        common.verifyTextByLocatorAndExpectedText(sendWUStep1AccountMissingErr, LocaleWeb.WesternUnionMoneyTransfer.accountSelectionMissingErr);
    }

    /**
     * Verifying Cancel banner content on Step x of Send Western Union Money Transfer
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyCancelBannerWUStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Verifying the content of Cancel Banner Warning %s of Send Western Union Money Transfer",currentStep));
        takeovers.get(currentStep).verifyConfirmCancellationHeader(
                GlobalsWeb.takeoverConfirmCancellationHeaderBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeovers.get(currentStep).verifyConfirmCancellationInstructions(
                GlobalsWeb.takeoverConfirmCancellationInstructionsBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeovers.get(currentStep).verifyConfirmCancellationLeaveButton(
                GlobalsWeb.takeoverConfirmCancellationLeaveButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeovers.get(currentStep).verifyConfirmCancellationStayButton(
                GlobalsWeb.takeoverConfirmCancellationStayButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    /**
     * Click "Leave" CTA of Cancel Banner on Step x of Send Western Union Money Transfer
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnLeaveButtonWUStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Leave button on Step %s of Send Western Union Money Transfer",currentStep));
        takeovers.get(currentStep).clickOnLeaveButton();
    }

    /**
     * Click "Stay" CTA of Cancel Banner on Step x of Send Western Union Money Transfer
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnStayButtonWUStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Stay button on Step %s of Send Western Union Money Transfer",currentStep));
        takeovers.get(currentStep).clickOnStayButton();
    }

    /**
     * Verify user is on Send Western Union Money Transfer Step 2
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnSendWUStep2() throws Exception {
        Logger.logAction("Verifying user is on Send Western Union Money Transfer Step 2");
        waitForAnElementPresenceToBeLocatedBy(step2YourSendingLabel, AutomationData.WAIT_TIME_30S);
    }

    /**
     * Verify the details on Send WU Review Page
     * @throws Exception
     */
    @Override
    public void verifySendWUReviewPage() throws Exception {
        Logger.logAction("Verifying Send Western Union Money Transfer Review Page");
        BOS_GetPrepareSendRemittance.bosGetPrepareSendRemittance(wuMoneyTransaction.getWUReviewObject());
        acctToDisplay = BOS_GetPrepareSendRemittance.getAccountNumberDisplayed();

        Logger.logComment("Verifying the Page Title and Introduction Message");
        waitForElementToLoadBy(reviewRecipientName, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFormTitle);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuReviewPageHeading);
        verifyInnerText(reviewPageIntroXpath, LocaleWeb.WesternUnionMoneyTransfer.wuReviewPageIntro);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferSendingLabel);

        Logger.logComment("Verifying Recipient Name and Email");
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientInfoLabel);
        wuMoneyTransaction.setRecipientName(String.format("%s %s",wuMoneyTransaction.getRecipientFirstName(),wuMoneyTransaction.getRecipientLastName()));
        Assert.assertTrue(findElementBy(reviewRecipientName).getText().contains(wuMoneyTransaction.getRecipientName()),String.format("Expected Recipient Name '%s' not displayed",wuMoneyTransaction.getRecipientName()));
        Logger.logComment(String.format("Email is '%s'", wuMoneyTransaction.getRecipientEmail()));
        if(wuMoneyTransaction.getRecipientEmail() != null)
        {
            Assert.assertTrue(findElementBy(reviewRecipientEmail).getText().contains(wuMoneyTransaction.getRecipientEmail()),String.format("Expected Recipient Email '%s' not displayed",wuMoneyTransaction.getRecipientEmail()));
        }
        else {
            Logger.logComment("Email was not entered on Step1");
        }

        Logger.logComment("Verifying all the transaction details");
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuTransferInfoLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuCountryLabel);
        common.verifyTextByLocatorAndExpectedText(wuDestinationCountryValue, wuMoneyTransaction.getCountrySelected());
        common.verifyTextByLocatorAndExpectedText(wuRestrictionsHeading, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRestrictionHeader);
        common.verifyTextByLocatorAndExpectedText(wuRestrictionsBody, restrictionMessage);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuCanadianAmountLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuExchangeRateLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFeeLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferTotalAmountLabel);

        if(LocaleWeb.isFrench()){
            String canadianAmt = wuMoneyTransaction.getCanadianAmt().replace(".",",");
            Assert.assertTrue(findElementBy(reviewYouAreSendingAmt).getText().contains(canadianAmt), String.format("Expected Canadian amount '%s' not displayed", canadianAmt));
            Assert.assertTrue(findElementBy(wuCADAmtValue).getText().contains(canadianAmt), String.format("Expected Canadian amount '%s' not displayed", canadianAmt ));
            String foreignCurrencyAmt = String.format("%s %s", wuMoneyTransaction.getDestinationAmt().replace(".",","),wuMoneyTransaction.getDestinationCurrencyCode().replace(".",","));
            Assert.assertTrue(findElementBy(wuForeignCurrAmtValue).getText().contains(foreignCurrencyAmt), String.format("Expected Foreign amount '%s' not displayed", foreignCurrencyAmt));
            String fee = wuMoneyTransaction.getOriginalFeeAmount().replace(".",",");
            Assert.assertTrue(findElementBy(wuFeeValue).getText().contains(fee),String.format("Expected Fee '%s' not displayed", fee));
            String totalAmt = wuMoneyTransaction.getTotalAmount().replace(".",",");
            Assert.assertTrue(findElementBy(wuTotalAmountValue).getText().contains(totalAmt),String.format("Expected Total Amount '%s' not displayed", totalAmt));
            Assert.assertTrue(findElementBy(wuExchangeValue).getText().contains(wuMoneyTransaction.getExchangeRate().replace(".",",")),String.format("Expected Exchange Rate '%s' not displayed", wuMoneyTransaction.getExchangeRate().replace(".",",")));
        }else {
            Assert.assertTrue(findElementBy(reviewYouAreSendingAmt).getText().contains(wuMoneyTransaction.getCanadianAmt()), String.format("Expected Canadian amount '%s' not displayed", wuMoneyTransaction.getCanadianAmt()));
            Assert.assertTrue(findElementBy(wuCADAmtValue).getText().contains(wuMoneyTransaction.getCanadianAmt()), String.format("Expected Canadian amount '%s' not displayed", wuMoneyTransaction.getCanadianAmt()));
            String foreignCurrencyAmt = String.format("%s %s", wuMoneyTransaction.getDestinationAmt(), wuMoneyTransaction.getDestinationCurrencyCode());
            Assert.assertTrue(findElementBy(wuForeignCurrAmtValue).getText().contains(foreignCurrencyAmt), String.format("Expected Foreign amount '%s' not displayed", foreignCurrencyAmt));
            Assert.assertTrue(findElementBy(wuFeeValue).getText().contains(wuMoneyTransaction.getOriginalFeeAmount()), String.format("Expected Fee '%s' not displayed", wuMoneyTransaction.getOriginalFeeAmount()));
            Assert.assertTrue(findElementBy(wuTotalAmountValue).getText().contains(wuMoneyTransaction.getTotalAmount()), String.format("Expected Total Amount '%s' not displayed", wuMoneyTransaction.getTotalAmount()));
            Assert.assertTrue(findElementBy(wuExchangeValue).getText().contains(wuMoneyTransaction.getExchangeRate()),String.format("Expected Exchange Rate '%s' not displayed", wuMoneyTransaction.getExchangeRate()));
        }
        Logger.logComment("Verifying Promotion Code Info if present");
        if(wuMoneyTransaction.getPromoCode() !=null){
            common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferPromotionCodeLabel);
            common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuPromotionCodeDiscountLabel);
            if(LocaleWeb.isFrench()) {
                Assert.assertTrue(findElementBy(wuPromoCodeValue).getText().contains(wuMoneyTransaction.getPromoCode().replace(".",",")), String.format("Expected Promo Code '%s' not displayed", wuMoneyTransaction.getPromoCode()));
                Assert.assertTrue(findElementBy(wuPromoCodeDiscountValue).getText().contains(wuMoneyTransaction.getDiscountAmt().replace(".",",")), String.format("Expected Promo Discount '%s' not displayed", wuMoneyTransaction.getDiscountAmt()));
            } else {
                Assert.assertTrue(findElementBy(wuPromoCodeValue).getText().contains(wuMoneyTransaction.getPromoCode()), String.format("Expected Promo Code '%s' not displayed", wuMoneyTransaction.getPromoCode()));
                Assert.assertTrue(findElementBy(wuPromoCodeDiscountValue).getText().contains(wuMoneyTransaction.getDiscountAmt()), String.format("Expected Promo Discount '%s' not displayed", wuMoneyTransaction.getDiscountAmt()));
            }

        }
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuAcctToDebitLabel);
        Logger.logComment("Account Number displayed is: "+ acctToDisplay);
        Assert.assertTrue(findElementBy(wuAcctToDebitValue).getText().contains(acctToDisplay), String.format("Actual Account number '%s' and Expected Account '%s' does not match", findElementBy(wuAcctToDebitValue).getText(), acctToDisplay));

        Logger.logComment("Verifying Sender Info");
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferContactInfoHeading);
        common.verifyTextByLocatorAndExpectedText(wuName, wuMoneyTransaction.getName());
        WebElement address = getElementChainedByAndTime(sendWUBodyBy, wuContactInfo,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(address, wuMoneyTransaction.getAddress(), true);
        common.verifyTextByLocatorAndExpectedText(wuPhone, wuMoneyTransaction.getPhone());

        Logger.logComment("Verifying Security Info if present");
        if(isElementExistsOnScreenBy(wuSecurityQuestionValue)) {
            common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuSecurityQuestionLabel);
            common.verifyTextByLocatorAndExpectedText(wuSecurityQuestionValue, AutomationData.secQuestion.replace("?",""));
            common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuSecurityAnswerLabel);
            common.verifyTextByLocatorAndExpectedText(wuSecurityAnsValue, AutomationData.enterSecurityAnswer);
        } else {
            Logger.logComment("Country not eligible to display Security Info");
        }

        Logger.logComment("Verifying Commission Info ");
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferInfoMsgHeader);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuReviewCommissionMsg);
        Logger.logComment("Verifying Terms and conditons");
        clickElement(reviewTCLink);
        verifyLinkOnNewWindow(LocaleWeb.WesternUnionMoneyTransfer.wuTCLink);
        clickElement(reviewPrivacyPolicyLink);
        verifyLinkOnNewWindow(LocaleWeb.WesternUnionMoneyTransfer.wuPrivacyLink);
        Logger.logComment("Verifying Important Info");
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuImportantInfo);
        WebElement fraudMsg = getElementChainedByAndTime(sendWUBodyBy, reviewFraudMsg,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(fraudMsg, LocaleWeb.WesternUnionMoneyTransfer.wuFraudMsg, true);
        clickElement(reviewFraudLink);
        verifyLinkOnNewWindow(LocaleWeb.WesternUnionMoneyTransfer.wuFraudLink);
    }

    /**
     * Click Edit button on Send WU Step 2
     * @throws Exception
     */
    @Override
    public void userClicksEditBtnOnSendWUStep2() throws Exception {
        Logger.logAction("User clicks Edit button on Send Western Union Money Transfer Step 2");
        clickElement(reviewEditBtn);
    }

    /**
     * Click Continue button on Send WU Step 2
     * @throws Exception
     */
    @Override
    public void userClicksContinueBtnOnSendWUStep2() throws Exception {
        Logger.logAction("User clicks Continue button on Send Western Union Money Transfer Step 2");
        clickElement(reviewContinueBtn);
    }

    @Override
    public void userClicksOnTermsAndConditionsCheckbox() throws Exception {
        Logger.logAction("Clicking on Terms and Conditions checkbox");
        clickElement(reviewTermsCheckbox);
    }

    /**
     * Verify the details on Send WU Success Page
     * @throws Exception
     */
    @Override
    public void verifySendWUSuccessPage() throws Exception {
        Logger.logAction("Verifying all the details on Send WU Success page");
        waitForAnElementPresenceToBeLocatedBy(wuSuccessPrintLink, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.successPageTitle);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuSendSuccessHeading);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientInfoLabel);
        common.verifyTextByLocatorAndExpectedText(wuRecipientInfoValue, wuMoneyTransaction.getRecipientName());
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuCountryLabel);
        common.verifyTextByLocatorAndExpectedText(wuDestinationCountryValue, wuMoneyTransaction.getCountrySelected());
        common.verifyTextByLocatorAndExpectedText(wuRestrictionsHeading, LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRestrictionHeader);
        common.verifyTextByLocatorAndExpectedText(wuRestrictionsBody, restrictionMessage);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuCanadianAmountLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferTotalAmountLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuForeignCurrencyLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuAcctToDebitLabel);
       if(LocaleWeb.isFrench()){
           common.verifyTextByLocatorAndExpectedText(wuCADAmtValue, wuMoneyTransaction.getCanadianAmt().replace(".",","));
           common.verifyTextByLocatorAndExpectedText(wuTotalAmountValue, wuMoneyTransaction.getTotalAmount().replace(".",","));
           common.verifyTextByLocatorAndExpectedText(wuForeignCurrAmtValue, String.format("%s %s", wuMoneyTransaction.getDestinationAmt().replace(".",","), wuMoneyTransaction.getDestinationCurrencyCode()));
       }else {
           common.verifyTextByLocatorAndExpectedText(wuCADAmtValue, wuMoneyTransaction.getCanadianAmt());
           common.verifyTextByLocatorAndExpectedText(wuTotalAmountValue, wuMoneyTransaction.getTotalAmount());
           common.verifyTextByLocatorAndExpectedText(wuForeignCurrAmtValue, String.format("%s %s", wuMoneyTransaction.getDestinationAmt(), wuMoneyTransaction.getDestinationCurrencyCode()));
       }
        common.verifyTextByLocatorAndExpectedText(wuAcctToDebitValue, acctToDisplay);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuControlNumLabel);
        wuMoneyTransaction.setTransactionControlNumber(findElementBy(wuMTControlNumberValue).getText());
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuConfirmationNumLabel);
        wuMoneyTransaction.setConfirmationNumber(findElementBy(wuConfirmationValue).getText());

        Calendar calendar = Calendar.getInstance();
        Date today = calendar.getTime();
        String expectedDate = common.getShortDateFormat(today);
        wuMoneyTransaction.setTransactionDate(expectedDate);
    }

    /**
     * Validate the RSA Challenge Modal
     * @throws Exception
     */
    @Override
    public void verifyWURSAChallenge() throws Exception{
        Logger.logAction("Starting RSA Challenge prompt verification and Submission");
        otpModal.validateTransactionWithOTP();
    }

    /**
     * Add the WU Money Transfer transaction to a JSONObject so that it can be compared later with Verification / Confirmation / History screens
     *
     * @throws Exception
     */
    @Override
    public void addToTransactionObject() throws Exception {
        Logger.logAction("Creating WU Money Transfer Object");
        wuMoneyTransaction.setStatus(WUTransferHistoryBase.WU_FILTER_STATUS.PENDING.toString());

        JSONObject wuSendObj;
        wuSendObj = wuMoneyTransaction.addTransaction(AutomationData.getApplicationType(), wuMoneyTransaction.getCanadianAmt(), wuMoneyTransaction.getRecipientName(), wuMoneyTransaction.getRecipientEmail(), wuMoneyTransaction.getConfirmationNumber(), wuMoneyTransaction.getTransactionControlNumber(),
                wuMoneyTransaction.getCountrySelected(), wuMoneyTransaction.getDestinationCurrencyCode(), wuMoneyTransaction.getDestinationAmt(), wuMoneyTransaction.getExchangeRate(), wuMoneyTransaction.getDiscountAmt(), wuMoneyTransaction.getAccountSelected(), wuMoneyTransaction.getSendWUStatus(),
                wuMoneyTransaction.getTotalAmount(), wuMoneyTransaction.getOriginalFeeAmount(), wuMoneyTransaction.getTransactionDate());

        wuMoneyTransaction.createTransactionObject(wuSendObj);
        Logger.logComment("JSON Transaction: " + wuMoneyTransaction.getTotalWUMoneyTransfers().toJSONString());
        wuMoneyTransaction.resetWUForm();
    }

    /**
     * Click on Done button
     * @throws Exception
     */
    @Override
    public void clickDoneButtonOnSendWU() throws Exception {
        Logger.logAction("Clicking on Done button");
        clickElement(wuDoneBtn);
    }

    /**
     * Verify all the errors on Recipient Info section of Send WU Step 1
     * @throws Exception
     */
    @Override
    public void verifyRecipientInfoErrors() throws Exception {
        Logger.logAction("Verifying errors on recipient info section");
        clickNotifyCheckbox();
        clickOnSendWUContinueBtn();
        Logger.logComment("Verifying Recipient First Name mandatory Inline error and banner");
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_30S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingFirstName, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingFirstName);
        common.verifyTextByLocatorAndExpectedText(sendWUFirstNameErr, LocaleWeb.WesternUnionMoneyTransfer.recipientFirstNameMissingErr);

        Logger.logComment("Verifying Recipient Last Name mandatory Inline error and banner");
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingLastName, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingLastName);
        common.verifyTextByLocatorAndExpectedText(sendWULastNameErr, LocaleWeb.WesternUnionMoneyTransfer.recipientLastNameMissingErr);

        Logger.logComment("Verifying Recipient Email mandatory Inline error and banner");
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingEmail, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingEmail);
        common.verifyTextByLocatorAndExpectedText(sendWUEmailErr, LocaleWeb.WesternUnionMoneyTransfer.wuEmailMandatoryErr);

        Logger.logComment("Verifying Recipient First Name special characters Inline error and banner");
        enterRecipientFirstNameWU(textWithSpecialCharacters);
        enterRecipientLastNameWU(textWithSpecialCharacters);
        clickOnSendWUContinueBtn();
        waitForElementToLoadBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrFNameSplChar, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrFNameSplChar);
        common.verifyTextByLocatorAndExpectedText(sendWUFirstNameErr, LocaleWeb.WesternUnionMoneyTransfer.recipientFirstNameSplCharErr);

        Logger.logComment("Verifying Recipient Last Name special characters Inline error and banner");
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrLNameSplChar, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrLNameSplChar);
        common.verifyTextByLocatorAndExpectedText(sendWUFirstNameErr, LocaleWeb.WesternUnionMoneyTransfer.recipientLastNameSplCharErr);

        Logger.logComment("Verifying Recipient Email Format Inline error and banner");
        enterRecipientEmailWU("test@@testing.ca.ca");
        clickOnSendWUContinueBtn();
        waitForElementToLoadBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        common.verifyTextByLocatorAndExpectedText(sendWUEmailErr, LocaleWeb.WesternUnionMoneyTransfer.wuEmailFormatErr);

        Logger.logComment("Verifying Recipient Email Special character error and banner");
        enterRecipientEmailWU("1assw!sdsa%@test.ca");
        clickOnSendWUContinueBtn();
        waitForElementToLoadBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyEmailSplCharsErr, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyEmailSplCharsErr);
        common.verifyTextByLocatorAndExpectedText(sendWUEmailErr, LocaleWeb.WesternUnionMoneyTransfer.wuEmailSplCharsErr);
        enterRecipientFirstNameWU(AutomationData.getFakeData().name().firstName());
        enterRecipientLastNameWU(AutomationData.getFakeData().name().lastName());
        enterRecipientEmailWU(AutomationData.getFakeData().internet().emailAddress());
    }

    /**
     * Verify all the errors on Security Info section of Send WU Step 1
     * @throws Exception
     */
    @Override
    public void verifySecurityInfoErrors() throws Exception {
        Logger.logAction("Verifying errors on Security info section");
        Logger.logComment("Verifying Security Question mandatory Inline error and banner");
        clickOnSendWUContinueBtn();
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingSecurityQues, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingSecurityQues);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityQuestionErr, LocaleWeb.WesternUnionMoneyTransfer.securityQuestionMissingErr);

        Logger.logComment("Verifying Security Answer mandatory Inline error and banner");
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingSecurityAns, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingSecurityAns);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityAnswerErr, LocaleWeb.WesternUnionMoneyTransfer.securityAnswerMissingErr);

        Logger.logComment("Verifying Security Answer Re-enter mandatory Inline error and banner");
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrMissingSecurityAns, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrMissingSecurityAns);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityReEnterAnsErr, LocaleWeb.WesternUnionMoneyTransfer.securityAnswerMissingErr);

        Logger.logComment("Verifying Special Characters error on Security Question field");
        enterSecurityQuestionWU(textWithSpecialCharacters);
        clickOnSendWUContinueBtn();
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrSecurityQuesSplChar, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrSecurityQuesSplChar);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityQuestionErr, LocaleWeb.WesternUnionMoneyTransfer.securityQuestionSplCharsErr);

        Logger.logComment("Verifying Character limit error on Security Question field");
        enterSecurityQuestionWU(generateText(35));
        clickOnSendWUContinueBtn();
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrSecurityQuesLimit, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrSecurityQuesLimit);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityQuestionErr, LocaleWeb.WesternUnionMoneyTransfer.securityQuestionCharLimitErr);

        Logger.logComment("Verifying Special Characters error on Security Answer field");
        enterSecurityAnswerWU(textWithSpecialCharacters);
        clickOnSendWUContinueBtn();
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrSecurityAnsSplChar, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrSecurityAnsSplChar);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityAnswerErr, LocaleWeb.WesternUnionMoneyTransfer.securityAnswerSplCharsErr);

        Logger.logComment("Verifying Character Limit error on Security Answer field");
        enterSecurityAnswerWU(generateText(15));
        clickOnSendWUContinueBtn();
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrSecurityAnsLimit, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrSecurityAnsLimit);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityAnswerErr, LocaleWeb.WesternUnionMoneyTransfer.securityAnswerCharLimitErr);

        Logger.logComment("Verifying Special Characters error on Re-enter Security Answer field");
        enterSecurityAnswerReEnteredWU(textWithSpecialCharacters);
        clickOnSendWUContinueBtn();
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrSecurityAnsSplChar, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrSecurityAnsSplChar);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityReEnterAnsErr, LocaleWeb.WesternUnionMoneyTransfer.securityAnswerSplCharsErr);

        Logger.logComment("Verifying Character Limit error on Re-enter Security Answer field");
        enterSecurityAnswerReEnteredWU(generateText(15));
        clickOnSendWUContinueBtn();
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrSecurityAnsLimit, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrSecurityAnsLimit);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityReEnterAnsErr, LocaleWeb.WesternUnionMoneyTransfer.securityAnswerCharLimitErr);

        Logger.logComment("Verifying Character Limit error on Re-enter Security Answer field");
        enterSecurityAnswerReEnteredWU(generateText(4));
        clickOnSendWUContinueBtn();
        waitForAnElementPresenceToBeLocatedBy(sendWUTopNotificationBanner, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(sendWUTopNotifyErrSecurityAnsMismatch, AutomationData.WAIT_TIME_3S));
        clickElement(sendWUTopNotifyErrSecurityAnsMismatch);
        common.verifyTextByLocatorAndExpectedText(sendWUSecurityReEnterAnsErr, LocaleWeb.WesternUnionMoneyTransfer.securityAnswerDontMatchErr);
    }

    /**
     * Verify all the errors on Exchange component of Send WU Step 1
     * @throws Exception
     */
    @Override
    public void verifyExchangeComponentErrors() throws Exception{
        Logger.logAction("Verifying the errors on Exchange Component on Send WU");
        Logger.logComment("Verifying Mandatory amount field error for Sender currency");
        clickElement(sendWUExchangeBtn);
        common.verifyTextByLocatorAndExpectedText(sendWUCADAmountErr, LocaleWeb.WesternUnionMoneyTransfer.amountMissingErr);

        Logger.logComment("Verifying amount range error for Sender currency");
        enterAmountInSenderCurrencyInput("2");
        clickElement(sendWUExchangeBtn);
        common.verifyTextByLocatorAndExpectedText(sendWUCADAmountErr, LocaleWeb.WesternUnionMoneyTransfer.amountRangeErr);

        Logger.logComment("Verifying amount format error for Sender currency");
        enterAmountInSenderCurrencyInput("2-6a");
        common.verifyTextByLocatorAndExpectedText(sendWUCADAmountErr, LocaleWeb.WesternUnionMoneyTransfer.amountFormatErr);
        scrollToElement(sendWUReceivingCurrencyToggleBtn);
        clickElement(sendWUReceivingCurrencyToggleBtn);
        Logger.logComment("Verifying Mandatory amount field error for Receiving currency");
        clickElement(sendWUExchangeBtn);
        common.verifyTextByLocatorAndExpectedText(sendWUDestinationAmountErr, LocaleWeb.WesternUnionMoneyTransfer.amountMissingErr);

        Logger.logComment("Verifying amount format error for Receiving currency");
        enterAmountInDestinationCurrencyInput("aas@");
        waitForAnElementPresenceToBeLocatedBy(sendWUDestinationAmountErr, AutomationData.WAIT_TIME_3S);
        common.verifyTextByLocatorAndExpectedText(sendWUDestinationAmountErr, LocaleWeb.WesternUnionMoneyTransfer.destinationAmtFormatErr);

        Logger.logComment("Verifying amount range error for Receiving currency");
        enterAmountInDestinationCurrencyInput("5");
        clickElement(sendWUExchangeBtn);
        waitForAnElementPresenceToBeLocatedBy(sendWUDestinationAmountErr, AutomationData.WAIT_TIME_3S);
        common.verifyTextByLocatorAndExpectedText(sendWUDestinationAmountErr, LocaleWeb.WesternUnionMoneyTransfer.amountRangeErr);
    }

    /**
     * Verify exchange warning banner when user does not click Exchange button and proceeds to next step
     * @throws Exception
     */
    @Override
    public void verifyExchangeWarningBanner() throws Exception {
        Logger.logAction("Verifying the warning banner when user clicks Continue button without clicking Exchange Button");
        enterAmountInSenderCurrencyInput("12");
        clickOnSendWUContinueBtn();
        waitForElementToLoadBy(sendWUExchangeWarningBanner, AutomationData.WAIT_TIME_10S);
        common.verifyTextByLocatorAndExpectedText(sendWUExchangeWarningBanner, LocaleWeb.WesternUnionMoneyTransfer.exchangeWarningBanner);
    }

    /**
     * Verify error message when Invalid promo code is entered
     * @throws Exception
     */
    @Override
    public void verifyPromoCodeError() throws Exception {
        Logger.logAction("Verifying Invalid Promo code error");
        enterPromoCode(textWithSpecialCharacters);
        clickElement(sendWUExchangeBtn);
        waitForElementToLoadBy(sendWUPromoCodeErr, AutomationData.WAIT_TIME_30S);
        common.verifyTextByLocatorAndExpectedText(sendWUPromoCodeErr, LocaleWeb.WesternUnionMoneyTransfer.promoCodeErr);
        clearTextBox(sendWUStep1PromotionCodeInput, findElementBy(sendWUStep1PromotionCodeInput).getAttribute("value").length(), true);
    }
}