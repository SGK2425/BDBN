package com.quantum.steps.ui.orderCheque;

import com.quantum.interfaces.OrderChequeInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.profileReview.BOS_GetProfileInfo;
import com.quantum.steps.ui.globals.freddy.*;
import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.testng.Assert.*;
import static org.testng.Assert.assertTrue;

public abstract class OrderChequeBase extends PageObject_Base implements OrderChequeInterface {

    protected ThreadLocal<List<String>> acctList = new ThreadLocal<>();
    protected ThreadLocal<String> addressToBeValidated = new ThreadLocal<>();
    protected ThreadLocal<String> phoneToBeValidated = new ThreadLocal<>();
    protected ThreadLocal<String> firstName = new ThreadLocal<>();
    protected ThreadLocal<String> lastName = new ThreadLocal<>();
    protected ThreadLocal<String> firstNameAdditional = new ThreadLocal<>();
    protected ThreadLocal<String> lastNameAdditional = new ThreadLocal<>();
    protected ThreadLocal<String> notAllowedCharacter = new ThreadLocal<>();
    protected ThreadLocal<String> accountSelected = new ThreadLocal<>();
    protected ThreadLocal<String> titleSelected = new ThreadLocal<>();
    protected ThreadLocal<String> windowHandle = new ThreadLocal<>();

    protected ThreadLocal<String> initial = new ThreadLocal<>();

    private OverlayBanner ob = null;
    private final By orderChequeMainContentBy = By.id("mainContent");
    private final By orderChequeMainContentBankServicesBy = By.id("order-cheques-step1");

    private final By orderChequeCardHeaderBy = By.xpath("//*[contains(@id,'manage-account-order-cheques-card-header')]");
    private final By orderChequeCardHeaderBankServicesBy = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.OrderCheque.orderChequeBankServicesTitleTXT));
    private final By orderChequeCardBodyBy = By.xpath("//*[contains(@id,'manage-account-order-cheques-card-content')]");
    private final By orderChequeCardBodyBankServicesBy = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.OrderCheque.orderChequeBankServicesBodyTXT));

    //page1
    //header
    private final By orderChequePage1 = By.id("order-cheques-step1");
    private final By orderChequePage1HeaderBy = By.id("order-cheques-step1-takeover-title");
    private final By orderChequePage1Step1LabelBy = By.id("order-cheques-step1-takeover-stepper-step-label");
    private final By orderChequePage1Step1DetailsBy = By.id("order-cheques-step1-takeover-stepper-step-name");
    private final By orderChequePage1Step1Stepper1By = By.id("order-cheques-step1-takeover-stepper-1-stepper-item");
    private final By orderChequePage1Step1Stepper2By = By.id("order-cheques-step1-takeover-stepper-2-stepper-item");
    private final By orderChequePage1TakeOverSeparatorBy = By.xpath(".//*[@class='takeover-separator']");


    // body
    private final By orderChequePage1BodyBy = By.xpath("//*[@class='takeover-body']");
    private final By orderChequePage1BodyTitle1By = By.xpath(".//*[@class='mb-16p fdc-body1']");
    private final By orderChequePage1BodyTitle2By = By.xpath(".//*[@class='mb-16p fdc-body1']/following-sibling::div[@class='fdc-body1']");
    private final By orderChequePage1BodyAllFieldsBy = By.xpath(".//*[@class='mb-16p fdc-body2 granite']");
    private final By orderChequePage1BodyYourAccountBy = By.xpath(".//*[@class='fdc-title1 mb-8p']");
    private final By orderChequePage1BodyYourAccountSelectTextBy = By.xpath(".//fdc-dropdown[@formcontrolname='account']//*[@class='form-field__label ng-star-inserted']");
    private final By orderChequePage1BodyYourAccountFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='account']");
    private final By orderChequePage1BodyYourAccountFDCSelectDropDownBy = By.xpath(".//*[@class='select']");

    private final By orderChequePage1BodyYourNameBy = By.xpath(String.format(".//*[@class='fdc-title1 mb-8p ng-star-inserted' and contains(text(), '%s')]",
            LocaleWeb.OrderCheque.orderChequePage1BodyYourNameTXT));
    private final By orderChequePage1BodyYourNameTitleBy = By.xpath(".//*[@class='form-field__label ng-star-inserted']");
    private final By orderChequePage1BodyYourNameFDCBy = By.xpath(".//fdc-dropdown[@formcontrolname='title']");
    private final By orderChequePage1BodyYourNameFDCSelectDropDownBy = By.xpath(".//*[@class='select']");

    private final By orderChequePage1BodyFirstNameFDCBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//preceding::fdc-input[@formcontrolname='firstName']");
    private final By orderChequePage1BodyFirstNameLabelBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//preceding::fdc-input[@formcontrolname='firstName']//*[@class='form-field__label ng-star-inserted']");
    private final By orderChequePage1BodyFirstNameInputBy = By.xpath(".//input");
    private final By orderChequePage1BodyFirstNameInputErrorBy = By.xpath(".//fdc-inline-error//span");

    private final By orderChequePage1BodyInitialFDCBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//preceding::fdc-input[@formcontrolname='initial']");
    private final By orderChequePage1BodyInitialLabelBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//preceding::fdc-input[@formcontrolname='initial']//*[@class='form-field__label ng-star-inserted']");
    private final By orderChequePage1BodyInitialInputBy = By.xpath(".//input");
    private final By orderChequePage1BodyInitialInputErrorBy = By.xpath(".//fdc-inline-error//span");

    private final By orderChequePage1BodyLastNameFDCBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//preceding::fdc-input[@formcontrolname='lastName']");
    private final By orderChequePage1BodyLastNameLabelBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//preceding::fdc-input[@formcontrolname='lastName']//*[@class='form-field__label ng-star-inserted']");
    private final By orderChequePage1BodyLastNameInputBy = By.xpath(".//input");
    private final By orderChequePage1BodyLastNameInputErrorBy = By.xpath(".//fdc-inline-error//span");

    private final By orderChequePage1BodyAddRemoveAnAdditionalNameBy = By.xpath(".//button[@class='mercury no-print tertiary micro']");

    private final By orderChequePage1BodyAdditionalNameLabelBy = By.xpath(String.format(".//*[@class='fdc-title1 mb-8p ng-star-inserted' and contains(text(), '%s')]",
            LocaleWeb.OrderCheque.orderChequePage1AddAnAdditionalNameLabelTXT));
    private final By orderChequePage1BodyAdditionalPleaseNoteLabelBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']");
    private final By orderChequePage1BodyAdditionalAllFieldsLabelBy = By.xpath(".//*[@class='mb-16p fdc-body2 granite ng-star-inserted']");
    private final By orderChequePage1BodyAdditionalTitleLabelBy = By.xpath(String.format(".//*[@class='mb-16p ng-star-inserted']/following-sibling::div//*[@class='form-field__label ng-star-inserted' and contains(text(),'%s')]",
            LocaleWeb.OrderCheque.orderChequePage1BodyYourNameTitleTXT));

    private final By orderChequePage1BodyAdditionalNameFDCSelectBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//following-sibling::div//fdc-dropdown[@formcontrolname='title']");
    private final By orderChequePage1BodyAdditionalNameFDCSelectDropDownBy = By.xpath(".//*[@class='select']");

    private final By orderChequePage1BodyAdditionalFirstNameFDCBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//following-sibling::div//fdc-input[@formcontrolname='firstName']");
    private final By orderChequePage1BodyAdditionalFirstNameLabelBy = By.xpath(".//*[@class='form-field__label ng-star-inserted']");
    private final By orderChequePage1BodyAdditionalFirstNameInputBy = By.xpath(".//input");
    private final By orderChequePage1BodyAdditionalFirstNameInputErrorBy = By.xpath(".//fdc-inline-error//span");

    private final By orderChequePage1BodyAdditionalInitialFDCBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//following-sibling::div//fdc-input[@formcontrolname='initial']");
    private final By orderChequePage1BodyAdditionalInitialLabelBy = By.xpath(".//*[@class='form-field__label ng-star-inserted']");
    private final By orderChequePage1BodyAdditionalInitialInputBy = By.xpath(".//input");
    private final By orderChequePage1BodyAdditionalInitialInputErrorBy = By.xpath(".//fdc-inline-error//span");

    private final By orderChequePage1BodyAdditionalLastNameFDCBy = By.xpath(".//*[@class='mb-16p ng-star-inserted']//following-sibling::div//fdc-input[@formcontrolname='lastName']");
    private final By orderChequePage1BodyAdditionalLastNameLabelBy = By.xpath(".//*[@class='form-field__label ng-star-inserted']");
    private final By orderChequePage1BodyAdditionalLastNameInputBy = By.xpath(".//input");
    private final By orderChequePage1BodyAdditionalLastNameInputErrorBy = By.xpath(".//fdc-inline-error//span");

    private final By orderChequePage1BodyYourContactInfoBy = By.xpath(".//*[@class='fdc-title1 mt-32p mb-8p']");
    private final By orderChequePage1BodyYourContactInfoAddressBy = By.xpath(".//*[@class='fdc-body1 mb-8p ng-star-inserted']");
    private final By orderChequePage1BodyYourContactInfoPhoneBy = By.xpath(".//*[@class='fdc-body1 ng-star-inserted']");

    private final By orderChequePage1BodyNeedToUpdateYourAddressBy = By.xpath(".//*[@class='fdc-subtitle1']");
    private final By orderChequePage1BodyNeedToUpdateYourAddressPersonalDetailsBy = By.xpath(".//*[@class='fdc-subtitle1']/following-sibling::p[@class='fdc-body1']");

    private final By orderChequePage1BodyInfoBarBy = By.xpath(".//*[@class='info-bar__left-rail ng-star-inserted']");
    private final By orderChequePage1BodyBottomTakeOverSeparatorBy = By.xpath(".//*[@class='takeover-separator ng-star-inserted']");

    private final By orderChequePage1BodyCancelBtnBy = By.id("order-cheques-step1-takeover-bottom-link-text");
    private final By orderChequePage1BodyContinueBtnBy = By.id("order-cheques-step1-takeover-primary-button-text");

    //overlay Banner
    private final By orderChequePage1OverlayBannerBy = By.xpath("//fdc-overlay");
    private final By orderChequePage1OverlayBannerHeaderBy = By.id("order-cheques-step1-takeover-banner-banner-header");
    private final By orderChequePage1OverlayBannerBodyBy = By.xpath(".//*[@class='dismiss-body fdc-body1']");
    private final By orderChequePage1OverlayBannerLeaveBtnBy = By.id("order-cheques-step1-takeover-banner-primary-button");
    private final By orderChequePage1OverlayBannerStayBtnBy = By.id("order-cheques-step1-takeover-banner-secondary-button");

    // your info link
    private final By orderChequePage1YourInfoBy = By.xpath(String.format("//*[@class='ng-star-inserted' and contains(text(),'%s')]", LocaleWeb.OrderCheque.orderChequePage1YourInfoTXT));

    // banners
    private final By yellowBanner = By.id("order-cheque-ineligible-warning");
    private final By yellowBannerTitle = By.xpath(".//*[@class='fdc-body2 bold ng-star-inserted']");
    private final By yellowBannerBody = By.xpath(".//*[@class='fdc-body2 ng-star-inserted']");
    private final By yellowBannerIcon = By.xpath(".//*[@class='icon notification-icon medium warning-yellow']");
    private final By yellowBannerLink = By.xpath(".//a");

    private final By blueBanner = By.id("order-cheque-physical-address-info");
    private final By blueBannerTitle = By.xpath(".//*[@class='slate']");
    private final By blueBannerIcon = By.xpath(".//*[@class='icon notification-icon medium info-blue']");


    // page 2
    // header
    private final By orderChequePage2 = By.id("order-cheques-step2");
    private final By orderChequePage2HeaderBy = By.id("order-cheques-step2-takeover-title");
    private final By orderChequePage2Step2LabelBy = By.id("order-cheques-step2-takeover-stepper-step-label");
    private final By orderChequePage2Step2DetailsBy = By.id("order-cheques-step2-takeover-stepper-step-name");
    private final By orderChequePage2Step2Stepper1By = By.id("order-cheques-step2-takeover-stepper-1-stepper-item");
    private final By orderChequePage2Step2Stepper2By = By.id("order-cheques-step2-takeover-stepper-2-stepper-item");
    private final By orderChequePage2TakeOverSeparatorBy = By.xpath(".//*[@class='takeover-separator']");

    // body
    private final By orderChequePage2YourAcctLabelBy = By.xpath(".//*[@class='fdc-title1 mb-16p']");
    private final By orderChequePage2YourNameLabelBy = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.OrderCheque.orderChequePage1BodyYourNameTXT));
    private final By orderChequePage2EnteredBy = By.xpath(".//*[@class='mt-40p mb-56p ng-star-inserted']//p[@class='fdc-body1 ng-star-inserted']");

    private final By orderChequePage2AdditionalNameLabelBy = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.OrderCheque.orderChequeCardBody2AdditionalNameTXT));
    private final By orderChequePage2ContactInfoLabelBy = By.xpath(".//*[@class='fdc-title1 mt-32p mb-8p']");
    private final By orderChequePage2AddressBy = By.xpath(".//*[@class='fdc-body1 mb-8p ng-star-inserted']");
    private final By orderChequePage2OtherImportantBy = By.xpath(".//*[@class='fdc-subtitle1']");
    private final By orderChequePage2PleaseNoteBy = By.xpath(".//*[@class='fdc-body1']");


    // buttons
    private final By orderChequePage2EditBtnBy = By.id("order-cheques-step2takeover-secondary-button-text");
    private final By orderChequePage2CancelBtnBy = By.id("order-cheques-step2-takeover-bottom-link-text");
    private final By orderChequePage2ContinueBtnBy = By.id("order-cheques-step2-takeover-primary-button-text");

    public String getAddressToBeValidated() {
        return this.addressToBeValidated.get();
    }

    public void setAddressToBeValidated(String addressToBeStored) {
        this.addressToBeValidated.set(addressToBeStored);
    }

    public String getPhoneToBeValidated() {
        return this.phoneToBeValidated.get();
    }

    public void setPhoneToBeValidated(String phoneToBeStored) {
        this.phoneToBeValidated.set(phoneToBeStored);
    }

    public String getFirstName() {
        return this.firstName.get();
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public String getLastName() {
        return this.lastName.get();
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public String getFirstNameAdditional() {
        return this.firstNameAdditional.get();
    }

    public void setFirstNameAdditional(String firstNameAdditional) {
        this.firstNameAdditional.set(firstNameAdditional);
    }

    public String getLastNameAdditional() {
        return this.lastNameAdditional.get();
    }

    public void setLastNameAdditional(String lastNameAdditional) {
        this.lastNameAdditional.set(lastNameAdditional);
    }

    public String getNotAllowedCharacter() {
        return this.notAllowedCharacter.get();
    }

    public void setNotAllowedCharacter(String notAllowedCharacter) {
        this.notAllowedCharacter.set(notAllowedCharacter);
    }

    public String getInitial() {
        return this.initial.get();
    }

    public void setInitial(String initial) {
        this.initial.set(initial);
    }

    public List<String> getAcctList() {
        return this.acctList.get();
    }

    public void setAcctList(List<String> acctList) {
        this.acctList.set(acctList);
    }

    public String getAccountSelected() {
        return this.accountSelected.get();
    }

    public void setAccountSelected(String accountSelected) {
        this.accountSelected.set(accountSelected);
    }

    public String getTitleSelected() {
        return this.titleSelected.get();
    }

    public void setTitleSelected(String titleSelected) {
        this.titleSelected.set(titleSelected);
    }

    public String getWindowHandle() {
        return this.windowHandle.get();
    }

    public void setWindowHandle(String windowHandle) {
        this.windowHandle.set(windowHandle);
    }

    protected String getOrderChequePhone() throws Exception {
        HashMap response;
        HashMap phoneInfo;
        String phoneNumber;
        StringBuilder orderChequePhone = new StringBuilder();
        response = BOS_GetProfileInfo.getPhonesFromProfileInfo();
        if (!response.get(AutomationData.ProfileCustomerPhones.cellPhone).equals("")) {
            phoneInfo = (HashMap) response.get(AutomationData.ProfileCustomerPhones.cellPhone);
            phoneNumber = phoneInfo.get(AutomationData.ProfileCustomerPhones.number).toString();
            if (phoneNumber.isEmpty()){
                phoneInfo = (HashMap) response.get(AutomationData.ProfileCustomerPhones.homePhone);
                phoneNumber = phoneInfo.get(AutomationData.ProfileCustomerPhones.number).toString();
            }
            orderChequePhone
                    .append("(")
                    .append(phoneInfo.get(AutomationData.ProfileCustomerPhones.areaCode))
                    .append(")")
                    .append(phoneNumber, 0, 3)
                    .append("-")
                    .append(phoneNumber, 3, 7);

        } else {
            if (!response.get(AutomationData.ProfileCustomerPhones.homePhone).equals("")) {
                phoneInfo = (HashMap) response.get(AutomationData.ProfileCustomerPhones.homePhone);
                phoneNumber = phoneInfo.get(AutomationData.ProfileCustomerPhones.number).toString();
                orderChequePhone
                        .append("(")
                        .append(phoneInfo.get(AutomationData.ProfileCustomerPhones.areaCode))
                        .append(")")
                        .append(phoneNumber, 0, 3)
                        .append("-")
                        .append(phoneNumber, 3, 7);
            } else {
                if (!response.get(AutomationData.ProfileCustomerPhones.businessPhone).equals("")) {
                    phoneInfo = (HashMap) response.get(AutomationData.ProfileCustomerPhones.businessPhone);
                    phoneNumber = phoneInfo.get(AutomationData.ProfileCustomerPhones.number).toString();
                    orderChequePhone
                            .append("(")
                            .append(phoneInfo.get(AutomationData.ProfileCustomerPhones.areaCode))
                            .append(")")
                            .append(phoneNumber, 0, 3)
                            .append("-")
                            .append(phoneNumber, 3, 7);
                }
            }
        }
        return orderChequePhone.toString();
    }

    @Override
    public void setupExecutionData() throws Exception {
        setAcctList(BOS_Base.getAcctList(AutomationData.ACCT_DROPDOWN_LIST.ORDERCHEQUES));
        setAddressToBeValidated(common.getAddressFromProfile().replaceAll("\\n", " "));
        setPhoneToBeValidated(getOrderChequePhone());
        String user = AutomationData.randomDataGenerator("personName");
        String userAdditional = AutomationData.randomDataGenerator("personName");
        String[] userArr = user.split("\\|");
        String[] userAdditionalArr = userAdditional.split("\\|");
        setFirstName(userArr[0]);
        setInitial(userArr[1]);
        setLastName(userArr[2]);
        setFirstNameAdditional(userAdditionalArr[0]);
        setLastNameAdditional(userAdditionalArr[2]);
        setNotAllowedCharacter("/");
    }

    @Override
    public void userValidateAndClickOnOrderCheque() throws Exception {
        WebElement orderChequeCardHeaderElement = getElementChainedByAndTime(orderChequeMainContentBy, orderChequeCardHeaderBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequeCardBodyElement = getElementChainedByAndTime(orderChequeMainContentBy, orderChequeCardBodyBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequeCardHeaderElement, LocaleWeb.OrderCheque.orderChequeCardHeaderTXT, true);
        verifyInnerText(orderChequeCardBodyElement, LocaleWeb.OrderCheque.orderChequeCardBodyTXT, true);
        orderChequeCardHeaderElement.click();
    }

    @Override
    public void validateOrderChequePageHeader() throws Exception {
        WebElement orderChequePage1HeaderElement = getElementChainedByAndTime(orderChequePage1, orderChequePage1HeaderBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1Step1LabelElement = getElementChainedByAndTime(orderChequePage1, orderChequePage1Step1LabelBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1Step1DetailsElement = getElementChainedByAndTime(orderChequePage1, orderChequePage1Step1DetailsBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1Step1Stepper1Element = getElementChainedByAndTime(orderChequePage1, orderChequePage1Step1Stepper1By,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1Step1Stepper2Element = getElementChainedByAndTime(orderChequePage1, orderChequePage1Step1Stepper2By,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1TakeOverSeparatorElement = getElementChainedByAndTime(orderChequePage1, orderChequePage1TakeOverSeparatorBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1HeaderElement, LocaleWeb.OrderCheque.orderChequeCardHeaderTXT, true);
        verifyInnerText(orderChequePage1Step1LabelElement, LocaleWeb.OrderCheque.orderChequeStep1TXT, true);
        verifyInnerText(orderChequePage1Step1DetailsElement, LocaleWeb.OrderCheque.orderChequeStep1DetailsTXT, true);
        verifyElementAttributeText(orderChequePage1Step1Stepper1Element, "class", "progress complete", true);
        verifyElementAttributeText(orderChequePage1Step1Stepper2Element, "class", "progress incomplete", true);
        Assert.assertTrue(orderChequePage1TakeOverSeparatorElement instanceof WebElement);
    }

    @Override
    public void validateOrderChequePageBody(boolean needToRemoveAdditional) throws Exception {
        String addressToValidate = getAddressToBeValidated();
        String phoneToValidate = getPhoneToBeValidated();
        List<String> acctList =  getAcctList();
        // remove select One from list since we are in edit mode and select one is not applicable anymore - needToRemoveAdditional=false - edit button flow
        if (!needToRemoveAdditional)
            acctList.remove(0);

        // addAdditionalName Button
        WebElement orderChequePage1BodyAddAnAdditionalNameElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAddRemoveAnAdditionalNameBy,
                AutomationData.WAIT_TIME_20S);
        if (replaceNBSP(orderChequePage1BodyAddAnAdditionalNameElement.getAttribute("innerText")).equals(LocaleWeb.OrderCheque.orderChequePage1AddAnAdditionalNameTXT)) {
            // click add button to reveal Additional Info
            orderChequePage1BodyAddAnAdditionalNameElement.click();
            verifyInnerText(orderChequePage1BodyAddAnAdditionalNameElement, LocaleWeb.OrderCheque.orderChequePage1RemoveAnAdditionalNameTXT, true);
        } else {
            verifyInnerText(orderChequePage1BodyAddAnAdditionalNameElement, LocaleWeb.OrderCheque.orderChequePage1RemoveAnAdditionalNameTXT, true);
        }

        //Titles and Your account
        WebElement orderChequePage1BodyTitle1Element = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyTitle1By,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1BodyTitle2Element = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyTitle2By,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1BodyAllFieldsElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAllFieldsBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1BodyYourAccountElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyYourAccountBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1BodyYourAccountSelectTextElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyYourAccountSelectTextBy,
                AutomationData.WAIT_TIME_3S);
        List<String> accounts = common.getDropDownValues(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyYourAccountFDCSelectBy, orderChequePage1BodyYourAccountFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);

        verifyInnerText(orderChequePage1BodyTitle1Element, LocaleWeb.OrderCheque.orderChequePage1BodyTitle1TXT, true);
        verifyInnerText(orderChequePage1BodyTitle2Element, LocaleWeb.OrderCheque.orderChequePage1BodyTitle2TXT, true);
        verifyInnerText(orderChequePage1BodyAllFieldsElement, LocaleWeb.OrderCheque.orderChequePage1BodyAllFieldsTXT, true);
        verifyInnerText(orderChequePage1BodyYourAccountElement, LocaleWeb.OrderCheque.orderChequePage1BodyYourAccountTXT, true);
        verifyInnerText(orderChequePage1BodyYourAccountSelectTextElement, LocaleWeb.OrderCheque.orderChequePage1BodyYourAccountSelectTextTXT, true);
        assertThat(accounts, is(equalTo(acctList)));

        //your Name
        WebElement orderChequePage1BodyYourNameElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyYourNameBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage1BodyYourNameTitleElement = getElementChainedByAndTime(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyYourNameFDCBy), orderChequePage1BodyYourNameTitleBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyYourNameElement, LocaleWeb.OrderCheque.orderChequePage1BodyYourNameTXT, true);
        verifyInnerText(orderChequePage1BodyYourNameTitleElement, LocaleWeb.OrderCheque.orderChequePage1BodyYourNameTitleTXT, true);
        List<String> titles = common.getDropDownValues(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyYourNameFDCBy, orderChequePage1BodyYourNameFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        assertThat(titles, is(equalTo(Arrays.asList(LocaleWeb.OrderCheque.selectTitleDropDownValues))));

        // first Name
        WebElement orderChequePage1BodyFirstNameLabelElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyFirstNameLabelBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyFirstNameLabelElement, LocaleWeb.OrderCheque.orderChequePage1BodyFirstNameLabelTXT, true);

        ElementInLineErrors fistNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyFirstNameFDCBy));
        assertTrue(fistNameInput.getElementFromInLineErrors(orderChequePage1BodyFirstNameInputBy, AutomationData.WAIT_TIME_3S) instanceof WebElement);

        // initial
        WebElement orderChequePage1BodyInitialElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyInitialLabelBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyInitialElement, LocaleWeb.OrderCheque.orderChequePage1BodyInitialLabelTXT, true);

        ElementInLineErrors initialInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyInitialFDCBy));
        assertTrue(initialInput.getElementFromInLineErrors(orderChequePage1BodyInitialInputBy, AutomationData.WAIT_TIME_3S) instanceof WebElement);

        // lastName
        WebElement orderChequePage1BodyFirstLastNameElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyLastNameLabelBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyFirstLastNameElement, LocaleWeb.OrderCheque.orderChequePage1BodyLastNameLabelTXT, true);

        ElementInLineErrors lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyLastNameFDCBy));
        assertTrue(lastNameInput.getElementFromInLineErrors(orderChequePage1BodyLastNameInputBy, AutomationData.WAIT_TIME_3S) instanceof WebElement);


        //Additional Info
        WebElement orderChequePage1BodyAdditionalNameLabelElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAdditionalNameLabelBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyAdditionalNameLabelElement, LocaleWeb.OrderCheque.orderChequePage1AddAnAdditionalNameLabelTXT, true);

        WebElement orderChequePage1BodyAdditionalPleaseNoteLabelElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAdditionalPleaseNoteLabelBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyAdditionalPleaseNoteLabelElement, LocaleWeb.OrderCheque.orderChequePage1BodyAdditionalPleaseNoteLabelTXT, true);

        WebElement orderChequePage1BodyAdditionalAllFieldsLabelElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAdditionalAllFieldsLabelBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyAdditionalAllFieldsLabelElement, LocaleWeb.OrderCheque.orderChequePage1BodyAllFieldsTXT, true);

        WebElement orderChequePage1BodyAdditionalTitleLabelElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAdditionalTitleLabelBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyAdditionalTitleLabelElement, LocaleWeb.OrderCheque.orderChequePage1BodyYourNameTitleTXT, true);

        titles = common.getDropDownValues(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalNameFDCSelectBy, orderChequePage1BodyAdditionalNameFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        assertThat(titles, is(equalTo(Arrays.asList(LocaleWeb.OrderCheque.selectTitleDropDownValues))));

        // additional first Name
        WebElement orderChequePage1BodyAdditionalFirstNameLabelElement = getElementChainedByAndTime(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalFirstNameFDCBy),
                orderChequePage1BodyAdditionalFirstNameLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyAdditionalFirstNameLabelElement, LocaleWeb.OrderCheque.orderChequePage1BodyFirstNameLabelTXT, true);
        fistNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalFirstNameFDCBy));
        assertTrue(fistNameInput.getElementFromInLineErrors(orderChequePage1BodyAdditionalFirstNameInputBy, AutomationData.WAIT_TIME_3S) instanceof WebElement);

        // additional initial
        WebElement orderChequePage1BodyAdditionalInitialLabelElement = getElementChainedByAndTime(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalInitialFDCBy),
                orderChequePage1BodyAdditionalInitialLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyAdditionalInitialLabelElement, LocaleWeb.OrderCheque.orderChequePage1BodyInitialLabelTXT, true);
        initialInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalInitialFDCBy));
        assertTrue(initialInput.getElementFromInLineErrors(orderChequePage1BodyAdditionalInitialInputBy, AutomationData.WAIT_TIME_3S) instanceof WebElement);

        // additional last Name
        WebElement orderChequePage1BodyAdditionalLastNameLabelElement = getElementChainedByAndTime(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalLastNameFDCBy),
                orderChequePage1BodyAdditionalLastNameLabelBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyAdditionalLastNameLabelElement, LocaleWeb.OrderCheque.orderChequePage1BodyLastNameLabelTXT, true);
        lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalLastNameFDCBy));
        assertTrue(lastNameInput.getElementFromInLineErrors(orderChequePage1BodyAdditionalLastNameInputBy, AutomationData.WAIT_TIME_3S) instanceof WebElement);

        // remove AdditionalName Button
        if (needToRemoveAdditional) {
            orderChequePage1BodyAddAnAdditionalNameElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAddRemoveAnAdditionalNameBy,
                    AutomationData.WAIT_TIME_3S);
            verifyInnerText(orderChequePage1BodyAddAnAdditionalNameElement, LocaleWeb.OrderCheque.orderChequePage1RemoveAnAdditionalNameTXT, true);

            // click add button to collapse Additional Info
//            orderChequePage1BodyAddAnAdditionalNameElement.click();
        }


        // contact info
        WebElement orderChequePage1BodyYourContactInfoElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyYourContactInfoBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyYourContactInfoElement, LocaleWeb.OrderCheque.orderChequePage1BodyYourContactInfoTXT, true);

        //address
        WebElement orderChequePage1BodyYourContactInfoAddressElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyYourContactInfoAddressBy, AutomationData.WAIT_TIME_3S);
        verifyElementAttributeTextAlphanumeric(orderChequePage1BodyYourContactInfoAddressElement, "innerText", addressToValidate, true);

        //phone
        WebElement orderChequePage1BodyYourContactInfoPhoneElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyYourContactInfoPhoneBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyYourContactInfoPhoneElement, phoneToValidate, true);

        //need to update address?
        WebElement orderChequePage1BodyNeedToUpdateYourAddressElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyNeedToUpdateYourAddressBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyNeedToUpdateYourAddressElement, LocaleWeb.OrderCheque.orderChequePage1BodyNeedToUpdateYourAddressTXT, true);

        //need to update address? personal Details
        WebElement orderChequePage1BodyNeedToUpdateYourAddressPersonalDetailsElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyNeedToUpdateYourAddressPersonalDetailsBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyNeedToUpdateYourAddressPersonalDetailsElement, LocaleWeb.OrderCheque.orderChequePage1BodyNeedToUpdateYourAddressPersonalDetailsTXT, true);

        // infoBar
        WebElement orderChequePage1BodyInfoBarElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyInfoBarBy, AutomationData.WAIT_TIME_3S);
        Assert.assertNotNull(orderChequePage1BodyInfoBarElement);

        // bottom takeOver separator
        WebElement orderChequePage1BodyBottomTakeOverSeparatorElement = getElementChainedByAndTime(orderChequeMainContentBy, orderChequePage1BodyBottomTakeOverSeparatorBy, AutomationData.WAIT_TIME_3S);
        Assert.assertNotNull(orderChequePage1BodyBottomTakeOverSeparatorElement);

        // buttons
        WebElement orderChequePage1BodyCancelBtnElement = getElementChainedByAndTime(orderChequeMainContentBy, orderChequePage1BodyCancelBtnBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyCancelBtnElement, LocaleWeb.OrderCheque.orderChequePage1BodyCancelBtnTXT, true);

        WebElement orderChequePage1BodyContinueBtnElement = getElementChainedByAndTime(orderChequeMainContentBy, orderChequePage1BodyContinueBtnBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1BodyContinueBtnElement, LocaleWeb.OrderCheque.orderChequePage1BodyContinueBtnTXT, true);

    }

    @Override
    public void clickOnCancelButton() throws Exception {
        waitForElementToLoadBy(orderChequePage1BodyCancelBtnBy, AutomationData.WAIT_TIME_20S);
        scrollToElement(orderChequePage1BodyCancelBtnBy);
        WebElement orderChequePage1BodyCancelBtnElement = findElementByAndTime(orderChequePage1BodyCancelBtnBy, AutomationData.WAIT_TIME_3S);
        orderChequePage1BodyCancelBtnElement.click();
    }

    @Override
    public void verifyBannerIsNotPresent() throws Exception {
        ob = new OverlayBanner
                .Builder(orderChequePage1OverlayBannerBy)
                .withBannerHeader(orderChequePage1OverlayBannerHeaderBy)
                .withBannerBody(orderChequePage1OverlayBannerBodyBy)
                .withBannerBtnStay(orderChequePage1OverlayBannerStayBtnBy)
                .withBannerBtnLeave(orderChequePage1OverlayBannerLeaveBtnBy)
                .build();

        assertFalse(ob.isOverlayBannerPresent());
    }

    @Override
    public void clickOnAddAdditionalNameButton() throws Exception {
        WebElement orderChequePage1BodyAddAnAdditionalNameElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAddRemoveAnAdditionalNameBy,
                AutomationData.WAIT_TIME_3S);
        orderChequePage1BodyAddAnAdditionalNameElement.click();
    }

    @Override
    public void clickOnContinueButton() throws Exception {
        scrollToElement(getElementChainedByAndTime(orderChequePage1, orderChequePage1BodyContinueBtnBy, AutomationData.WAIT_TIME_3S));
        WebElement orderChequePage1BodyContinueBtnElement = getElementChainedByAndTime(orderChequePage1, orderChequePage1BodyContinueBtnBy, AutomationData.WAIT_TIME_3S);
        orderChequePage1BodyContinueBtnElement.click();
    }

    @Override
    public void verifyInlineErrorsOrderCheque() throws Exception {
        String fistName = getFirstName();
        String lastName = getLastName();
        String firstNameAdditional = getFirstNameAdditional();
        String lastNameAdditional = getLastNameAdditional();
        String notAllowedCharacter = getNotAllowedCharacter();

        // click on additional button to reveal additional info
        WebElement orderChequePage1BodyAddAnAdditionalNameElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAddRemoveAnAdditionalNameBy,
                AutomationData.WAIT_TIME_3S);
        orderChequePage1BodyAddAnAdditionalNameElement.click();

        // click continue button to force errors
        WebElement orderChequePage1BodyContinueBtnElement = getElementChainedByAndTime(orderChequeMainContentBy, orderChequePage1BodyContinueBtnBy, AutomationData.WAIT_TIME_3S);
        orderChequePage1BodyContinueBtnElement.click();


        // first name
        ElementInLineErrors fistNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyFirstNameFDCBy));
        List<String> errorList = new ArrayList<>();
        errorList.add(LocaleWeb.OrderCheque.orderChequePage1FirstNameErrorTXT);
        fistNameInput.assertInLineErrors(orderChequePage1BodyFirstNameInputErrorBy, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify first name inline Error");
        fistNameInput.sendTextToInput(orderChequePage1BodyFirstNameInputBy, notAllowedCharacter, AutomationData.WAIT_TIME_3S);
        errorList.remove(0);
        errorList.add(LocaleWeb.OrderCheque.orderChequePage1CharactersErrorTXT);
        fistNameInput.assertInLineErrors(orderChequePage1BodyFirstNameInputErrorBy, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify first name inline Error for characters allowed");

        //error empty
        errorList = new ArrayList<>();
        fistNameInput.wipeOutText(orderChequePage1BodyFirstNameInputBy, AutomationData.WAIT_TIME_3S);
        fistNameInput.sendTextToInput(orderChequePage1BodyFirstNameInputBy, fistName, AutomationData.WAIT_TIME_3S);
        fistNameInput.assertInLineErrors(orderChequePage1BodyFirstNameInputErrorBy, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify first name inline Error is empty");

        // last name
        ElementInLineErrors lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyLastNameFDCBy));
        errorList = new ArrayList<>();
        errorList.add(LocaleWeb.OrderCheque.orderChequePage1LastNameErrorTXT);
        lastNameInput.assertInLineErrors(orderChequePage1BodyLastNameInputErrorBy, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify last name inline Error");
        lastNameInput.sendTextToInput(orderChequePage1BodyLastNameInputBy, notAllowedCharacter, AutomationData.WAIT_TIME_1S);
        errorList.remove(0);
        errorList.add(LocaleWeb.OrderCheque.orderChequePage1CharactersErrorTXT);
        lastNameInput.assertInLineErrors(orderChequePage1BodyLastNameInputErrorBy, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify last name inline Error for characters allowed");
        //error empty
        lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyLastNameFDCBy));
        lastNameInput.wipeOutText(orderChequePage1BodyLastNameInputBy, AutomationData.WAIT_TIME_1S);
        errorList = new ArrayList<>();
        lastNameInput.sendTextToInput(orderChequePage1BodyLastNameInputBy, lastName, AutomationData.WAIT_TIME_1S);
        lastNameInput.assertInLineErrors(orderChequePage1BodyLastNameInputErrorBy, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify last name inline Error is empty");


        // first name additional
        fistNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalFirstNameFDCBy));
        errorList = new ArrayList<>();
        errorList.add(LocaleWeb.OrderCheque.orderChequePage1FirstNameErrorTXT);
        fistNameInput.assertInLineErrors(orderChequePage1BodyAdditionalFirstNameInputErrorBy, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify additional first name inline Error");
        fistNameInput.sendTextToInput(orderChequePage1BodyAdditionalFirstNameInputBy, notAllowedCharacter, AutomationData.WAIT_TIME_1S);
        errorList.remove(0);
        errorList.add(LocaleWeb.OrderCheque.orderChequePage1CharactersErrorTXT);
        fistNameInput.assertInLineErrors(orderChequePage1BodyAdditionalFirstNameInputErrorBy, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify additional first name inline Error for characters allowed");

        //error empty
        fistNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalFirstNameFDCBy));
        fistNameInput.wipeOutText(orderChequePage1BodyAdditionalFirstNameInputBy, AutomationData.WAIT_TIME_1S);
        errorList = new ArrayList<>();
        fistNameInput.sendTextToInput(orderChequePage1BodyAdditionalFirstNameInputBy, firstNameAdditional, AutomationData.WAIT_TIME_1S);
        fistNameInput.assertInLineErrors(orderChequePage1BodyAdditionalFirstNameInputErrorBy, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify additional first name inline Error is empty");

        // last name additional
        lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalLastNameFDCBy));
        errorList = new ArrayList<>();
        errorList.add(LocaleWeb.OrderCheque.orderChequePage1LastNameErrorTXT);
        lastNameInput.assertInLineErrors(orderChequePage1BodyAdditionalLastNameInputErrorBy, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify additional last name inline Error");
        lastNameInput.sendTextToInput(orderChequePage1BodyAdditionalLastNameInputBy, notAllowedCharacter, AutomationData.WAIT_TIME_1S);
        errorList.remove(0);
        errorList.add(LocaleWeb.OrderCheque.orderChequePage1CharactersErrorTXT);
        lastNameInput.assertInLineErrors(orderChequePage1BodyAdditionalLastNameInputErrorBy, 1, errorList, AutomationData.WAIT_TIME_3S,
                "Verify additional last name inline Error for characters allowed");

        //error empty
        lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalLastNameFDCBy));
        lastNameInput.wipeOutText(orderChequePage1BodyAdditionalLastNameInputBy, AutomationData.WAIT_TIME_1S);
        lastNameInput.sendTextToInput(orderChequePage1BodyAdditionalLastNameInputBy, lastNameAdditional, AutomationData.WAIT_TIME_1S);
        errorList = new ArrayList<>();
        lastNameInput.assertInLineErrors(orderChequePage1BodyAdditionalLastNameInputErrorBy, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify additional last name inline Error is empty");
    }

    @Override
    public void verifyBannerFunctionality() throws Exception {
        ob = new OverlayBanner
                .Builder(orderChequePage1OverlayBannerBy)
                .withBannerHeader(orderChequePage1OverlayBannerHeaderBy)
                .withBannerBody(orderChequePage1OverlayBannerBodyBy)
                .withBannerBtnStay(orderChequePage1OverlayBannerStayBtnBy)
                .withBannerBtnLeave(orderChequePage1OverlayBannerLeaveBtnBy)
                .build();

        //verify overlayHeader
        assertTrue(ob.isOverlayBannerPresent());
        assertTrue(ob.checkBannerHeader());
        assertTrue(ob.checkBannerBody());
        assertTrue(ob.checkBannerLeaveBtn());
        assertTrue(ob.checkBannerStayBtn());

        // click on Stay button
        ob.clickStayBtn();

        // verify user is still in Order Cheque Page
        WebElement orderChequePage1HeaderElement = getElementChainedByAndTime(orderChequePage1, orderChequePage1HeaderBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage1HeaderElement, LocaleWeb.OrderCheque.orderChequeCardHeaderTXT, true);

        // click on cancel button to exit
        WebElement orderChequePage1BodyCancelBtnElement = getElementChainedByAndTime(orderChequeMainContentBy, orderChequePage1BodyCancelBtnBy, AutomationData.WAIT_TIME_3S);
        orderChequePage1BodyCancelBtnElement.click();

        // click on Leave button
        ob.clickLeaveBtn();
    }

    @Override
    public void userEnterDataOnOrderChequePage() throws Exception {
        String fistName = getFirstName();
        String lastName = getLastName();
        String firstNameAdditional = getFirstNameAdditional();
        String lastNameAdditional = getLastNameAdditional();
        String initial = getInitial();
        List<String> acctListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.OrderCheque.chooseAcctTXT).stream(),
                                getAcctList().stream())
                        .collect(Collectors.toList());
        String acctList = acctListDrop.get(1);

        // click on additional button to reveal additional info
        WebElement orderChequePage1BodyAddAnAdditionalNameElement = getElementChainedByAndTime(orderChequePage1BodyBy, orderChequePage1BodyAddRemoveAnAdditionalNameBy,
                AutomationData.WAIT_TIME_3S);
        orderChequePage1BodyAddAnAdditionalNameElement.click();

        // account selected value
        common.selectMenuAndClickOnOption(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyYourAccountFDCSelectBy, orderChequePage1BodyYourAccountFDCSelectDropDownBy), 0,
                acctList, AutomationData.WAIT_TIME_3S, acctListDrop);

        String accountSelected = common.getSelectedDropDownValue(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyYourAccountFDCSelectBy, orderChequePage1BodyYourAccountFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        setAccountSelected(accountSelected);

        // your name
        common.selectMenuAndClickOnOption(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyYourNameFDCBy, orderChequePage1BodyYourNameFDCSelectDropDownBy), 1,
                LocaleWeb.OrderCheque.selectTitleDropDownValues[1], AutomationData.WAIT_TIME_3S);
        String yourNameTitleSelected = common.getSelectedDropDownValue(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyYourNameFDCBy, orderChequePage1BodyYourNameFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        setTitleSelected(yourNameTitleSelected);

        // first name
        ElementInLineErrors fistNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyFirstNameFDCBy));
        List<String> errorList = new ArrayList<>();
        //error empty
        fistNameInput.sendTextToInput(orderChequePage1BodyFirstNameInputBy, fistName, AutomationData.WAIT_TIME_3S);
        errorList = new ArrayList<>();
        fistNameInput.assertInLineErrors(orderChequePage1BodyFirstNameInputErrorBy, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify first name inline Error is empty");

        // initial
        ElementInLineErrors initialInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyInitialFDCBy));
        initialInput.sendTextToInput(orderChequePage1BodyInitialInputBy, initial, AutomationData.WAIT_TIME_3S);

        // last name
        ElementInLineErrors lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyLastNameFDCBy));
        lastNameInput.sendTextToInput(orderChequePage1BodyFirstNameInputBy, lastName, AutomationData.WAIT_TIME_3S);
        //error empty
        lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyLastNameFDCBy));
        errorList = new ArrayList<>();
        lastNameInput.assertInLineErrors(orderChequePage1BodyLastNameInputErrorBy, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify last name inline Error is empty");


        // your name
        scrollToElement(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalNameFDCSelectBy, orderChequePage1BodyAdditionalNameFDCSelectDropDownBy));
        common.selectMenuAndClickOnOption(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalNameFDCSelectBy, orderChequePage1BodyAdditionalNameFDCSelectDropDownBy),
                1, LocaleWeb.OrderCheque.selectTitleDropDownValues[1], AutomationData.WAIT_TIME_3S);
        String yourAdditionalNameTitleSelected = common.getSelectedDropDownValue(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalNameFDCSelectBy,
                orderChequePage1BodyAdditionalNameFDCSelectDropDownBy), AutomationData.WAIT_TIME_3S);
        setTitleSelected(yourAdditionalNameTitleSelected);

        // first name additional
        fistNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalFirstNameFDCBy));
        fistNameInput.sendTextToInput(orderChequePage1BodyAdditionalFirstNameInputBy, firstNameAdditional, AutomationData.WAIT_TIME_1S);
        //error empty
        fistNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalFirstNameFDCBy));
        errorList = new ArrayList<>();
        fistNameInput.assertInLineErrors(orderChequePage1BodyAdditionalFirstNameInputErrorBy, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify additional first name inline Error is empty");

        // initial additional
        ElementInLineErrors initialAdditionalInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalInitialFDCBy));
        initialAdditionalInput.sendTextToInput(orderChequePage1BodyAdditionalInitialInputBy, initial, AutomationData.WAIT_TIME_1S);

        // last name additional
        lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalLastNameFDCBy));
        lastNameInput.sendTextToInput(orderChequePage1BodyAdditionalLastNameInputBy, lastNameAdditional, AutomationData.WAIT_TIME_1S);
        //error empty
        lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalLastNameFDCBy));
        errorList = new ArrayList<>();
        lastNameInput.assertInLineErrors(orderChequePage1BodyAdditionalLastNameInputErrorBy, 0, errorList, AutomationData.WAIT_TIME_3S,
                "Verify additional last name inline Error is empty");
    }

    @Override
    public void userVerifyOrderChequeVerifyPageHeader() throws Exception {
        WebElement orderChequePage2HeaderElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2HeaderBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2Step2LabelElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2Step2LabelBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2Step2DetailsElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2Step2DetailsBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2Step2Stepper1Element = getElementChainedByAndTime(orderChequePage2, orderChequePage2Step2Stepper1By,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2Step2Stepper2Element = getElementChainedByAndTime(orderChequePage2, orderChequePage2Step2Stepper2By,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2TakeOverSeparatorElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2TakeOverSeparatorBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(orderChequePage2HeaderElement, LocaleWeb.OrderCheque.orderChequeCardHeader2TXT, true);
        verifyInnerText(orderChequePage2Step2LabelElement, LocaleWeb.OrderCheque.orderChequeStep2TXT, true);
        verifyInnerText(orderChequePage2Step2DetailsElement, LocaleWeb.OrderCheque.orderChequeStep2DetailsTXT, true);
        verifyElementAttributeText(orderChequePage2Step2Stepper1Element, "class", "progress complete", true);
        verifyElementAttributeText(orderChequePage2Step2Stepper2Element, "class", "progress complete", true);
        Assert.assertEquals(true, orderChequePage2TakeOverSeparatorElement != null);
    }

    @Override
    public void clickOnCheckingAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getChequingAccount());
        WebElement chequingAccount = findElementBy(By.xpath(String.format("//*[@id='accounts-container-BANK_ACCOUNTS']//*[contains(text(),'%s')]", cardPartialTxt)));
        chequingAccount.click();
    }

    @Override
    public void userClickOnEditButtonVerifyPage() throws Exception {
        scrollToElement(new ByChained(orderChequePage2, orderChequePage2EditBtnBy));
        WebElement orderChequePage2BodyEditBtnElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2EditBtnBy, AutomationData.WAIT_TIME_3S);
        orderChequePage2BodyEditBtnElement.click();

    }

    @Override
    public void validateDataEntered() throws Exception {
        // check account selected
        String accountSelected = common.getSelectedDropDownValue(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyYourAccountFDCSelectBy, orderChequePage1BodyYourAccountFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        assertEquals(accountSelected, getAccountSelected());

        // check title selected
        String yourNameTitleSelected = common.getSelectedDropDownValue(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyYourNameFDCBy, orderChequePage1BodyYourNameFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        assertEquals(yourNameTitleSelected, getTitleSelected());

        // first Name
        ElementInLineErrors inputEl = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyFirstNameFDCBy));
        WebElement elToCheck = inputEl.getElementFromInLineErrors(orderChequePage1BodyFirstNameInputBy, AutomationData.WAIT_TIME_3S);
        verifyElementAttributeText(elToCheck, "value", getFirstName());

        // initial
        inputEl = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyInitialFDCBy));
        elToCheck = inputEl.getElementFromInLineErrors(orderChequePage1BodyInitialInputBy, AutomationData.WAIT_TIME_3S);
        verifyElementAttributeText(elToCheck, "value", getInitial());

        // last Name
        inputEl = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyLastNameFDCBy));
        elToCheck = inputEl.getElementFromInLineErrors(orderChequePage1BodyLastNameInputBy, AutomationData.WAIT_TIME_3S);
        verifyElementAttributeText(elToCheck, "value", getLastName());

        // check title selected
        yourNameTitleSelected = common.getSelectedDropDownValue(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalNameFDCSelectBy, orderChequePage1BodyAdditionalNameFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        assertEquals(yourNameTitleSelected, getTitleSelected());

        // first Additional Name
        inputEl = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalFirstNameFDCBy));
        elToCheck = inputEl.getElementFromInLineErrors(orderChequePage1BodyAdditionalFirstNameInputBy, AutomationData.WAIT_TIME_3S);
        verifyElementAttributeText(elToCheck, "value", getFirstNameAdditional());

        // initial Additional
        ElementInLineErrors initialInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalInitialFDCBy));
        elToCheck = initialInput.getElementFromInLineErrors(orderChequePage1BodyAdditionalInitialInputBy, AutomationData.WAIT_TIME_3S);
        verifyElementAttributeText(elToCheck, "value", getInitial());

        // Last Name Additional
        ElementInLineErrors lastNameInput = new ElementInLineErrors(new ByChained(orderChequePage1BodyBy, orderChequePage1BodyAdditionalLastNameFDCBy));
        elToCheck = lastNameInput.getElementFromInLineErrors(orderChequePage1BodyAdditionalLastNameInputBy, AutomationData.WAIT_TIME_3S);
        verifyElementAttributeText(elToCheck, "value", getLastNameAdditional());
    }

    @Override
    public void validateVerifyPageBody() throws Exception {
        String addressToBeValidated = getAddressToBeValidated();
        String phoneToBeValidated = getPhoneToBeValidated();
        String enteredName = getTitleSelected() + " " + getFirstName() + " "
                + getInitial() + " " + getLastName();
        String enteredAdditional = getTitleSelected() + " " + getFirstNameAdditional() + " "
                + getInitial() + " " + getLastNameAdditional();
        String acctToValidate = getAccountSelected();

        //Titles and Your account
        WebElement orderChequePage2YourAcctLabelElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2YourAcctLabelBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2YourNameLabelElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2YourNameLabelBy,
                AutomationData.WAIT_TIME_3S);
        List<WebElement> orderChequePage2EnteredElements = getElementsChainedByAndTime(orderChequePage2, orderChequePage2EnteredBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2AdditionalNameLabelElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2AdditionalNameLabelBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2ContactInfoLabelElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2ContactInfoLabelBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2AddressElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2AddressBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2OtherImportantElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2OtherImportantBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2PleaseNoteElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2PleaseNoteBy,
                AutomationData.WAIT_TIME_3S);

        verifyInnerText(orderChequePage2YourAcctLabelElement, LocaleWeb.OrderCheque.orderChequePage2BodyYourAccountTXT, true);
        verifyInnerText(orderChequePage2EnteredElements.get(0), acctToValidate, true);
        verifyInnerText(orderChequePage2YourNameLabelElement, LocaleWeb.OrderCheque.orderChequePage1BodyYourNameTXT, true);
        verifyInnerText(orderChequePage2EnteredElements.get(1), enteredName, false);
        verifyInnerText(orderChequePage2AdditionalNameLabelElement, LocaleWeb.OrderCheque.orderChequeCardBody2AdditionalNameTXT, true);
        verifyInnerText(orderChequePage2EnteredElements.get(2), enteredAdditional, true);
        verifyInnerText(orderChequePage2ContactInfoLabelElement, LocaleWeb.OrderCheque.orderChequeCardBody2YourContactInfoTXT, true);
        verifyElementAttributeTextAlphanumeric(orderChequePage2AddressElement, "innerText", addressToBeValidated, true);
        verifyInnerText(orderChequePage2EnteredElements.get(3), phoneToBeValidated, true);
        verifyInnerText(orderChequePage2OtherImportantElement, LocaleWeb.OrderCheque.orderChequeCardBody2OtherImportantTXT, true);
        verifyInnerText(orderChequePage2PleaseNoteElement, LocaleWeb.OrderCheque.orderChequeCardBody2PleaseNoteTXT, true);

        WebElement orderChequePage2EditBtnElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2EditBtnBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2CancelBtnElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2CancelBtnBy,
                AutomationData.WAIT_TIME_3S);
        WebElement orderChequePage2ContinueBtnElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2ContinueBtnBy,
                AutomationData.WAIT_TIME_3S);

        verifyInnerText(orderChequePage2EditBtnElement, LocaleWeb.OrderCheque.orderChequeCardBody2EditBtnTXT, true);
        verifyInnerText(orderChequePage2CancelBtnElement, LocaleWeb.OrderCheque.orderChequeCardBody2CancelBtnTXT, true);
        verifyInnerText(orderChequePage2ContinueBtnElement, LocaleWeb.OrderCheque.orderChequeCardBody2ContinueBtnTXT, true);
    }

    @Override
    public void userClickOnContinueButtonVerifyPage() throws Exception {
        WebElement orderChequePage2BodyContinueBtnElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2ContinueBtnBy,
                AutomationData.WAIT_TIME_3S);
        setWindowHandle(getDriver().getWindowHandle());
        orderChequePage2BodyContinueBtnElement.click();
    }

    @Override
    public void verifyHendersonPage() throws Exception {
        verifyLinkNavigation(new ByChained(orderChequePage2, orderChequePage2ContinueBtnBy), LocaleWeb.OrderCheque.hendersonURL, AutomationData.WAIT_TIME_5_MS);
    }

    @Override
    public void clickOnYourInformationLink() throws Exception {
        scrollToElement(new ByChained(orderChequePage1, orderChequePage1YourInfoBy));
        WebElement orderChequePage2BodyContinueBtnElement = getElementChainedByAndTime(orderChequePage1, orderChequePage1YourInfoBy,
                AutomationData.WAIT_TIME_3S);
        orderChequePage2BodyContinueBtnElement.click();
    }

    @Override
    public void verifyYourInformationPage() throws Exception {
        verifyLinkNavigation(LocaleWeb.OrderCheque.orderChequePage1YourInfoURL);
    }

    @Override
    public void userClickOnCancelButtonOnVerifyPage() throws Exception {
        scrollToElement(new ByChained(orderChequePage2, orderChequePage2CancelBtnBy));
        WebElement orderChequePage2BodyCancelBtnElement = getElementChainedByAndTime(orderChequePage2, orderChequePage2CancelBtnBy,
                AutomationData.WAIT_TIME_3S);
        orderChequePage2BodyCancelBtnElement.click();
    }

    @Override
    public void verifyYellowBannerIsPresent() throws Exception {
        Banner yellowBanner = new Banner(this.yellowBanner);
        String yellowBannerTitleTxt = yellowBanner.getBannerTitleOrContent(yellowBannerTitle, AutomationData.WAIT_TIME_10S);
        String yellowBannerBodyTxt = yellowBanner.getBannerTitleOrContent(yellowBannerBody, AutomationData.WAIT_TIME_10S);
        assertThat(yellowBannerTitleTxt, is(equalTo(LocaleWeb.OrderCheque.yellowBannerTitleTXT)));
        assertThat(yellowBannerBodyTxt.replaceAll("\\n", "").replaceAll(" ", ""),
                is(equalTo(LocaleWeb.OrderCheque.yellowBannerBodyTXT.replaceAll("\\n", "").replaceAll(" ", ""))));
        assertTrue(yellowBanner.isBannerType(yellowBannerIcon, "class", "warning-yellow", AutomationData.WAIT_TIME_3S));
    }

    @Override
    public void verifyBlueBannerIsPresent() throws Exception {
        Banner blueBanner = new Banner(this.blueBanner);
        String blueBannerTitleTxt = blueBanner.getBannerTitleOrContent(blueBannerTitle, AutomationData.WAIT_TIME_10S);
        assertThat(blueBannerTitleTxt, is(equalTo(LocaleWeb.OrderCheque.blueBannerTitleTXT)));
        assertTrue(blueBanner.isBannerType(blueBannerIcon, "class", "info-blue", AutomationData.WAIT_TIME_3S));
    }

    @Override
    public void verifyYourInformationHyperlink() throws Exception {
        WebElement link = getElementChainedByAndTime(yellowBanner, yellowBannerLink, AutomationData.WAIT_TIME_3S);
        link.click();
        verifyLinkNavigation(LocaleWeb.OrderCheque.yourInfoPageURL);
    }

    @Override
    public void verifyAndClickOrderChequeCardBankServices() throws Exception {
        WebElement orderChequeCardHeaderElement = getElementChainedByAndTime(orderChequeMainContentBy, orderChequeCardHeaderBankServicesBy,
                AutomationData.WAIT_TIME_10S);
        WebElement orderChequeCardBodyElement = getElementChainedByAndTime(orderChequeMainContentBy, orderChequeCardBodyBankServicesBy,
                AutomationData.WAIT_TIME_10S);
        verifyInnerText(orderChequeCardHeaderElement, LocaleWeb.OrderCheque.orderChequeBankServicesTitleTXT, true);
        verifyInnerText(orderChequeCardBodyElement, LocaleWeb.OrderCheque.orderChequeBankServicesBodyTXT, true);
        orderChequeCardHeaderElement.click();
    }
}
