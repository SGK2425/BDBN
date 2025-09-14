//created by Ahmad Fahim on Nov 02 2022.
package com.quantum.steps.ui.gal;
import com.quantum.interfaces.gal.GALApplicationFormInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public abstract class ApplicationFormBase extends PageObject_Base implements GALApplicationFormInterface {
    private static By applyForLineOfCredit = By.xpath(String.format("//span[text()='%s']", LocaleWeb.DLOC.applyForLineOfCredit));
    private static By BMOLogo = By.xpath("//*[@class='logo ng-tns-c96-1']");
    private static By applyNowButton = By.id("page-product-info-next-button-element");
    private static By applyNowButtonLearnMore = By.id("page-learn-more-next-button-element");
    private static By DLOCProductInfoPageCopy = By.id("page-product-info-description");
    private static By addressConfirmationYesButton = By.xpath("//button [@id='current-address-verification-yes-radio-button-button']");
    private static By privacyCode = By.linkText(LocaleWeb.DLOC.privacyCode);
    private static By learnMore = By.id("page-product-info-back-button-element");
    private static By whatIsALineOfCreditHeading = By.id("page-learn-more-title");
    private static By lineofCreditDefination = By.xpath("(//*[@class= 'lm-card-content'])[1]");
    private static By ourCommitmentPrivacyCode = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.ourCommitmentPrivacyCode));
    private static By privacyCodeOurCommitmentText = By.xpath("//*[@id=\"persIntroSection\"]/div/div/div[2]/div/p");
    private static By learnMorePageApplyNowButton = By.xpath("//input[starts-with(@id ='page-learn-more-next-button-element')]");
    private static By addressInputField = By.id("address-page-component-address-autocomplete-field-list-input-field-element");
    private static By enterAddressManually = By.xpath("//input[starts-with(@class='address-fields-trigger')]");
    private static By nextButton = By.xpath("//button[@class='mat-focus-indicator mat-button mat-raised-button mat-button-base btn primary']"); //this class is used to only create one interaction with Next button without the need to create more codes for other pages
    private static By backButton = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.backButton));
    private static By housingStatus = By.xpath("//select[@name = \"id + '-name'\"]");
    private static By monthlyPayment = By.id("housing-monthly-payment-input-field-element");
    private static By yesButtonEmploymentStartDateConfirmation = By.id("employment-info-verification-yes-radio-button-button");
    private static By employmentPageTitle = By.id("page-employment-title");
    private static By yesButtonCreditProtection = By.xpath("(//*[@id= 'button-creditor-insurance-yes-radio-button-button'])");
    private static By noButtonAddress = By.xpath(" (//*[@id= 'current-address-verification-no-radio-button-button'])");
    private static By yesButtonAddress = By.xpath("//*[@id ='current-address-verification-yes-radio-button-button']");
    private static By address = By.xpath("//*[@class ='bmo-ng-verification-description']");
    private static By addressConfirmationHeading = By.xpath("//*[@class ='master-container-component-title']");
    private static By newAddressHeading = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.newAddressHeading));
    private static By liveHereSince = By.id("current-address-date-picker-element");
    private static By noButtonCreditProtection = By.xpath(" (//*[@id= 'button-creditor-insurance-no-radio-button-button'])");
    private static By addressInput = By.xpath(" (//*[@id='address-page-component-address-autocomplete-field-list-input-field-element']");
    private static By inputField = By.id("employment-address-page-component-address-autocomplete-field-list-input-field-element");
    private static By confirmButton = By.id("c3c9a517-8823-428d-a32c-61de93be15d7");
    private static By employmentStatus = By.id("employment-status-input-element");
    private static By occupationStatus = By.id("occupation-category-input-element");
    private static By companyNameInput = By.id("company-name-input-element");
    private static By employmentIncomeSource = By.id("employment-income-checkbox-checkbox");
    private static By employmentIncomeSourceCheckBox = By.xpath("//input [@class = 'checkbox ng-valid ng-dirty ng-touched']");
    private static By incomeSourceInputField = By.id("employment-income-currency-input-element");
    private static By employmentCheckBox = By.xpath("(//*[@class= 'checkbox-label'])[1]");
    private static By governmentPensionCheckBox = By.xpath("(//*[@class= 'checkbox-label'])[2]");
    private static By otherIncomeCheckBox = By.xpath("(//*[@class= 'checkbox-label'])[3]");
    private static By creditBureauCheckBox = By.xpath("(//*[@class= 'checkbox-label'])[1]");
    private static By accountPurposeCheckBox = By.xpath("(//*[@class= 'checkbox-label'])[1]");
    private static By phoneEditReviewPage = By.id("phone-edit-button-element");
    private static By phoneInput = By.xpath("//*[@id='phone-page-component-phone-input-element']");
    private static By submitButton = By.xpath("//*[@id='review-page-submit-button-element']");
    private static By approvedDigitalTitle = By.id("page-loc-agreement-approved-title");
    private static By APDLAcceptButton = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.APDLAcceptButton));
    private static By APDLDeclineButton = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.APDLDeclineButton));
    private static By APDLTermsAndCondition = By.xpath("//*[@class= 'checkbox-label']");
    private static By PAPLOCTermsAndConCheckbox = By.xpath("(//*[@class='checkbox-label'])[1]");
    private static By APDLReferencePageTitle = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.APDLReferencePageTitle));
    private static By APDLReferenceNumber = By.xpath("//*[@class='da-ref-bold da-text-padding da-text-center-align da-text-padding-top-small da-dloc-small-text']");// in discussion with Devs to create an ID for this
    private static By APDLReferencePageVerifyByDescriptionCopy = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.APDLReferencePageVerifyByDescriptionCopy));
    private static By APBRReferencePageVerificationDescriptionCopy = By.id("page-loc-agreement-approved-branch-title");
    private static By APBRReferencePageVerificationIDCopy = By.xpath("//*[@class='loc-card-header-title loc-title-not-dplp']");
    private static By APBRDecisionPageIDChecklist = By.xpath("//*[@class='loc-card-content-container']");
    private static By declinePageAbandonCheckBoxHigherLimit = By.xpath("(//*[@class='bmo-checkbox-container'])[1]");
    private static By declinePageAbandonCheckBoxLowerInterestRate = By.xpath("(//*[@class='bmo-checkbox-container'])[2]");
    private static By declinePageAbandonCheckBoxBetterOffer = By.xpath("(//*[@class='bmo-checkbox-container'])[3]");
    private static By declinePageAbandonCheckBoxDontNeedLOC = By.xpath("(//*[@class='bmo-checkbox-container'])[4]");
    private static By declinePageAbandonCheckBoxOther = By.xpath("(//*[@class='bmo-checkbox-container'])[5]");
    private static By exitButton = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.exitButton));
    private static By exitButtonPendingDecisionPage = By.id("page-no-decision-yet-next-button-element");
    private static By creditImproveLink = By.xpath("//*[@class='link-style']");
    private static By backToBMOButton = By.id("page-turndown-decision-next-button-element");
    private static By allDoneButton = By.id("page-decision-approved-next-button-element");
    private static By turnDownText = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.turnDownText));
    private static By BMOCreditCardFAQs = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.BMOCreditCardFAQs));
    private static By selectATopicToLearnMore = By.xpath("//*[@id=\"main\"]/div[2]/section/section/div[1]/h2");
    private static By PAPLOCBannerContinueButton = By.id("offer-apply-lg");
    private static By continueButton = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.BMOCreditCardFAQs));
    private static By continueButtonPAPLOC = By.xpath("//*[@id='page-product-info-next-button-element']");
    private static By PAPLOCContinueButton = By.id("page-loc-agreement-approved-next-button-element");
    private static By reviewPageLivedHereSinceEditButton = By.id("lived-here-edit-button-element");
    private static By reviewPageWorkAddressEditButton = By.id("employment-address-edit-button-element");
    private static By reviewPageWorkAddressInput = By.id("employment-address-page-component-address-autocomplete-field-list-input-field-element");
    private static By noButtonOptionalInsurance = By.xpath("//*[@id='button-paploc-creditor-insurance-no-radio-button']");
    private static By pendingDecisionPageTitle = By.id("page-no-decision-yet-title");
    private static By pendingDecisionPageTechnicalIssueCopy = By.xpath("//*[@class='ndy-text-desc ndy-text-padding-small']");
    private static By phoneInputField = By.id("phone-input-phone-input-element");
    private static By reviewPagePhoneEdit = By.id("phone-edit-button-element");
    private static By reviewPagePhoneInput = By.id("phone-page-component-phone-input-element");
    private static By emailInputField = By.id("email-input-email-input-form-element");
    private static By occupationOption = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.occupationOption)); //you can change the occupation text based on your intended occupation selection in LocaleWeb.
    private static By ineligiblePageTitle = By.id("page-ineligible-title");
    private static By ineligibleMessage = By.xpath("//*[@class= 'elg-text-padding elg-text-desc']");
    private static By ineligiblePageExitButton = By.id("page-ineligible-next-button-element");
    private static By CLIProductInfoTitle = By.id("page-product-info-title");
    private static By RACLIProductInfoTitle = By.id("page-product-info-title");
    private static By CLIProductInfoDescription = By.id("page-product-info-description");
    private static By CLIProductInfoContinueButton = By.id("page-product-info-next-button-element");
    private static By CLIProductInfoPageOfferDate = By.xpath("//*[@class='cliExpiry ng-star-inserted']");
    private static By CLITermsAndConditionsCheckBox = By.xpath("//*[@class= 'input-wrap input-checkbox']");
    private static By CLITermsAndConditionContinueButton = By.id("page-loc-agreement-approved-next-button-element");
    private static By updateButton = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DLOC.updateButton));
    private static By phoneInputFieldReviewPage = By.xpath("(//*[@class='review-value'])[2]");
    private static By incomeInputFieldReviewPage = By.xpath("(//*[@class='review-display-column'])[10]");
    private static By addressInputFieldReviewPage = By.xpath("(//*[@class='review-value ng-star-inserted'])[1]");
    private static By APDLDecisionPageTitle = By.id("page-loc-agreement-approved-title");
    private static By SINPageTitle = By.id("page-sin-title");
    private static By bankAccountsHelpInfo = By.xpath("(//*[@class= 'css-x7qb0m e1cchl23'])[1]");
    private static By creditCardHelpInfo = By.xpath("(//*[@class= 'css-x7qb0m e1cchl23'])[2]");
    private static By investmentsHelpInfo = By.xpath("(//*[@class= 'css-x7qb0m e1cchl23'])[3]");
    private static By mainPageNotSureQuestion = By.xpath("//*[@class='css-15c2ka0 elh3k0l5']");
    private static By BMOMainPageLogo = By.xpath("(//*[@class=' css-1ago99h'])[2]");
    private static By phoneUpdateButtonReviewPage = By.id("phone-update-button-element");
    private static By addressSuggestionFirstOption = By.xpath("(*//mat-list-option)[1]");
    private static By reviewPageStreetNumberInput = By.id("address-page-component-streetNumber-input-element");
    private static By reviewPageStreetNameInput = By.id("address-page-component-streetName-input-element");
    private static By reviewPageUnitNumberInput = By.id("address-page-component-unitNumber-input-element");
    private static By reviewPageCityInput = By.id("address-page-component-city-input-element");
    private static By reviewPageProvinceDropdown = By.xpath("(//*[@id= 'address-page-component-province-input-element'])[1]");
    private static By reviewPagePostalCodeInput = By.id("address-page-component-postalCode-input-element");
    private static By reviewPageAddressEditButton = By.id("address-edit-button-element");
    private static By reviewPageIncomeEditButton = By.id("income-edit-button-element");
    private static By reviewPageIncomeInputField = By.id("employment-income-currency-input-element");
    private static By BMOLogoPersonalPage = By.xpath("//img[@alt='Bank of Montreal logo']");
    private static By employmentAddressTitle = By.id("page-employment-address-page-container-title");
    private static By incomePageTitle = By.id("page-income-title");
    private static By submitButtonPAPLOC = By.id("review-page-submit-button-element");
    private static By PAPLOCDecisionPageCopy = By.id("page-decision-approved-description");
    private static By PAPLOCDecisionPageReferenceCopy = By.id("page-decision-approved-form");
    private static By PAPLOCDecisionPageAllDoneButton = By.id("page-decision-approved-next-button-element");
    private static By PAPLOCApprovedDecisionPageIllustration = By.id("page-decision-approved-banner");
    private static By PAPLOCReviewPageCurrentAddressEditButton = By.id("address-edit-button-element");
    private static By addressFirstOption = By.xpath("(*//mat-list-option)[1]");
    private static By addressPAPLOCInputfield = By.id("address-page-component-address-autocomplete-field-list-input-field-element");
    private static By workAddressPAPLOCInputfield = By.id("employment-address-page-component-address-autocomplete-field-list-input-field-element");
    private static By PAPLOCLiveHereSince = By.id("lived-here-page-component-element");
    private static By workedHereSinceDatePicker = By.id("worked-since-input-element");
    private static By continueButtonOfferBannerShadowElement = By.cssSelector("#offer-apply-lg");
    private static By rootElementCLI = By.xpath("//app-lme-zone-offer//div[contains(@class, 'flex')]");
    private static By rootElementPAPLOC = By.xpath("//app-lme-banner-offer//div[contains(@class, 'flex')]");
    private  static By PACLIPhoneEditButton = By.xpath("//*[@id='phone-edit-button-element']");
    private static By PACLITermsAndConditionTitle = By.id("page-loc-agreement-approved-title");
    private static By PACLITermsAndConditionDescription = By.id("page-loc-agreement-approved-description");
    private static By PACLITermsAndConditionNoThanksButton = By.id("terms-page-cancel-button-cli-element");
    private static By CLIPhoneInputField = By.id("phone-page-component-phone-input-element");
    private static By CLIPhoneUpdateButton = By.id("phone-update-button-element");
    private static By CLILiveHereSinceEditButton = By.id("lived-here-edit-button-element");
    private static By CLILiveHereSinceDateInputField = By.id("lived-here-page-component-element");
    private static By CLILiveHereSinceDateUpdateButton = By.id("lived-here-update-button-element");
    private static By PACLISubmitButton = By.id("review-page-submit-button-element");
    private static By RACLIApplicationLink = By.xpath(String.format("//*[text()='%s']", LocaleWeb.RACLI.RACLIApplicationLinkText));
    private static By RACLIIncreaseCreditLimitLink = By.xpath(String.format("//*[text()='%s']", LocaleWeb.RACLI.RACLIIncreaseCreditLimitText));
    private static By RACLIVisitBranchPageTitle = By.id("page-visit-the-branch-title");
    private static By RACLIVisitBranchPageDescription = By.id("page-visit-the-branch-form");
    private static By RACLIOptionalInsuranceTitle = By.id("creditor-insurance-input-component");
    private static By RACLIOptionalInsuranceDescription = By.className("service-details racli");
    private static By PAPLOCProductInfoPageTitle = By.id("page-product-info-title");
    private static By PAPLOCProductInfoPageDescription = By.id("page-product-info-description");

    @Override
    public void updateButton() throws Exception {
        clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void clickNextButton() throws Exception {
        clickElementBy(nextButton, AutomationData.WAIT_TIME_3S);
    }
    @Override
    public void nextButtonCreditProtection() throws Exception {
        clickNextButton();
        waitForNewLinkAndNavigateToIt(applyNowButton, 2);
    }
    @Override
    public void clickContinueButton() throws Exception {
        clickElementBy(continueButton,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void waitForIneligibleNewLinkAndNavigateToIt() throws Exception {
        waitForNewLinkAndNavigateToIt(ineligiblePageTitle,2);
    }
    @Override
    public void applyForLineOfCredit() throws Exception {
        clickElementBy(applyForLineOfCredit,AutomationData.WAIT_TIME_30S);
        waitForNewLinkAndNavigateToIt(applyNowButton, 2);
        waitForElementToLoadBy(applyNowButton, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void applyForLineOfCreditInEligible() throws Exception {
        waitForElementToLoadBy(applyForLineOfCredit, AutomationData.WAIT_TIME_30S);
        clickElementBy(applyForLineOfCredit, AutomationData.WAIT_TIME_30S);
        waitForIneligibleNewLinkAndNavigateToIt();
        waitForElementToLoadBy(ineligiblePageTitle, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void verifyPrivacyCode() throws Exception {
        clickElementBy(privacyCode,AutomationData.WAIT_TIME_30S);
        navigateToTab("our-privacy-code");
        verifyElementText(ourCommitmentPrivacyCode, LocaleWeb.DLOC.privacyCodeTitle);
        verifyElementText(privacyCodeOurCommitmentText, LocaleWeb.DLOC.privacyCommitmentText);
        navigateToTab("product-info-dloc");
    }
    @Override
    public void verifyApplyNowButtonClicked() throws Exception {
        waitForElementToLoadBy(DLOCProductInfoPageCopy,AutomationData.WAIT_TIME_30S);
        verifyElementExist(applyNowButton);
        verifyElementExist(learnMore);
    }
    @Override
    public void verifyLearnMorePage() throws Exception {
        clickElementBy(learnMore,AutomationData.WAIT_TIME_30S);
        verifyElementText(whatIsALineOfCreditHeading, LocaleWeb.DLOC.whatIsALineOfCreditHeading);
        verifyElementText(lineofCreditDefination, LocaleWeb.DLOC.lineofCreditDefination);
        clickElementBy(backButton,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void conditionalApplyNowButton() throws Exception {
        WebElement ApplyNowButtonLMP = findElementBy(applyNowButtonLearnMore);
        String ApplyNowButtonLearnMorePage = ApplyNowButtonLMP.toString();
        waitForElementToLoadBy(applyNowButton, AutomationData.WAIT_TIME_30S);
        WebElement ApplyNowButtonPIP = findElementBy(applyNowButton);
        String ApplyNowButtonProductInfoPage = ApplyNowButtonLMP.toString();
        String learnMoreP = "12345";
        if (learnMoreP.equalsIgnoreCase(ApplyNowButtonLearnMorePage)) {
            clickElementBy(applyNowButtonLearnMore,AutomationData.WAIT_TIME_30S);
        } else if (learnMoreP.equalsIgnoreCase(ApplyNowButtonProductInfoPage)) {
            clickElementBy(applyNowButton,AutomationData.WAIT_TIME_30S);
        }
    }
    @Override
    public void clickOnApplyNowButton() throws Exception {
        waitForElementToLoadBy(applyNowButton, AutomationData.WAIT_TIME_30S);
        clickElementBy(applyNowButton, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(BMOLogo, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void setPhoneON416() throws Exception {
        WebElement setPhoneNumberON = findElementBy(phoneInputField);
        final String phoneNumberON = "4168484884";//as per project requirement, phone must stay the same all the time
        setPhoneNumberON.sendKeys(phoneNumberON);
        clickNextButton();
        waitForNextPageToLoad("loans/apply/#/email");
    }
    @Override
    public void setPhoneMB206() throws Exception {
        WebElement setPhoneNumberMB = findElementBy(phoneInputField);
        final String phoneNumberMB = "2048484884";//as per project requirement, phone must stay the same all the time
        setPhoneNumberMB.sendKeys(phoneNumberMB);
        clickNextButton();
        waitForNextPageToLoad("loans/apply/#/email");
    }
    @Override
    public void setEmailAddress() throws Exception {
        final String emailAddress = "getaloan2019@gmail.com";//as per project requirement, email must stay the same all the time
        WebElement setEmailAddress = findElementBy(emailInputField);
        waitForElementToLoadBy(emailInputField, AutomationData.WAIT_TIME_30S);
        setEmailAddress.sendKeys(emailAddress);
        clickNextButton();
        waitForNextPageToLoad("loans/apply/#/address");
    }
    @Override
    public void setAddressMB() throws Exception {
        WebElement addressInput = findElementBy(addressInputField);
        final String addressMB = "155 Smith St, Winnipeg, MB R3C 1J7";//as per project requirement, address must stay the same all the time
        addressInput.sendKeys(addressMB);
        clickElementBy(addressFirstOption,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void setAddressON() throws Exception {
        final String addressON = "234 Yonge StToronto, ON M4T 1W3";//as per project requirement, address must stay the same all the time
        WebElement addressInput = findElementBy(addressInputField);
        addressInput.sendKeys(addressON);
        clickElementBy(addressSuggestionFirstOption,AutomationData.WAIT_TIME_30S);
        clickNextButton();
    }
    @Override
    public void confirmYourAddressON() throws Exception {
        waitForElementToLoadBy(addressConfirmationYesButton, AutomationData.WAIT_TIME_30S);
        clickElementBy(addressConfirmationYesButton,AutomationData.WAIT_TIME_30S);
        clickElementBy(nextButton,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void conditionalAddressConfirmationAPDL() throws Exception {
        String headingTitleExistingAddress = LocaleWeb.DLOC.headingTitleExistingAddress;
        String heading1 = (findElementBy(addressConfirmationHeading).getText());
        String existingAddress = String.valueOf(findElementBy(address).getText());
        if (heading1.equalsIgnoreCase(headingTitleExistingAddress)) {
            waitForElementToLoadBy(yesButtonAddress, AutomationData.WAIT_TIME_30S);
            if (existingAddress.contains(" MB ")) {
                verifyLinkOnNewWindow("address");
                clickElementBy(yesButtonAddress,AutomationData.WAIT_TIME_30S);
                clickNextButton();
            }
        } else {
            confirmYourAddressMB();
        }
    }
    @Override
    public void addressConfirmationAPDL() throws Exception {
        String existingAddress = String.valueOf(findElementBy(address).getText());
        if (existingAddress.contains(" MB ")) {
            verifyLinkOnNewWindow("address");
            clickElementBy(yesButtonAddress,AutomationData.WAIT_TIME_30S);
            clickNextButton();
        } else {
            confirmYourAddressMB();
        }
    }
    @Override
    public void enhancedAddressForPending() throws Exception {
        waitForPageToLoad();
        List<WebElement> allElements = findElementsBy(addressConfirmationHeading);
        Logger.logComment("Address confirmation found");
        if (allElements.size() > 0 && allElements.get(0).getText().contains(LocaleWeb.DLOC.addressConfirmationHeading)) {
            if (findElementBy(address).getText().contains(" ON ")) {
                confirmYourAddressON();
            } else if (findElementBy(address).getText().contains(" MB ")) {
                clickElementBy(noButtonAddress, AutomationData.WAIT_TIME_30S);
                clickNextButton();
                setAddressON();
            }
        } else {
            setAddressON();
        }
    }
    @Override
    public void enhancedAddressForAPBR() throws Exception {
        waitForPageToLoad();
        List<WebElement> allElements = findElementsBy(addressConfirmationHeading);
        Logger.logComment("Address confirmation found");
        if (allElements.size() > 0 && allElements.get(0).getText().contains(LocaleWeb.DLOC.addressConfirmationHeading)) {
            if (findElementBy(address).getText().contains(" ON ")) {
                confirmYourAddressON();
            } else if (findElementBy(address).getText().contains(" MB ")) {
                clickElementBy(noButtonAddress,AutomationData.WAIT_TIME_30S);
                clickNextButton();
                setAddressON();
            }
        } else {
            setAddressON();
        }
    }
    @Override
    public void enhancedAddressForAPDL() throws Exception {
        waitForPageToLoad();
        List<WebElement> allElements = findElementsBy(addressConfirmationHeading);
        Logger.logComment("Address confirmation found");
        if (allElements.size() > 0 && allElements.get(0).getText().contains(LocaleWeb.DLOC.addressConfirmationHeading)) {
            if (findElementBy(address).getText().contains(" MB ")) {
                confirmYourAddressMB();
            } else if (findElementBy(address).getText().contains(" ON ")) {
                clickElementBy(noButtonAddress,AutomationData.WAIT_TIME_30S);
                clickNextButton();
                setAddressMB();
            }
        } else {
            setAddressMB();
        }
    }
    @Override
    public void confirmYourAddressMB() throws Exception {
        clickElementBy(noButtonAddress,AutomationData.WAIT_TIME_30S);
        clickElementBy(nextButton,AutomationData.WAIT_TIME_30S);
        final String addressMBForAPDL = "155 Smith St, Winnipeg, MB R3C 1J7";
        WebElement addressInput = findElementBy(addressInputField);
        addressInput.sendKeys(addressMBForAPDL);
        clickElementBy(addressFirstOption,AutomationData.WAIT_TIME_30S);
        clickElementBy(nextButton,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void iLiveHereSince() throws Exception {
        String dateInput = "122020";
        WebElement iLiveHereSince = findElementBy(liveHereSince);
        iLiveHereSince.sendKeys(dateInput);
        clickNextButton();
    }
    @Override
    public void setHousingStatus() throws Exception {
        verifyLinkOnNewWindow("residence");
        selectDropdownByIndex(housingStatus, 1, true);
    }
    @Override
    public void setMonthlyPayment() throws Exception {
        String monthlyPay = "1500";
        WebElement monthlyPayment = findElementBy(ApplicationFormBase.monthlyPayment);
        monthlyPayment.sendKeys(monthlyPay);
        clickNextButton();
        waitForNextPageToLoad("loans/apply/#/employment");
    }
    @Override
    public void employmentDetails() throws Exception {
        WebElement employmentPageTitleForConfirmation = findElementBy(employmentPageTitle);
        //WebElement employmentPageTitleForNewDetail = findElementBy(employmentPageTitle);
        if (employmentPageTitleForConfirmation.getText().contains(LocaleWeb.DLOC.employmentPageTitle)) {
            confirmEmploymentDetail();
        } else if (!employmentPageTitleForConfirmation.getText().contains(LocaleWeb.DLOC.employmentPageTitle)) {
            clickElementBy(yesButtonEmploymentStartDateConfirmation,AutomationData.WAIT_TIME_30S);
            clickNextButton();
        }
    }
    @Override
    public void enhancedEmploymentInfo() throws Exception {
        List<WebElement> allElements = findElementsBy(By.xpath("//*"));
        boolean elementConfirmYourEmploymentFound = false;
        boolean elementTellUsAboutYourEmploymentFound = false;
        for (WebElement element : allElements) {
            if (element.getText().contains(LocaleWeb.DLOC.confirmEmploymentPageTitle)) {
                elementConfirmYourEmploymentFound = true;
                clickElementBy(yesButtonEmploymentStartDateConfirmation, AutomationData.WAIT_TIME_30S);
                clickNextButton();
                break;
            } else if (element.getText().contains(LocaleWeb.DLOC.employmentPageTitle)) {
                elementTellUsAboutYourEmploymentFound = true;
                confirmEmploymentDetail();
                break;
            }
        }
        if (!elementTellUsAboutYourEmploymentFound && !elementConfirmYourEmploymentFound) {
            Logger.logComment("Neither elements are found");
        }
    }
    @Override
    public void confirmEmploymentDetail() throws Exception {
        String companyNme = "BMO";
        String dateInput = "122020";
        selectDropdownByIndex(employmentStatus, 1);
        selectDropdownByIndex(occupationStatus, 6);
        WebElement companyName = findElementBy(companyNameInput);
        companyName.sendKeys(companyNme);
        WebElement workHereSince = findElementBy(workedHereSinceDatePicker);
        workHereSince.sendKeys(dateInput);
        clickNextButton();
    }
    @Override
    public void confirmUnEmploymentStatus() throws Exception {
        String dateInput = "122020";
        selectDropdownByIndex(employmentStatus, 6);
        WebElement workHereSince = findElementBy(workedHereSinceDatePicker);
        workHereSince.sendKeys(dateInput);
        clickNextButton();
    }
    @Override
    public void confirmHomeMakerStatus() throws Exception {
        String dateInput = "122020";
        selectDropdownByIndex(employmentStatus, 8);
        WebElement workHereSince = findElementBy(workedHereSinceDatePicker);
        workHereSince.sendKeys(dateInput);
        clickNextButton();
    }
    @Override
    public void confirmRetirementStatus() throws Exception {
        String companyNme = "BMO";
        String dateInput = "122020";
        selectDropdownByIndex(employmentStatus, 7);
        selectDropdownByIndex(occupationStatus, 6);
        WebElement companyName = findElementBy(companyNameInput);
        companyName.sendKeys(companyNme);
        WebElement workHereSince = findElementBy(workedHereSinceDatePicker);
        workHereSince.sendKeys(dateInput);
        clickNextButton();
    }
    @Override
    public void confirmOverallEmploymentStatus(int employmentIndex, int occupationIndex, String workPlace, String workOrRetireHereSince) throws Exception {
        selectDropdownByIndex(employmentStatus, employmentIndex);
        selectDropdownByIndex(occupationStatus, occupationIndex);
        WebElement companyName = findElementBy(companyNameInput);
        companyName.sendKeys(workPlace);
        WebElement workHereSince = findElementBy(workedHereSinceDatePicker);
        workHereSince.sendKeys(workOrRetireHereSince);
        clickNextButton();
    }
    @Override
    public void confirmSelfEmploymentStatus(int employmentIndex, int occupationIndex, String workPlace, String workOrRetireHereSince) throws Exception {
        selectDropdownByIndex(employmentStatus, employmentIndex);
        selectDropdownByIndex(occupationStatus, occupationIndex);
        WebElement companyName = findElementBy(companyNameInput);
        companyName.sendKeys(workPlace);
        WebElement workHereSince = findElementBy(workedHereSinceDatePicker);
        workHereSince.sendKeys(workOrRetireHereSince);
        clickNextButton();
    }
    @Override
    public void confirmEmploymentStatusStudent(int employmentIndex, int occupationIndex, String workOrRetireHereSince) throws Exception {
        selectDropdownByIndex(employmentStatus, employmentIndex);
        selectDropdownByIndex(occupationStatus, occupationIndex);
        WebElement workHereSince = findElementBy(workedHereSinceDatePicker);
        workHereSince.sendKeys(workOrRetireHereSince);
        clickNextButton();
        waitForElementToLoadBy(employmentIncomeSourceCheckBox, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void confirmEmploymentStatusRetired(int employmentIndex, int occupationIndex, String workPlace, String workOrRetireHereSince) throws Exception {
        selectDropdownByIndex(employmentStatus, employmentIndex);
        selectDropdownByIndex(occupationStatus, occupationIndex);
        WebElement companyName = findElementBy(companyNameInput);
        companyName.sendKeys(workPlace);
        WebElement workHereSince = findElementBy(workedHereSinceDatePicker);
        workHereSince.sendKeys(workOrRetireHereSince);
        clickNextButton();
        waitForElementToLoadBy(incomePageTitle, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void confirmEmploymentStartDate() throws Exception {
        verifyLinkOnNewWindow("employment");
        clickElementBy(yesButtonEmploymentStartDateConfirmation,AutomationData.WAIT_TIME_30S);
        clickNextButton();
    }
    @Override
    public void setEmploymentAddress() throws Exception {
        waitForElementToLoadBy(inputField, AutomationData.WAIT_TIME_30S);
        String employmentAddressData = "155 Smith St, Winnipeg, MB R3C 1J7";
        WebElement employmentAddressInput = findElementBy(inputField);
        employmentAddressInput.sendKeys(employmentAddressData);
        //use the Xpath by index for address suggesstion selection. create a global method for this.
        WebElement choseAddress = findElementBy(addressSuggestionFirstOption);
        choseAddress.click();
        clickNextButton();
        waitForElementToLoadBy(employmentCheckBox, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void incomeSourceEmployed(String incomeAmount) throws Exception {
        verifyLinkOnNewWindow("income");
        clickElementBy(employmentCheckBox,AutomationData.WAIT_TIME_30S);
        findElementBy(incomeSourceInputField).sendKeys(incomeAmount);
        clickNextButton();
    }
    @Override
    //use incomeSourceAPDL method parameter in ApplicationFormSteps to provide any amount as input for APDL Scenario
    public void incomeSourceAPDL(String incomeAmount) throws Exception {
        verifyLinkOnNewWindow("income");
        clickElementBy(employmentCheckBox,AutomationData.WAIT_TIME_30S);
        findElementBy(incomeSourceInputField).sendKeys(incomeAmount);
        clickNextButton();
    }
    @Override
    // use incomeSourceTurnDown method parameter in ApplicationFormSteps to provide any amount as input for TurnDown Scenario
    public void incomeSourceTurnDown(String incomeAmount) throws Exception {
        verifyLinkOnNewWindow("income");
        clickElementBy(employmentCheckBox,AutomationData.WAIT_TIME_30S);
        findElementBy(incomeSourceInputField).sendKeys(incomeAmount);
        clickNextButton();
    }
    @Override
    public void incomeSourcePending() throws Exception {
        String incomePay = "48950";
        verifyLinkOnNewWindow("income");
        clickElementBy(employmentCheckBox,AutomationData.WAIT_TIME_30S);
        findElementBy(incomeSourceInputField).sendKeys(incomePay);
        clickNextButton();
        waitForElementToLoadBy(creditBureauCheckBox, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void creditBureauAuthorization() throws Exception {
        waitForPageToLoad();
        verifyLinkOnNewWindow("credit-bureau-consent");
        clickElementBy(creditBureauCheckBox,AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(nextButton, AutomationData.WAIT_TIME_30S);
        clickNextButton();
        waitForElementToLoadBy(SINPageTitle, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void socialInsuranceNumber() throws Exception {
        waitForPageToLoad();
        verifyLinkOnNewWindow("sin");
        clickNextButton();
        waitForNextPageToLoad("loans/apply/#/customer-consent");
    }
    @Override
    public void accountPurpose() throws Exception {
        waitForPageToLoad();
        verifyLinkOnNewWindow("customer-consent");
        clickElementBy(accountPurposeCheckBox,AutomationData.WAIT_TIME_30S);
        clickNextButton();
        waitForNextPageToLoad("loans/apply/#/creditor-insurance");
    }
    @Override
    public void creditProtection() throws Exception {
        waitForPageToLoad();
        verifyLinkOnNewWindow("creditor-insurance");
        clickElementBy(noButtonCreditProtection,AutomationData.WAIT_TIME_30S);
        clickNextButton();
        waitForElementToLoadBy(submitButton, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void dataValidation() throws Exception {
        scrollToElement(incomeInputFieldReviewPage);
        WebElement phoneInputReviewPage = findElementBy(phoneInputFieldReviewPage);
        String phoneNumberReviewPage = phoneInputReviewPage.getText();
        Logger.logComment("this is the value for phone number " + phoneNumberReviewPage);
        WebElement addressInputReviewPage = findElementBy(addressInputFieldReviewPage);
        String addressReviewPage = addressInputReviewPage.getText();
        Logger.logComment("this is the value for Address " + addressReviewPage);
        WebElement incomeInputReviewPage = findElementBy(incomeInputFieldReviewPage);
        String incomeReviewPage = incomeInputReviewPage.getText();
        Logger.logComment("this is the value for Income " + incomeReviewPage);
         final String streetNumber = "155";
         final String streetName = "Smith St";
         final String cityName = "Winnipeg";
         final String provinceName = "Manitoba";
         final String postalCode = "R3C 1J7";
         final String income = "67890";
         final String phoneNumber = "2044567891";
              if (!phoneNumberReviewPage.contains("(204) ") || !addressReviewPage.contains(" MB ") || !incomeReviewPage.contains("Annual full-time employment income $67,890")) {
            clickElementBy(reviewPagePhoneEdit,AutomationData.WAIT_TIME_30S);
            WebElement changePhoneNumberTo204 = findElementBy(reviewPagePhoneInput);
            changePhoneNumberTo204.clear();
            changePhoneNumberTo204.sendKeys(phoneNumber);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(reviewPageAddressEditButton,AutomationData.WAIT_TIME_30S); //change address to MB
            WebElement reviewPageStreetNumberInputField = findElementBy(reviewPageStreetNumberInput);
            WebElement reviewPageStreetNameInputField = findElementBy(reviewPageStreetNameInput);
            WebElement reviewPageUnitNumberInputField = findElementBy(reviewPageUnitNumberInput);
            WebElement reviewPageCityInputField = findElementBy(reviewPageCityInput);
            WebElement reviewPageProvinceDropdownField = findElementBy(reviewPageProvinceDropdown);
            WebElement reviewPagePostalCodeInputField = findElementBy(reviewPagePostalCodeInput);
            reviewPageStreetNumberInputField.clear();
            reviewPageStreetNameInputField.clear();
            reviewPageCityInputField.clear();
            reviewPagePostalCodeInputField.clear();
            reviewPageStreetNumberInputField.sendKeys(streetNumber);
            reviewPageStreetNameInputField.sendKeys(streetName);
            reviewPageCityInputField.sendKeys(cityName);
            reviewPageProvinceDropdownField.sendKeys(provinceName);
            reviewPagePostalCodeInputField.sendKeys(postalCode);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(reviewPageIncomeEditButton,AutomationData.WAIT_TIME_30S);
            WebElement changeIncomeReviewPageToMB = findElementBy(reviewPageIncomeInputField);//change income to 67890
            changeIncomeReviewPageToMB.clear();
            changeIncomeReviewPageToMB.sendKeys(income);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
            waitForElementToLoadBy(APDLDecisionPageTitle, AutomationData.WAIT_TIME_60S);
        }else {
                 clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
                  waitForElementToLoadBy(APDLDecisionPageTitle, AutomationData.WAIT_TIME_60S);
              }
    }
    @Override
    public void reviewPageDataValidationAPBR() throws Exception {
        scrollToElement(incomeInputFieldReviewPage);
        WebElement phoneInputReviewPage = findElementBy(phoneInputFieldReviewPage);
        String phoneNumberReviewPage = phoneInputReviewPage.getText();
        Logger.logComment("this is the value for phone number " + phoneNumberReviewPage);
        WebElement addressInputReviewPage = findElementBy(addressInputFieldReviewPage);
        String addressReviewPage = addressInputReviewPage.getText();
        Logger.logComment("this is the value for Address " + addressReviewPage);
        WebElement incomeInputReviewPage = findElementBy(incomeInputFieldReviewPage);
        String incomeReviewPage = incomeInputReviewPage.getText();
        Logger.logComment("this is the value for Income " + incomeReviewPage);
        final String streetNumber = "75";
        final String streetName = "Newlin Cres";
        final String cityName = "North York";
        final String provinceName = "Ontario";
        final String postalCode = "M3l 1x5";
        final String income = "67890";
        final String phoneNumber = "4164567891";
        if (!phoneNumberReviewPage.contains("(416) ") || !addressReviewPage.contains(" ON ") || !incomeReviewPage.contains("Annual full-time employment income $67,890")) {
            clickElementBy(reviewPagePhoneEdit,AutomationData.WAIT_TIME_30S);
            WebElement changePhoneNumberTo416 = findElementBy(reviewPagePhoneInput);
            changePhoneNumberTo416.clear();
            changePhoneNumberTo416.sendKeys(phoneNumber);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(reviewPageAddressEditButton,AutomationData.WAIT_TIME_30S); //change address to MB
            WebElement reviewPageStreetNumberInputField = findElementBy(reviewPageStreetNumberInput);
            WebElement reviewPageStreetNameInputField = findElementBy(reviewPageStreetNameInput);
            WebElement reviewPageUnitNumberInputField = findElementBy(reviewPageUnitNumberInput);
            WebElement reviewPageCityInputField = findElementBy(reviewPageCityInput);
            WebElement reviewPageProvinceDropdownField = findElementBy(reviewPageProvinceDropdown);
            WebElement reviewPagePostalCodeInputField = findElementBy(reviewPagePostalCodeInput);
            reviewPageStreetNumberInputField.clear();
            reviewPageStreetNameInputField.clear();
            reviewPageCityInputField.clear();
            reviewPagePostalCodeInputField.clear();
            reviewPageStreetNumberInputField.sendKeys(streetNumber);
            reviewPageStreetNameInputField.sendKeys(streetName);
            reviewPageCityInputField.sendKeys(cityName);
            reviewPageProvinceDropdownField.sendKeys(provinceName);
            reviewPagePostalCodeInputField.sendKeys(postalCode);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(reviewPageIncomeEditButton,AutomationData.WAIT_TIME_30S);
            WebElement changeIncomeReviewPageToON = findElementBy(reviewPageIncomeInputField);//change income to 67890
            changeIncomeReviewPageToON.clear();
            changeIncomeReviewPageToON.sendKeys(income);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
            waitForElementToLoadBy(APBRReferencePageVerificationDescriptionCopy, AutomationData.WAIT_TIME_60S);
        }else {
            clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
            waitForElementToLoadBy(APBRReferencePageVerificationDescriptionCopy, AutomationData.WAIT_TIME_60S);
        }
    }
    @Override
    public void reviewPageDataValidationPending() throws Exception {
        scrollToElement(incomeInputFieldReviewPage);
        WebElement phoneInputReviewPage = findElementBy(phoneInputFieldReviewPage);
        String phoneNumberReviewPage = phoneInputReviewPage.getText();
        Logger.logComment("this is the value for phone number " + phoneNumberReviewPage);
        WebElement addressInputReviewPage = findElementBy(addressInputFieldReviewPage);
        String addressReviewPage = addressInputReviewPage.getText();
        Logger.logComment("this is the value for Address " + addressReviewPage);
        WebElement incomeInputReviewPage = findElementBy(incomeInputFieldReviewPage);
        String incomeReviewPage = incomeInputReviewPage.getText();
        Logger.logComment("this is the value for Income " + incomeReviewPage);
        final String streetNumber = "75";
        final String streetName = "Newlin Cres";
        final String cityName = "North York";
        final String provinceName = "Ontario";
        final String postalCode = "M3l 1x5";
        final String income = "48950";
        final String phoneNumber = "4164567891";
        if (!phoneNumberReviewPage.contains("(416) ") || !addressReviewPage.contains(" ON ") || !incomeReviewPage.contains("Annual full-time employment income $48,950")) {
            clickElementBy(reviewPagePhoneEdit,AutomationData.WAIT_TIME_30S);
            WebElement changePhoneNumberTo416 = findElementBy(reviewPagePhoneInput);
            changePhoneNumberTo416.clear();
            changePhoneNumberTo416.sendKeys(phoneNumber);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(reviewPageAddressEditButton,AutomationData.WAIT_TIME_30S); //change address to MB
            WebElement reviewPageStreetNumberInputField = findElementBy(reviewPageStreetNumberInput);
            WebElement reviewPageStreetNameInputField = findElementBy(reviewPageStreetNameInput);
            WebElement reviewPageUnitNumberInputField = findElementBy(reviewPageUnitNumberInput);
            WebElement reviewPageCityInputField = findElementBy(reviewPageCityInput);
            WebElement reviewPageProvinceDropdownField = findElementBy(reviewPageProvinceDropdown);
            WebElement reviewPagePostalCodeInputField = findElementBy(reviewPagePostalCodeInput);
            reviewPageStreetNumberInputField.clear();
            reviewPageStreetNameInputField.clear();
            reviewPageCityInputField.clear();
            reviewPagePostalCodeInputField.clear();
            reviewPageStreetNumberInputField.sendKeys(streetNumber);
            reviewPageStreetNameInputField.sendKeys(streetName);
            reviewPageCityInputField.sendKeys(cityName);
            reviewPageProvinceDropdownField.sendKeys(provinceName);
            reviewPagePostalCodeInputField.sendKeys(postalCode);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(reviewPageIncomeEditButton,AutomationData.WAIT_TIME_30S);
            WebElement changeIncomeReviewPageToON = findElementBy(reviewPageIncomeInputField);//change income to 48950
            changeIncomeReviewPageToON.clear();
            changeIncomeReviewPageToON.sendKeys(income);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
            waitForElementToLoadBy(pendingDecisionPageTitle, AutomationData.WAIT_TIME_60S);
        }else {
            clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
            waitForElementToLoadBy(pendingDecisionPageTitle, AutomationData.WAIT_TIME_60S);
        }
    }
    @Override
    public void reviewPageDataValidationTurnDown() throws Exception {
        scrollToElement(incomeInputFieldReviewPage);
        WebElement phoneInputReviewPage = findElementBy(phoneInputFieldReviewPage);
        String phoneNumberReviewPage = phoneInputReviewPage.getText();
        Logger.logComment("this is the value for phone number " + phoneNumberReviewPage);
        WebElement addressInputReviewPage = findElementBy(addressInputFieldReviewPage);
        String addressReviewPage = addressInputReviewPage.getText();
        Logger.logComment("this is the value for Address " + addressReviewPage);
        WebElement incomeInputReviewPage = findElementBy(incomeInputFieldReviewPage);
        String incomeReviewPage = incomeInputReviewPage.getText();
        Logger.logComment("this is the value for Income " + incomeReviewPage);
        final String streetNumber = "75";
        final String streetName = "Newlin Cres";
        final String cityName = "North York";
        final String provinceName = "Ontario";
        final String postalCode = "M3l 1x5";
        final String income = "1200";
        final String phoneNumber = "4164567891";
        if (!phoneNumberReviewPage.contains("(416) ") || !addressReviewPage.contains(" ON ") || !incomeReviewPage.contains("Annual full-time employment income $1,200")) {
            clickElementBy(reviewPagePhoneEdit,AutomationData.WAIT_TIME_30S);
            WebElement changePhoneNumberTo416 = findElementBy(reviewPagePhoneInput);
            changePhoneNumberTo416.clear();
            changePhoneNumberTo416.sendKeys(phoneNumber);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(reviewPageAddressEditButton,AutomationData.WAIT_TIME_30S); //change address to MB
            WebElement reviewPageStreetNumberInputField = findElementBy(reviewPageStreetNumberInput);
            WebElement reviewPageStreetNameInputField = findElementBy(reviewPageStreetNameInput);
            WebElement reviewPageUnitNumberInputField = findElementBy(reviewPageUnitNumberInput);
            WebElement reviewPageCityInputField = findElementBy(reviewPageCityInput);
            WebElement reviewPageProvinceDropdownField = findElementBy(reviewPageProvinceDropdown);
            WebElement reviewPagePostalCodeInputField = findElementBy(reviewPagePostalCodeInput);
            reviewPageStreetNumberInputField.clear();
            reviewPageStreetNameInputField.clear();
            reviewPageCityInputField.clear();
            reviewPagePostalCodeInputField.clear();
            reviewPageStreetNumberInputField.sendKeys(streetNumber);
            reviewPageStreetNameInputField.sendKeys(streetName);
            reviewPageCityInputField.sendKeys(cityName);
            reviewPageProvinceDropdownField.sendKeys(provinceName);
            reviewPagePostalCodeInputField.sendKeys(postalCode);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(reviewPageIncomeEditButton,AutomationData.WAIT_TIME_30S);
            WebElement changeIncomeReviewPageToON = findElementBy(reviewPageIncomeInputField);//change income to 67890
            changeIncomeReviewPageToON.clear();
            changeIncomeReviewPageToON.sendKeys(income);
            clickElementBy(updateButton,AutomationData.WAIT_TIME_30S);
            clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
            waitForElementToLoadBy(turnDownText, AutomationData.WAIT_TIME_60S);
        }else {
            clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
            waitForElementToLoadBy(turnDownText, AutomationData.WAIT_TIME_60S);
        }
    }
    @Override
    public void reviewPageForAPDL() throws Exception {
        verifyLinkOnNewWindow("review");
        final String phoneNumbr = "2044567891";
        clickElementBy(phoneEditReviewPage,AutomationData.WAIT_TIME_30S);
        WebElement phoneNumber = findElementBy(phoneInput);
        phoneNumber.sendKeys(phoneNumbr);
        updateButton();
        clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(APDLReferencePageVerifyByDescriptionCopy, AutomationData.WAIT_TIME_60S);
    }
    @Override
    public void reviewPageNoChange() throws Exception {
        verifyLinkOnNewWindow("review");
        clickElementBy(submitButton,AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(APDLReferencePageVerifyByDescriptionCopy, AutomationData.WAIT_TIME_60S);
    }
    @Override
    public void verifyApprovedDigital() throws Exception {
        verifyElementText(approvedDigitalTitle, LocaleWeb.DLOC.approvedDigitalTitle);
        verifyElementExist(APDLAcceptButton);
        verifyElementExist(APDLDeclineButton);
        verifyElementExist(APDLTermsAndCondition);
    }
    @Override
    public void approvedDigitalAccept() throws Exception {
        clickElementBy(APDLTermsAndCondition, AutomationData.WAIT_TIME_30S);
        clickElementBy(APDLAcceptButton,AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(APDLReferenceNumber, AutomationData.WAIT_TIME_60S);
    }
    @Override
    public void approvedDigitalDecline() throws Exception {
        clickElementBy(APDLDeclineButton,AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(declinePageAbandonCheckBoxHigherLimit, AutomationData.WAIT_TIME_30S);
        clickElementBy(declinePageAbandonCheckBoxHigherLimit,AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(declinePageAbandonCheckBoxLowerInterestRate, AutomationData.WAIT_TIME_30S);
        clickElementBy(declinePageAbandonCheckBoxLowerInterestRate,AutomationData.WAIT_TIME_30S);
        clickElementBy(declinePageAbandonCheckBoxBetterOffer,AutomationData.WAIT_TIME_30S);
        clickElementBy(declinePageAbandonCheckBoxDontNeedLOC,AutomationData.WAIT_TIME_30S);
        clickElementBy(declinePageAbandonCheckBoxOther,AutomationData.WAIT_TIME_30S);
        clickElementBy(exitButton,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void verifyAPDLIsComplete() throws Exception{
        verifyElementText(APDLReferenceNumber, LocaleWeb.DLOC.APDLReferenceNumber);
        verifyElementText(APDLReferencePageVerifyByDescriptionCopy, LocaleWeb.DLOC.APDLReferencePageVerifyByDescriptionCopy);
        waitForElementToLoadBy(allDoneButton,AutomationData.WAIT_TIME_30S);
        clickElementBy(allDoneButton,AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(BMOLogoPersonalPage,AutomationData.WAIT_TIME_30S);
       // waitForElementToLoadBy(BMOMainPageLogo, 30);
        String getURL = getWebURL();
        if(getURL.contains("https://www.bmo.com/main/personal/")) {
            verifyUserHasExitedDLOCApplication();
        }
    }
    @Override
    //Note: verifying the user is redirected to BMO main page when exiting the Application
    public void verifyUserHasExitedDLOCApplication() throws Exception {
        waitForElementToLoadBy(mainPageNotSureQuestion, AutomationData.WAIT_TIME_30S);
        verifyElementText(mainPageNotSureQuestion, LocaleWeb.DLOC.mainPageNotSureWhereToBeginText);
        verifyElementExist(bankAccountsHelpInfo);
        verifyElementExist(investmentsHelpInfo);
        verifyElementExist(creditCardHelpInfo);
    }
    @Override
    public void verifyTurnDownPage() throws Exception{
        verifyElementText(turnDownText, LocaleWeb.DLOC.turnDownText);
        verifyElementText(creditImproveLink, LocaleWeb.DLOC.creditImproveLink);
        clickElementBy(creditImproveLink,AutomationData.WAIT_TIME_30S);
        navigateToTab("https://www.bmo.com/main/personal/credit-cards/credit-card-faqs?target=_system");
        verifyElementText(BMOCreditCardFAQs, LocaleWeb.DLOC.BMOCreditCardFAQs);
        navigateToTab("turndown-decision");
        clickElementBy(backToBMOButton,AutomationData.WAIT_TIME_30S);
        verifyUserHasExitedDLOCApplication();
    }
    @Override
    public void verifyAPBRDecisionPageAndExit() throws Exception {
        verifyLinkOnNewWindow("loc-agreement-branch");
        verifyElementText(APBRReferencePageVerificationDescriptionCopy, LocaleWeb.DLOC.APBRReferencePageVerificationDescriptionCopy);
        verifyElementText(APBRReferencePageVerificationIDCopy, LocaleWeb.DLOC.APBRReferencePageVerificationIDCopy);
        verifyElementText(APBRDecisionPageIDChecklist, LocaleWeb.DLOC.APBRDecisionPageIDChecklist1);
        verifyElementText(APBRDecisionPageIDChecklist, LocaleWeb.DLOC.APBRDecisionPageIDChecklistText2);
        verifyElementText(APBRDecisionPageIDChecklist, LocaleWeb.DLOC.APBRDecisionPageIDChecklistText3);
        clickElementBy(exitButton,AutomationData.WAIT_TIME_30S);
        verifyUserHasExitedDLOCApplication();
    }
    @Override
    public void clickPAPLOCBannerContinue() throws Exception {
        shadowDomFindAndClickElementBy(rootElementPAPLOC, continueButtonOfferBannerShadowElement);
        waitForNewLinkAndNavigateToIt(PAPLOCProductInfoPageTitle, 2);
        waitForElementToLoadBy(continueButtonPAPLOC, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void clickContinueOnProductInfoPagePAPLOC() throws Exception {
        verifyElementText(PAPLOCProductInfoPageTitle, LocaleWeb.DLOC.PAPLOCProductInfoPageTitle);
        clickElementBy(continueButtonPAPLOC,AutomationData.WAIT_TIME_30S);
    }
    @Override
     public void confirmPAPLOCTermsAndCondition() throws Exception{
        clickElementBy(PAPLOCTermsAndConCheckbox,AutomationData.WAIT_TIME_30S);
        clickElementBy(PAPLOCContinueButton,AutomationData.WAIT_TIME_30S);
     }
    @Override
     public void reviewPagePAPLOCLiveHereSince() throws Exception {
        String dateData = "122020";
        clickElementBy(reviewPageLivedHereSinceEditButton,AutomationData.WAIT_TIME_30S);
        WebElement liveHereSinceReview = findElementBy(PAPLOCLiveHereSince);
        liveHereSinceReview.sendKeys(dateData);
        updateButton();
     }
    @Override
    public void reviewPagePAPLOCWorkAddress() throws Exception {
        String workAddressPAPLOC = "6700 Raymond Ave, Windsor, ON, N8S 2A1";
        clickElementBy(reviewPageWorkAddressEditButton,AutomationData.WAIT_TIME_30S);
        WebElement workAddressReview = findElementBy(workAddressPAPLOCInputfield);
        workAddressReview.sendKeys(workAddressPAPLOC);
        clickElementBy(addressFirstOption,AutomationData.WAIT_TIME_30S);
        updateButton();
    }
    @Override
    public void optionalInsurancePAPLOC() throws Exception {
        clickElementBy(noButtonOptionalInsurance,AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(submitButtonPAPLOC,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void verifyPAPLOCApprovedDecisionPage() throws Exception{
        verifyElementExist(PAPLOCApprovedDecisionPageIllustration);
        verifyElementText(PAPLOCDecisionPageCopy, LocaleWeb.DLOC.PAPLOCdecisionPageCopy);
        verifyElementText(PAPLOCDecisionPageReferenceCopy, LocaleWeb.DLOC.PAPLOCdecisionPageReferenceCopy);
        clickElementBy(PAPLOCDecisionPageAllDoneButton,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void populatePAPLOCReviewPageAddress() throws Exception {
        String addressPAPLOC = "6700 Raymond Ave, Windsor, ON, N8S 2A1";
        clickElementBy(PAPLOCReviewPageCurrentAddressEditButton,AutomationData.WAIT_TIME_30S);
        WebElement PAPLOCAddressReview = findElementBy(addressPAPLOCInputfield);
        PAPLOCAddressReview.sendKeys(addressPAPLOC);
        clickElementBy(addressFirstOption,AutomationData.WAIT_TIME_30S);
        updateButton();
    }
    @Override
    public void  validatePendingDecisionFormPage() throws Exception {
        verifyElementText(pendingDecisionPageTitle, LocaleWeb.DLOC.pendingDecisionPageTitle);
        verifyElementText(pendingDecisionPageTechnicalIssueCopy, LocaleWeb.DLOC.pendingDecisionPageTechnicalIssueCopy);
        clickElementBy(exitButtonPendingDecisionPage,AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(mainPageNotSureQuestion,AutomationData.WAIT_TIME_30S);
        verifyUserHasExitedDLOCApplication();
    }
    @Override
    public void verifyIneligibleDecisionPage() throws Exception {
        verifyLinkOnNewWindow("ineligible");
        verifyElementText(ineligiblePageTitle, LocaleWeb.DLOC.ineligiblePageTitle);
        verifyElementText(ineligibleMessage, LocaleWeb.DLOC.ineligibleMessage);
        waitForElementToLoadBy(ineligiblePageExitButton, AutomationData.WAIT_TIME_30S);
        clickElementBy(ineligiblePageExitButton,AutomationData.WAIT_TIME_30S);
        scrollToElement(mainPageNotSureQuestion);
        waitForElementToLoadBy(mainPageNotSureQuestion, AutomationData.WAIT_TIME_30S);
        verifyElementExist(mainPageNotSureQuestion);
    }
    @Override
    public void clickPACLIBannerContinue() throws Exception {
        shadowDomFindAndClickElementBy(rootElementCLI,continueButtonOfferBannerShadowElement);
        waitForNewLinkAndNavigateToIt(applyNowButton, 2);
        waitForElementToLoadBy(CLIProductInfoTitle, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void PACLIProductInfoPage() throws Exception {
        verifyElementText(CLIProductInfoTitle, LocaleWeb.PACLI.PACLIProductInfoTitle);
        waitForElementToLoadBy(CLIProductInfoDescription, AutomationData.WAIT_TIME_30S);
        verifyElementText(CLIProductInfoDescription, LocaleWeb.PACLI.PACLIProductInfoDescription);
        waitForElementToLoadBy(CLIProductInfoPageOfferDate, AutomationData.WAIT_TIME_30S);
        verifyElementText(CLIProductInfoPageOfferDate, LocaleWeb.PACLI.PACLIProductInfoPageOfferDate);
        waitForElementToLoadBy(CLIProductInfoContinueButton, AutomationData.WAIT_TIME_30S);
        clickElementBy(CLIProductInfoContinueButton,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void PACLITermsAndConditionPage() throws Exception {
        navigateToTab("loc-agreement-approved");
        waitForElementToLoadBy(CLITermsAndConditionsCheckBox,AutomationData.WAIT_TIME_30S);
        clickElementBy(CLITermsAndConditionsCheckBox,AutomationData.WAIT_TIME_30S);
        verifyElementText(PACLITermsAndConditionTitle, LocaleWeb.PACLI.PACLITermsAndConditionTitle);
        verifyElementText(PACLITermsAndConditionDescription, LocaleWeb.PACLI.PACLITermsAndConditionDescription);
        clickElementBy(CLITermsAndConditionContinueButton, AutomationData.WAIT_TIME_30S);
    }
    public void PACLIPhoneInput() throws Exception{
        final String PACLIPhoneNumber = "6472349098";
        clickElementBy(PACLIPhoneEditButton, AutomationData.WAIT_TIME_30S);
        WebElement phoneNumber = findElementBy(CLIPhoneInputField);
        phoneNumber.sendKeys(PACLIPhoneNumber);
        clickElementBy(CLIPhoneUpdateButton, AutomationData.WAIT_TIME_30S);
        clickElementBy(CLILiveHereSinceEditButton, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void PACLILiveHereSinceDate() throws Exception{
        final String PACLILiveHereSinceDate = "122020";
        WebElement liveHereSinceDate = findElementBy(CLILiveHereSinceDateInputField);
        liveHereSinceDate.sendKeys(PACLILiveHereSinceDate);
        clickElementBy(CLILiveHereSinceDateUpdateButton, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void RACLIProductInfoPage() throws Exception {
        verifyElementText(CLIProductInfoTitle, LocaleWeb.RACLI.RACLIProductInfoTitle);
        waitForElementToLoadBy(CLIProductInfoDescription, AutomationData.WAIT_TIME_30S);
        verifyElementText(CLIProductInfoDescription, LocaleWeb.RACLI.RACLIProductInfoDescription);
        waitForElementToLoadBy(CLIProductInfoPageOfferDate, AutomationData.WAIT_TIME_30S);
        verifyElementText(CLIProductInfoPageOfferDate, LocaleWeb.RACLI.RACLIProductInfoPageOfferDate);
        waitForElementToLoadBy(CLIProductInfoContinueButton, AutomationData.WAIT_TIME_30S);
        clickElementBy(CLIProductInfoContinueButton,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void RACLIApplicationLinkVisitBranch() throws Exception{
        clickElementBy(RACLIApplicationLink, AutomationData.WAIT_TIME_30S);
        clickElementBy(RACLIIncreaseCreditLimitLink, AutomationData.WAIT_TIME_60S);
        waitForNewLinkAndNavigateToIt(RACLIVisitBranchPageTitle, 2);
    }
    @Override
    public void RACLIApplicationLink() throws Exception{
        clickElementBy(RACLIApplicationLink, AutomationData.WAIT_TIME_30S);
        clickElementBy(RACLIIncreaseCreditLimitLink, AutomationData.WAIT_TIME_60S);
        waitForNewLinkAndNavigateToIt(CLIProductInfoDescription, 2);
    }
    @Override
    public void RACLIVisitBranchVerification() throws Exception{
        verifyElementText(RACLIVisitBranchPageTitle, LocaleWeb.RACLI.RACLIVisitBranchTitle);
        verifyElementText(RACLIVisitBranchPageDescription, LocaleWeb.RACLI.RACLIVisitBranchDescription);
    }
    @Override
    public void RACLIOptionalInsuranceVerification() throws Exception {
        verifyElementText(RACLIOptionalInsuranceTitle, LocaleWeb.RACLI.RACLIOptionalInsuranceTitle);
        verifyElementText(RACLIOptionalInsuranceTitle, LocaleWeb.RACLI.RACLIOptionalInsuranceDescription);
    }
}

