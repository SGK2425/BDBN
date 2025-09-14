package com.quantum.steps.ui.manageProfile.primaryAddressEdit;

import com.quantum.interfaces.PrimaryAddressInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.accountSummary.BOS_GetMyAccountSummary;
import com.quantum.steps.api.bos.profileReview.BOS_GetProfileInfo;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.ui.globals.freddy.Accordion;
import com.quantum.steps.ui.globals.freddy.Banner;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.Modal;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.*;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.testng.Assert.*;

public abstract class PrimaryAddressBase extends PageObject_Base implements PrimaryAddressInterface {

    ThreadLocal<HashMap<String, String>> userAddressToUpdate = new ThreadLocal<>();
    ThreadLocal<HashMap<String, String>> userAddressFromApi = new ThreadLocal<>();
    ThreadLocal<TreeMap<String, List<String>>> productsFromApi = new ThreadLocal<>();

    private static By profilePreferencesPage = By.xpath(String.format("//app-profile-page//fdc-breadcrumb//span[2]"));

    private static By primaryAddressEdit = By.xpath("//app-profile-page//app-profile-primary-address//fdc-link//a");
    private static By takeOver = By.xpath("//fdc-inline-takeover");
    private Modal modal = new Modal(takeOver);

    // step1 edit address
    private static By initialEditAddressPageTitle = By.id("takeover-title");

    private static By stepLabel = By.id("step-label");
    private static By stepName = By.id("step-name");
    private static By step1FdcLine = By.id("1-stepper-item");

    private static By takeoverSeparator = By.xpath(".//*[@class='takeover-header no-print']/following-sibling::div[@class='takeover-separator']");
    private static By takeoverSeparatorBottom = By.xpath(".//*[@class='no-print ng-star-inserted']//div[@class='takeover-separator']");

    private static By step1CurrentAddress = By.xpath(".//app-step1-edit-primary-address//*[@class='fdc-title1 bold mt-40p']");
    private static By step1CurrentAddressAllFields = By.xpath(".//app-step1-edit-primary-address//*[@class='fdc-subtitle2 pt-1u granite']");

    private static By step1StreetNumberFDCInput = By.id("fdc-edit-streetNumber");
    private static By step1StreetNumberLabel = By.xpath(".//*[@id='fdc-edit-streetNumber']//div//label");
    private static By step1StreetNumberInput = By.xpath(".//div//input");
    private static By step1StreetNumberInlineErrors = By.xpath(".//following-sibling::fdc-inline-error//span");

    private static By step1StreetNameFDCInput = By.id("fdc-edit-streetName");
    private static By step1StreetNameLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.PrimaryAddress.step1StreetNameLabelTXT));
    private static By step1StreetNameInput = By.xpath(".//div//input");
    private static By step1StreetNameInlineErrors = By.xpath(".//following-sibling::fdc-inline-error//span");

    private static By step1UnitLabel = By.xpath(".//fdc-dropdown[@name='unitType']//div/label");
    private static By step1unitDropDown = By.xpath(".//fdc-dropdown[@name='unitType']");
    private static By selectStep1UnitDropDown = By.xpath(".//fdc-dropdown[@name='unitType']//div/div/select");
    private static By step1UnitDropDownError = By.xpath(".//fdc-inline-error//span");

    private static By step1AptNumberFDCInput = By.id("fdc-edit-unitNumber");
    private static By step1AptNumberLabel = By.xpath(".//*[@id='fdc-edit-unitNumber']//div//label");

    private static By step1AptNumberInput = By.xpath(".//div//input");
    private static By step1AptNumberInlineErrors = By.xpath(".//following-sibling::fdc-inline-error//span");

    private static By step1CityLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.PrimaryAddress.step1CityLabelTXT));
    private static By step1CityFDCInput = By.id("fdc-edit-city");
    private static By step1CityInput = By.xpath(".//div/div/input");
    private static By step1CityError = By.xpath(".//fdc-inline-error//span");

    private static By step1ProvinceLabel = By.xpath(".//fdc-dropdown[@name='province']//div/label");
    private static By step1ProvinceDropDown = By.xpath(".//fdc-dropdown[@name='province']");
    private static By selectStep1ProvinceDropDown = By.xpath(".//fdc-dropdown[@name='province']//div/div/select");
    private static By step1ProvinceDropDownError = By.xpath(".//fdc-inline-error//span");

    private static By step1PostalCodeLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.PrimaryAddress.step1PostalCodeLabelTXT));
    private static By step1PostalCodeFDCInput = By.id("fdc-edit-postalCode");
    private static By step1PostalCodeInput = By.xpath(".//div/div/input");
    private static By step1PostalCodeError = By.xpath(".//fdc-inline-error//span");

    private static By step1AccordionRuralLocator = By.id("fdcap-profile-edit-rural-address");
    private static By step1AccordionRuralBody = By.xpath(".//*[@class='panel-content']");
    private static By step1AccordionRuralButton = By.xpath(".//button");

    private static By step1RuralDeliveryModelLabel = By.xpath(".//fdc-dropdown[@name='deliveryModeType']//div/label");
    private static By step1RuralDeliveryModeDropDown = By.xpath(".//fdc-dropdown[@name='deliveryModeType']");
    private static By selectRuralStep1DeliveryModeDropDown = By.xpath(".//fdc-dropdown[@name='deliveryModeType']//div/div/select");
    private static By step1RuralDeliveryModeDropDownError = By.xpath(".//fdc-inline-error//span");

    private static By step1RuralDeliveryDetailsLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.PrimaryAddress.step1RuralDeliveryDetailsLabelTXT));
    private static By step1RuralDeliveryDetailsFDCInput = By.id("fdc-edit-deliveryDetails");
    private static By step1RuralDeliveryDetailsInput = By.xpath(".//div/div/input");
    private static By step1RuralDeliveryDetailsError = By.xpath(".//fdc-inline-error//span");

    private static By step1InstallationNameLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.PrimaryAddress.step1RuralDeliveryDetailsLabelTXT));
    private static By step1InstallationNameFDCInput = By.id("fdc-edit-installationName");
    private static By step1InstallationNameInput = By.xpath(".//div/div/input");
    private static By step1InstallationNameError = By.xpath(".//fdc-inline-error//span");

    private static By step1InstallationTypeLabel = By.xpath(".//fdc-dropdown[@name='installationType']//div/label");
    private static By step1InstallationTypeDropDown = By.xpath(".//fdc-dropdown[@name='installationType']");
    private static By selectStep1InstallationTypeDropDown = By.xpath(".//fdc-dropdown[@name='installationType']//div/div/select");
    private static By step1InstallationTypeDropDownError = By.xpath(".//fdc-inline-error//span");

    private static By step1InstallationDetailsLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.PrimaryAddress.step1InstallationDetailsLabelTXT));
    private static By step1InstallationDetailsFDCInput = By.id("fdc-edit-installationDetails");
    private static By step1InstallationDetailsInput = By.xpath(".//div/div/input");
    private static By step1InstallationDetailsError = By.xpath(".//fdc-inline-error//span");

    private static By step1AccordionExtraInfo = By.id("fdcap-profile-edit-extra-info");
    private static By step1AccordionExtraInfoBody = By.xpath(".//*[@class='panel-content']");
    private static By step1AccordionExtraInfoButton = By.xpath(".//button");

    private static By step1ExtraInfoSiteLotLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.PrimaryAddress.step1ExtraInfoSiteLotLabelTXT));
    private static By step1ExtraInfoSiteLotFDCInput = By.id("fdc-edit-siteOrCompartment");
    private static By step1ExtraInfoSiteLotInput = By.xpath(".//div/div/input");
    private static By step1ExtraInfoSiteLotError = By.xpath(".//fdc-inline-error//span");

    private static By step1ExtraInfoBuildingLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.PrimaryAddress.step1ExtraInfoBuildingLabelTXT));
    private static By step1ExtraInfoBuildingFDCInput = By.id("fdc-edit-building");
    private static By step1ExtraInfoBuildingInput = By.xpath(".//div/div/input");
    private static By step1ExtraInfoBuildingError = By.xpath(".//fdc-inline-error//span");

    private static By step1ExtraInfoFloorLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.PrimaryAddress.step1ExtraInfoFloorLabelTXT));
    private static By step1ExtraInfoFloorFDCInput = By.id("fdc-edit-floor");
    private static By step1ExtraInfoFloorInput = By.xpath(".//div/div/input");
    private static By step1ExtraInfoFloorError = By.xpath(".//fdc-inline-error//span");

    private static By step1FooterUpdateAddress = By.xpath(".//*[@class='heads-up body-2 medium']");
    private static By step1FooterUpdateAddressHeadsUp = By.xpath(".//*[@class='heads-up-message body-2']");

    private static By step1FooterNeedUpdate = By.xpath(".//*[@class='heads-up body-3 medium']");
    private static By step1FooterNeedUpdateHeadsUp = By.xpath(".//*[@class='heads-up-message body-3']");

    private static By step1CancelBtn = By.id("takeover-bottom-link-text");
    private static By step1ContinueBtn = By.id("takeover-primary-button-text");

    // step2 edit address
    private static By step2EditAddressPageTitle = By.id("takeover-title");
    private static By step2FdcLine = By.id("2-stepper-item");

    private static By step2FooterShouldKnow = By.xpath(".//*[@class='fdc-col-10 heads-up-container mt-3qu']//span");
    private static By step2FooterShouldKnowMessage = By.xpath(".//*[@class='fdc-col-10 heads-up-container']//span");
    private static By step2FooterPrivacyCode = By.xpath(".//*[@id='address-privacy-code-link']//span[@class='ng-star-inserted']");

    private static By step2BannerAddress = By.xpath(".//fdc-notification-banner");
    private static By step2BannerAddressTitle = By.xpath(".//*[@class='ng-star-inserted']");
    private static By step2BannerAddressBody = By.xpath(".//*[@class='light ng-star-inserted']");
    private static By step2BannerAddressIconClass = By.xpath(".//*[@class='icon notification-icon medium warning-yellow']");

    private static By step2ContactInfoCanadaPost = By.xpath(".//*[@class='fdc-col-3 fdc-body1 granite']");
    private static By step2ContactInfoAddressValueCanadaPost = By.xpath(".//*[@class='fdc-col-4 fdc-body1']");
    private static By step2UpdateAddressMessageCanadaPost = By.xpath(".//*[@class='fdc-col-12 pb-1u fdc-title1 bold ng-star-inserted']");

    private static By step2ContactInfo = By.xpath(".//*[@class='fdc-title1 bold mt-40p pb-1qu ng-star-inserted']");
    private static By step2ContactInfoAddress = By.xpath(".//*[@class='fdc-col-8 fdc-body1']");
    private static By step2UpdateAddressMessage = By.xpath(".//*[@class='fdc-col-12 pb-1u fdc-title1 bold ng-star-inserted']");

    private static By step2ProductsAll = By.xpath(".//*[@class='fdc-row pb-1u ng-star-inserted']");
    private static By step2ProductName = By.xpath(".//*[@class='fdc-col-3 fdc-body1 granite']");
    private static By step2ProductValue = By.xpath(".//*[@class='fdc-col-2 fdc-body1 pl-24p']");

    private static By step2CancelBtn = By.id("takeover-bottom-link-text");
    private static By step2UpdateBtn = By.id("takeover-primary-button-text");
    private static By step2EditBtn = By.id("takeover-secondary-button-text");

    private static By step2ErrorPageCancelBtn = By.id("takeover-bottom-link-text");
    private static By step2ErrorPageBackBtn = By.id("takeover-primary-button");

    // step3 edit address
    private static By step3EditAddressPageTitle = By.id("takeover-title");
    private static By step3FdcLine = By.id("3-stepper-item");

    private static By okayBtn = By.id("takeover-primary-button");

    // banner and errors
    private static By bannerPrimaryAddress = By.xpath("//fdc-overlay");
    private static By bannerPrimaryAddressHeader = By.id("takeover-banner-banner-header");
    private static By bannerPrimaryAddressProgress = By.xpath(".//*[@id='takeover-banner-banner-header']//following-sibling::p");
    private static By bannerPrimaryAddressBtnLeave = By.xpath(".//*[@id='takeover-banner-secondary-button']//following-sibling::span");
    private static By bannerPrimaryAddressBtnStay = By.xpath(".//*[@id='takeover-banner-primary-button']//following-sibling::span");

    private static By primaryAddressErrorOops = By.xpath(".//*[@class='fdc-col-8 fdc-sm-col-4']//*[@class='display-2 bold']");
    private static By primaryAddressErrorMessage = By.xpath(".//*[@class='fdc-col-8 fdc-sm-col-4']//*[@class='body-2 mt-1u ng-star-inserted']");


    public HashMap<String, String> getUserAddressToUpdate() {
        return userAddressToUpdate.get();
    }

    public void setUserAddressToUpdate(HashMap<String, String> updateAddress) {
        userAddressToUpdate.set(updateAddress);
    }

    public HashMap<String, String> getUserAddressFromApi() {
        return userAddressFromApi.get();
    }

    public void setUserAddressFromApi(HashMap<String, String> addressFromApi) {
        userAddressFromApi.set(addressFromApi);
    }

    public TreeMap<String, List<String>> getProductsFromApi() {
        return productsFromApi.get();
    }

    public void setProductsFromApi(TreeMap<String, List<String>> dataFromApi) {
        productsFromApi.set(dataFromApi);
    }

    @Override
    public void clickOnPrimaryAddressLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(primaryAddressEdit, AutomationData.WAIT_TIME_10S);
        scrollToElement(primaryAddressEdit);
        WebElement primaryAddress = findElementByAndTime(primaryAddressEdit, AutomationData.WAIT_TIME_10S);
        primaryAddress.click();
    }

    @Override
    public void validateInitialPageEditPrimaryAddressHeaderUI() throws Exception {
        //verify header and step details
        WebElement primaryAddressInitialPageTitle = modal.getElementFromModal(initialEditAddressPageTitle, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStepLabelInitialView = modal.getElementFromModal(stepLabel, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStepNameInitialView = modal.getElementFromModal(stepName, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStep1FdcLineInitialView = modal.getElementFromModal(step1FdcLine, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStep1TakeoverSeparatorInitialView = modal.getElementFromModal(takeoverSeparator, AutomationData.WAIT_TIME_3S);

        verifyInnerText(primaryAddressInitialPageTitle, LocaleWeb.PrimaryAddress.initialPageTitleTXT, true);
        verifyInnerText(primaryAddressStepLabelInitialView, LocaleWeb.PrimaryAddress.step1LabelTXT, true);
        verifyInnerText(primaryAddressStepNameInitialView, LocaleWeb.PrimaryAddress.step1NameTXT, true);
        String classFdcLineStep1 = primaryAddressStep1FdcLineInitialView.getAttribute("class");
        assertTrue(classFdcLineStep1.contains("progress complete"), " Assert if underLine for step 1 is highlighted " + classFdcLineStep1);
        assertTrue(primaryAddressStep1TakeoverSeparatorInitialView instanceof WebElement);
    }

    @Override
    public void validateInitialPageEditPrimaryAddressFooterUI() throws Exception {
        Boolean properSelectionRequired = false;
        // takeover bottom
        WebElement primaryAddressStep1TakeoverSeparatorInitialViewBottom = modal.findElementByAndTime(takeoverSeparatorBottom, AutomationData.WAIT_TIME_3S);
        assertTrue(primaryAddressStep1TakeoverSeparatorInitialViewBottom instanceof WebElement);

        // texts
        WebElement primaryAddressStep1footerUpdateAddress = modal.findElementByAndTime(step1FooterUpdateAddress, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressStep1footerUpdateAddress, LocaleWeb.PrimaryAddress.step1FooterUpdateAddressTXT, true);

        WebElement primaryAddressStep1footerUpdateAddressHeadsUp = modal.findElementByAndTime(step1FooterUpdateAddressHeadsUp, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressStep1footerUpdateAddressHeadsUp, LocaleWeb.PrimaryAddress.step1FooterUpdateAddressHeadsUpTXT, true);

        WebElement primaryAddressStep1footerNeedUpdate = modal.findElementByAndTime(step1FooterNeedUpdate, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressStep1footerNeedUpdate, LocaleWeb.PrimaryAddress.step1FooterNeedUpdateTXT, true);

        WebElement primaryAddressStep1footerNeedUpdateHeadsUp = modal.findElementByAndTime(step1FooterNeedUpdateHeadsUp, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressStep1footerNeedUpdateHeadsUp, LocaleWeb.PrimaryAddress.step1FooterNeedUpdateHeadsUpTXT, true);

        // buttons
        WebElement cancelButton = modal.getElementFromModal(step1CancelBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(cancelButton, LocaleWeb.PrimaryAddress.cancelBtnTXT, true);

        WebElement continueButton = modal.getElementFromModal(step1ContinueBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(continueButton, LocaleWeb.PrimaryAddress.continueBtnTXT, true);
    }

    @Override
    public void validateInitialPageEditPrimaryAddressBodyUI() throws Exception {
        HashMap userAddress = getUserAddressFromApi();
        Boolean properSelectionRequired = false;
        //verify info before authorized user details
        WebElement currentAddressInitialPage = modal.getElementFromModal(step1CurrentAddress, AutomationData.WAIT_TIME_3S);
        WebElement currentAddressAllFieldsInitialPage = modal.getElementFromModal(step1CurrentAddressAllFields, AutomationData.WAIT_TIME_3S);

        verifyInnerText(currentAddressInitialPage, LocaleWeb.PrimaryAddress.step1CurrentAddressTXT, true);
        verifyInnerText(currentAddressAllFieldsInitialPage, LocaleWeb.PrimaryAddress.step1CurrentAddressAllFieldsTXT, true);

        //verify fields info
        // streetNumber
        WebElement streetNumberLabelElement = modal.getElementFromModal(step1StreetNumberLabel, AutomationData.WAIT_TIME_3S);
        WebElement streetNumberInputElement = modal.getElementFromModal(new ByChained(step1StreetNumberFDCInput, step1StreetNumberInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(streetNumberLabelElement, LocaleWeb.PrimaryAddress.step1StreetNumberLabelTXT, true);
        assertTrue(streetNumberInputElement instanceof WebElement);
        ElementInLineErrors errorElement = new ElementInLineErrors(new ByChained(takeOver, step1StreetNumberFDCInput));
        errorElement.assertInLineErrors(step1StreetNumberInlineErrors, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(streetNumberInputElement.getAttribute("value"), userAddress.get(AutomationData.ProfileCustomerAddress.streetNumber));

        // streetName
        WebElement streetNameElementLabel = modal.getElementFromModal(step1StreetNameLabel, AutomationData.WAIT_TIME_3S);
        WebElement streetNameInputElement = modal.getElementFromModal(new ByChained(step1StreetNameFDCInput, step1StreetNameInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(streetNameElementLabel, LocaleWeb.PrimaryAddress.step1StreetNameLabelTXT, true);
        assertTrue(streetNameInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1StreetNameFDCInput));
        errorElement.assertInLineErrors(step1StreetNameInlineErrors, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(streetNumberInputElement.getAttribute("value"), userAddress.get(AutomationData.ProfileCustomerAddress.streetName));

        // unit Type - apt
        WebElement aptLabelElement = modal.getElementFromModal(step1UnitLabel, AutomationData.WAIT_TIME_3S);
        List<String> aptDropDownValues = common.getDropDownValues(new ByChained(takeOver, selectStep1UnitDropDown),
                AutomationData.WAIT_TIME_3S);
        String aptDropDownSelectedValue = common.getSelectedDropDownValue(new ByChained(takeOver, selectStep1UnitDropDown),
                AutomationData.WAIT_TIME_3S);

        verifyInnerText(aptLabelElement, LocaleWeb.PrimaryAddress.step1UnitLabelTXT, true);
        assertThat(aptDropDownValues, is(equalTo(Arrays.asList(LocaleWeb.PrimaryAddress.step1UnitDropDownValues))));

        // check value from api is populated
        String expectedValue = !userAddress.get(AutomationData.ProfileCustomerAddress.apartmentSuiteType).equals("")
                ? (String) userAddress.get(AutomationData.ProfileCustomerAddress.apartmentSuiteType)
                : LocaleWeb.PrimaryAddress.step1UnitDropDownDefault;
        assertEquals(common.getSelectedDropDownValue(new ByChained(takeOver, selectStep1UnitDropDown), AutomationData.WAIT_TIME_3S), expectedValue);

        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1unitDropDown));
        errorElement.assertInLineErrors(step1UnitDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // apt number
        // force apt number to reveal
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1UnitDropDown), 2);
        WebElement step1AptElementLabel = modal.getElementFromModal(step1AptNumberLabel, AutomationData.WAIT_TIME_3S);
        WebElement step1AptInputElement = modal.getElementFromModal(new ByChained(step1AptNumberFDCInput, step1AptNumberInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(step1AptElementLabel, LocaleWeb.PrimaryAddress.step1AptNumberLabelTXT, true);
        assertTrue(step1AptInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1AptNumberFDCInput));
        errorElement.assertInLineErrors(step1AptNumberInlineErrors, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1PostalCodeFDCInput, step1PostalCodeInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                userAddress.get(AutomationData.ProfileCustomerAddress.postal));
        // hide fields and check not on screen
        WebElement step1AptElementLabelNotOnScreen = null, step1AptInputElementNotOnScreen = null;
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1UnitDropDown), 0);
        try {
            step1AptElementLabelNotOnScreen = modal.getElementFromModal(step1AptNumberLabel, AutomationData.WAIT_TIME_3S);
        } catch (Exception e) {
            assertNull(step1AptElementLabelNotOnScreen);
        }
        try {
            step1AptInputElementNotOnScreen = modal.getElementFromModal(new ByChained(step1AptNumberFDCInput, step1AptNumberInput),
                    AutomationData.WAIT_TIME_3S);
        } catch (Exception e) {
            assertNull(step1AptInputElementNotOnScreen);
        }
        // switch back to initial selected value
        errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectStep1UnitDropDown), aptDropDownSelectedValue);

        // city
        WebElement cityLabelElement = modal.getElementFromModal(step1CityLabel, AutomationData.WAIT_TIME_3S);
        WebElement cityInputElement = modal.getElementFromModal(new ByChained(step1CityFDCInput, step1CityInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(cityLabelElement, LocaleWeb.PrimaryAddress.step1CityLabelTXT, true);
        assertTrue(cityInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1CityFDCInput));
        errorElement.assertInLineErrors(step1CityError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1CityFDCInput, step1CityInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                userAddress.get(AutomationData.ProfileCustomerAddress.city));

        // province
        WebElement provinceLabelElement = modal.getElementFromModal(step1ProvinceLabel, AutomationData.WAIT_TIME_3S);
        List<String> provinceDropDownValues = common.getDropDownValues(new ByChained(takeOver, selectStep1ProvinceDropDown),
                AutomationData.WAIT_TIME_3S);
        String provinceDropDownSelectedValue = common.getSelectedDropDownValue(new ByChained(takeOver, selectStep1ProvinceDropDown),
                AutomationData.WAIT_TIME_3S);
        Collections.sort(provinceDropDownValues);
        List provinces = Arrays.asList(LocaleWeb.Provinces.provinceDropDownValues);
        Collections.sort(provinces);
        verifyInnerText(provinceLabelElement, LocaleWeb.PrimaryAddress.step1ProvinceLabelTXT, true);
        assertThat(provinceDropDownValues, is(equalTo(provinces)));
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ProvinceDropDown));
        errorElement.assertInLineErrors(step1ProvinceDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(common.getSelectedDropDownValue(new ByChained(takeOver, selectStep1ProvinceDropDown), AutomationData.WAIT_TIME_3S),
                LocaleWeb.Provinces.provinces.get(userAddress.get(AutomationData.ProfileCustomerAddress.province)));

        // postalCode
        WebElement step1PostalCodeElementLabel = modal.getElementFromModal(step1PostalCodeLabel, AutomationData.WAIT_TIME_3S);
        WebElement step1PostalCodeInputElement = modal.getElementFromModal(new ByChained(step1PostalCodeFDCInput, step1PostalCodeInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(step1PostalCodeElementLabel, LocaleWeb.PrimaryAddress.step1PostalCodeLabelTXT, true);
        assertTrue(step1PostalCodeInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1PostalCodeFDCInput));
        errorElement.assertInLineErrors(step1PostalCodeError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1PostalCodeFDCInput, step1PostalCodeInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                userAddress.get(AutomationData.ProfileCustomerAddress.postal));

        // accordion rural
        Accordion ruralAddress = new Accordion(step1AccordionRuralLocator, step1AccordionRuralBody, step1AccordionRuralButton);
        Boolean ruralExpanded = ruralAddress.isExpanded(AutomationData.WAIT_TIME_3S);
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.deliveryModeType).equals("") ||
                !userAddress.get(AutomationData.ProfileCustomerAddress.deliveryModeName).equals("") ||
                !userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationName).equals("") ||
                !userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationType).equals("") ||
                !userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationQualifier).equals("")) {
            assertTrue(ruralExpanded);
        } else {
            assertFalse(ruralExpanded);
            ruralAddress.clickOnAccordion(AutomationData.WAIT_TIME_3S);
        }

        ruralAddress.verifyAccordionContainsTxtByPassedText(LocaleWeb.PrimaryAddress.step1AccordionRuralTXT, AutomationData.WAIT_TIME_1S);

        // Delivery mode (optional)
        WebElement step1RuralDeliveryModelElementLabel = ruralAddress.getElementFromAccordion(step1RuralDeliveryModelLabel, AutomationData.WAIT_TIME_1S);
        List<String> step1RuralDeliveryModelDropDownValues = common.getDropDownValues(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown), AutomationData.WAIT_TIME_3S);
        String step1RuralDeliveryModelDropDownSelectedValue = common.getSelectedDropDownValue(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown), AutomationData.WAIT_TIME_3S);

        verifyInnerText(step1RuralDeliveryModelElementLabel, LocaleWeb.PrimaryAddress.step1RuralDeliveryModeLabelTXT, true);
        assertThat(step1RuralDeliveryModelDropDownValues, is(equalTo(Arrays.asList(LocaleWeb.PrimaryAddress.step1RuralDeliveryModelDropDownValues))));

        // check value from api is populated for delivery mode
        expectedValue = !userAddress.get(AutomationData.ProfileCustomerAddress.deliveryModeType).equals("")
                ? (String) userAddress.get(AutomationData.ProfileCustomerAddress.deliveryModeType)
                : LocaleWeb.PrimaryAddress.step1RuralDeliveryModeDropDefault;
        assertTrue(common.getSelectedDropDownValue(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown), AutomationData.WAIT_TIME_3S).toUpperCase().contains(expectedValue.toUpperCase()));


        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1RuralDeliveryModeDropDown));
        errorElement.assertInLineErrors(step1RuralDeliveryModeDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");


        // Delivery Details/label
        // force to reveal - delivery details
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown), 2);
        WebElement step1DeliveryDetailsElementLabel = modal.getElementFromModal(step1RuralDeliveryDetailsLabel, AutomationData.WAIT_TIME_3S);
        WebElement step1DeliveryDetailsInputElement = modal.getElementFromModal(new ByChained(step1RuralDeliveryDetailsFDCInput, step1RuralDeliveryDetailsInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(step1DeliveryDetailsElementLabel, LocaleWeb.PrimaryAddress.step1RuralDeliveryDetailsLabelTXT, true);
        assertTrue(step1DeliveryDetailsInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1RuralDeliveryDetailsFDCInput));
        errorElement.assertInLineErrors(step1RuralDeliveryDetailsError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1RuralDeliveryDetailsFDCInput, step1RuralDeliveryDetailsInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                userAddress.get(AutomationData.ProfileCustomerAddress.deliveryModeName));

        // hide field delivery details and check is not on screen
        WebElement step1DeliveryDetailsLabelNotOnScreen = null, step1DeliveryDetailsInputElementNotOnScreen = null;
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown), 0);
        try {
            step1AptElementLabelNotOnScreen = modal.getElementFromModal(step1RuralDeliveryDetailsLabel, AutomationData.WAIT_TIME_3S);
        } catch (Exception e) {
            assertNull(step1DeliveryDetailsLabelNotOnScreen);
        }
        try {
            step1AptInputElementNotOnScreen = modal.getElementFromModal(new ByChained(step1RuralDeliveryDetailsFDCInput, step1RuralDeliveryDetailsInput),
                    AutomationData.WAIT_TIME_3S);
        } catch (Exception e) {
            assertNull(step1DeliveryDetailsInputElementNotOnScreen);
        }
        // switch back to initial selected value
        errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown), step1RuralDeliveryModelDropDownSelectedValue);

        // Installation name (optional)
        WebElement step1InstallationNameElementLabel = ruralAddress.getElementFromAccordion(step1InstallationNameLabel, AutomationData.WAIT_TIME_3S);
        WebElement step1InstallationNameInputElement = ruralAddress.getElementFromAccordion(new ByChained(step1InstallationNameFDCInput, step1InstallationNameInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(step1InstallationNameElementLabel, LocaleWeb.PrimaryAddress.step1RuralDeliveryDetailsLabelTXT, true);
        assertTrue(step1InstallationNameInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationNameFDCInput));
        errorElement.assertInLineErrors(step1InstallationNameError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1InstallationNameFDCInput, step1InstallationNameInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationName));

        // Installation type (optional)
        WebElement step1InstallationTypeElementLabel = ruralAddress.getElementFromAccordion(step1InstallationTypeLabel, AutomationData.WAIT_TIME_1S);
        List<String> step1InstallationTypeDropDownValues = common.getDropDownValues(new ByChained(takeOver, selectStep1InstallationTypeDropDown), AutomationData.WAIT_TIME_3S);
        String step1InstallationTypeDropDownSelectedValue = common.getSelectedDropDownValue(new ByChained(takeOver, selectStep1InstallationTypeDropDown), AutomationData.WAIT_TIME_3S);

        verifyInnerText(step1InstallationTypeElementLabel, LocaleWeb.PrimaryAddress.step1InstallationTypeLabelTXT, true);
        assertThat(step1InstallationTypeDropDownValues, is(equalTo(Arrays.asList(LocaleWeb.PrimaryAddress.step1RuralInstallationTypeDropDownValues))));

        // check value from api is populated for installation type
        expectedValue = !userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationType).equals("")
                ? (String) userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationType)
                : LocaleWeb.PrimaryAddress.step1InstallationTypeDropDefault;
        assertTrue(common.getSelectedDropDownValue(new ByChained(takeOver, selectStep1InstallationTypeDropDown), AutomationData.WAIT_TIME_3S).toUpperCase().contains(expectedValue.toUpperCase()));

        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationTypeDropDown));
        errorElement.assertInLineErrors(step1InstallationTypeDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Installation details/label
        // force to reveal - installation details
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1InstallationTypeDropDown), 2);
        WebElement step1InstallationDetailsElementLabel = modal.getElementFromModal(step1InstallationDetailsLabel, AutomationData.WAIT_TIME_3S);
        WebElement step1InstallationDetailsInputElement = modal.getElementFromModal(new ByChained(step1InstallationDetailsFDCInput, step1InstallationDetailsInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(step1InstallationDetailsElementLabel, LocaleWeb.PrimaryAddress.step1InstallationDetailsLabelTXT, true);
        assertTrue(step1InstallationDetailsInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationDetailsFDCInput));
        errorElement.assertInLineErrors(step1InstallationDetailsError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1InstallationDetailsFDCInput, step1InstallationDetailsInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationQualifier));

        // hide field installation details and check is not on screen
        WebElement step1InstallationDetailsLabelNotOnScreen = null, step1InstallationDetailsInputElementNotOnScreen = null;
        scrollToElement(new ByChained(takeOver, selectStep1InstallationTypeDropDown));
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1InstallationTypeDropDown), 0);
        try {
            step1AptElementLabelNotOnScreen = modal.getElementFromModal(step1InstallationDetailsLabel, AutomationData.WAIT_TIME_3S);
        } catch (Exception e) {
            assertNull(step1InstallationDetailsLabelNotOnScreen);
        }
        try {
            step1AptInputElementNotOnScreen = modal.getElementFromModal(new ByChained(step1InstallationDetailsFDCInput, step1InstallationDetailsInput),
                    AutomationData.WAIT_TIME_3S);
        } catch (Exception e) {
            assertNull(step1InstallationDetailsInputElementNotOnScreen);
        }
        // switch back to initial selected value
        errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectStep1InstallationTypeDropDown), step1InstallationTypeDropDownSelectedValue);

        // accordion extra info
        Accordion extraInfo = new Accordion(step1AccordionExtraInfo, step1AccordionExtraInfoBody, step1AccordionExtraInfoButton);
        Boolean extraInfoExpanded = extraInfo.isExpanded(AutomationData.WAIT_TIME_1S);
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.extraDeliveryLotInfo).equals("") ||
                !userAddress.get(AutomationData.ProfileCustomerAddress.building).equals("") ||
                !userAddress.get(AutomationData.ProfileCustomerAddress.floor).equals("")) {
            assertTrue(extraInfoExpanded);
        } else {
            assertFalse(extraInfoExpanded);
            extraInfo.clickOnAccordion(AutomationData.WAIT_TIME_1S);
        }

        // Site/compartment, Lot/Concession (optional)
        WebElement step1ExtraInfoSiteLotElementLabel = modal.getElementFromModal(step1ExtraInfoSiteLotLabel, AutomationData.WAIT_TIME_3S);
        WebElement step1ExtraInfoSiteLotInputElement = modal.getElementFromModal(new ByChained(step1ExtraInfoSiteLotFDCInput, step1ExtraInfoSiteLotInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(step1ExtraInfoSiteLotElementLabel, LocaleWeb.PrimaryAddress.step1ExtraInfoSiteLotLabelTXT, true);
        assertTrue(step1ExtraInfoSiteLotInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ExtraInfoSiteLotFDCInput));
        errorElement.assertInLineErrors(step1ExtraInfoSiteLotError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1ExtraInfoSiteLotFDCInput, step1ExtraInfoSiteLotInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                userAddress.get(AutomationData.ProfileCustomerAddress.extraDeliveryLotInfo));

        // Building (optional)
        WebElement step1ExtraInfoBuildingElementLabel = modal.getElementFromModal(step1ExtraInfoBuildingLabel, AutomationData.WAIT_TIME_3S);
        WebElement step1ExtraInfoBuildingInputElement = modal.getElementFromModal(new ByChained(step1ExtraInfoBuildingFDCInput, step1ExtraInfoBuildingInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(step1ExtraInfoBuildingElementLabel, LocaleWeb.PrimaryAddress.step1ExtraInfoBuildingLabelTXT, true);
        assertTrue(step1ExtraInfoBuildingInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ExtraInfoBuildingFDCInput));
        errorElement.assertInLineErrors(step1ExtraInfoBuildingError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1ExtraInfoBuildingFDCInput, step1ExtraInfoBuildingInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                userAddress.get(AutomationData.ProfileCustomerAddress.building));

        // Floor (optional)
        WebElement step1ExtraInfoFloorElementLabel = modal.getElementFromModal(step1ExtraInfoFloorLabel, AutomationData.WAIT_TIME_3S);
        WebElement step1ExtraInfoFloorInputElement = modal.getElementFromModal(new ByChained(step1ExtraInfoFloorFDCInput, step1ExtraInfoFloorInput),
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(step1ExtraInfoFloorElementLabel, LocaleWeb.PrimaryAddress.step1ExtraInfoFloorLabelTXT, true);
        assertTrue(step1ExtraInfoFloorInputElement instanceof WebElement);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ExtraInfoFloorFDCInput));
        errorElement.assertInLineErrors(step1ExtraInfoFloorError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1ExtraInfoFloorFDCInput, step1ExtraInfoFloorInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                userAddress.get(AutomationData.ProfileCustomerAddress.floor));
    }

    @Override
    public void clickOnCancelButtonEditPrimaryAddressPageUI() throws Exception {
        WebElement cancelButton = modal.getElementFromModal(step1CancelBtn, AutomationData.WAIT_TIME_3S);
        cancelButton.click();
    }

    @Override
    public void validateBannerEditPrimaryAddressAndStayInPageUI() throws Exception {
        Banner banner = new Banner(bannerPrimaryAddress);

        // Check banner and click on stay
        WebElement bannerHeader = banner.getElementFromBanner(bannerPrimaryAddressHeader, AutomationData.WAIT_TIME_1S);
        WebElement bannerHeaderProgress = banner.getElementFromBanner(bannerPrimaryAddressProgress, AutomationData.WAIT_TIME_1S);
        WebElement bannerLeaveBtn = banner.getElementFromBanner(bannerPrimaryAddressBtnLeave, AutomationData.WAIT_TIME_1S);
        WebElement bannerStayBtn = banner.getElementFromBanner(bannerPrimaryAddressBtnStay, AutomationData.WAIT_TIME_1S);

        verifyInnerText(bannerHeader, LocaleWeb.PrimaryAddress.bannerHeaderTXT, true);
        verifyInnerText(bannerHeaderProgress, LocaleWeb.PrimaryAddress.bannerHeaderProgressTXT, true);
        verifyInnerText(bannerLeaveBtn, LocaleWeb.PrimaryAddress.bannerLeaveBtnTXT, true);
        verifyInnerText(bannerStayBtn, LocaleWeb.PrimaryAddress.bannerStayBtnTXT, true);

        bannerStayBtn.click();
    }

    @Override
    public void clickLeaveButtonBannerEditPrimaryAddressPageUI() throws Exception {
        Banner banner = new Banner(bannerPrimaryAddress);
        WebElement bannerLeaveBtn = banner.getElementFromBanner(bannerPrimaryAddressBtnLeave, AutomationData.WAIT_TIME_3S);
        bannerLeaveBtn.click();
    }

    @Override
    public void generateErrorsOnEditPrimaryAddressPageUI() throws Exception {
        // wipe out text and force errors
        // street number
        ElementInLineErrors errorElement = new ElementInLineErrors(new ByChained(takeOver, step1StreetNumberFDCInput));
        errorElement.wipeOutText(step1StreetNumberInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1StreetNumberInput, "3", AutomationData.WAIT_TIME_1S);
        // Apt type - reveal unit
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1unitDropDown));
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1UnitDropDown), 2);
        // apt number wipe out
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1AptNumberFDCInput));
        errorElement.wipeOutText(step1AptNumberInput, AutomationData.WAIT_TIME_1S);
        // city
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1CityFDCInput));
        errorElement.wipeOutText(step1CityInput, AutomationData.WAIT_TIME_1S);
        // province
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ProvinceDropDown));
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1ProvinceDropDown), 0);
        // postal code
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1PostalCodeFDCInput));
        errorElement.wipeOutText(step1PostalCodeInput, AutomationData.WAIT_TIME_1S);
        //DeliveryMode optional
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1RuralDeliveryModeDropDown));
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown), 2);
        // Delivery Details/label
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1RuralDeliveryDetailsFDCInput));
        errorElement.wipeOutText(step1RuralDeliveryDetailsInput, AutomationData.WAIT_TIME_1S);
        // Installation type (optional)
        scrollToElement(step1ContinueBtn);
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationTypeDropDown));
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1InstallationTypeDropDown), 2);
        // Installation details/label
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationDetailsFDCInput));
        errorElement.wipeOutText(step1InstallationDetailsInput, AutomationData.WAIT_TIME_1S);
        // click continue to force errors
        WebElement continueButton = modal.getElementFromModal(step1ContinueBtn, AutomationData.WAIT_TIME_3S);
        continueButton.click();

    }

    @Override
    public void validateInlineErrorsOnEditPrimaryAddressPageUI() throws Exception {
        // check errors
        // streetName
        ElementInLineErrors errorElement = new ElementInLineErrors(new ByChained(takeOver, step1StreetNameFDCInput));
        errorElement.assertInLineErrors(step1AptNumberInlineErrors, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.requiredFieldTXT), AutomationData.WAIT_TIME_3S, LocaleWeb.PrimaryAddress.requiredFieldTXT);
        errorElement.sendTextToInput(step1StreetNumberInput, "=", AutomationData.WAIT_TIME_1S);
        errorElement.sendTab(step1StreetNumberInput, AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1AptNumberInlineErrors, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.step1StreetNameOnlyCharactersRequiredTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.PrimaryAddress.step1StreetNameOnlyCharactersRequiredTXT);
        // apt number errors
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1AptNumberFDCInput));
        errorElement.assertInLineErrors(step1AptNumberInlineErrors, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.requiredFieldTXT), AutomationData.WAIT_TIME_3S, LocaleWeb.PrimaryAddress.requiredFieldTXT);
        errorElement.sendTextToInput(step1StreetNumberInput, "-", AutomationData.WAIT_TIME_1S);
        errorElement.sendTab(step1StreetNumberInput, AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1AptNumberInlineErrors, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.step1AptNumberOnlyCharactersRequiredTXT), AutomationData.WAIT_TIME_3S, LocaleWeb.PrimaryAddress.step1AptNumberOnlyCharactersRequiredTXT);
        // city
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1CityFDCInput));
        errorElement.wipeOutText(step1CityInput, AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1CityError, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.requiredFieldTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.PrimaryAddress.requiredFieldTXT);
        errorElement.sendTextToInput(step1CityInput, "-", AutomationData.WAIT_TIME_1S);
        errorElement.sendTab(step1CityInput, AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1CityError, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.step1CityOnlyCharactersRequiredTXT),
                AutomationData.WAIT_TIME_3S, LocaleWeb.PrimaryAddress.step1CityOnlyCharactersRequiredTXT);
        //province
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ProvinceDropDown));
        errorElement.assertInLineErrors(step1ProvinceDropDownError, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.requiredFieldTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.PrimaryAddress.requiredFieldTXT);
        // postal code
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1PostalCodeFDCInput));
        errorElement.assertInLineErrors(step1PostalCodeError, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.requiredFieldTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.PrimaryAddress.requiredFieldTXT);
        errorElement.sendTextToInput(step1PostalCodeInput, "-", AutomationData.WAIT_TIME_1S);
        errorElement.sendTab(step1PostalCodeInput, AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1PostalCodeError, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.step1PostalCodeFormatOnlyTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.PrimaryAddress.step1PostalCodeFormatOnlyTXT);
        //Delivery Details/Label
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1RuralDeliveryDetailsFDCInput));
        errorElement.assertInLineErrors(step1RuralDeliveryDetailsError, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.requiredFieldTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.PrimaryAddress.requiredFieldTXT);
        errorElement.sendTextToInput(step1RuralDeliveryDetailsInput, "-", AutomationData.WAIT_TIME_1S);
        errorElement.sendTab(step1RuralDeliveryDetailsInput, AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1RuralDeliveryDetailsError, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.step1DeliveryDetailsOnlyCharactersTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.PrimaryAddress.step1DeliveryDetailsOnlyCharactersTXT);
        // Installation details/label
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationDetailsFDCInput));
        errorElement.assertInLineErrors(step1InstallationDetailsError, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.requiredFieldTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.PrimaryAddress.requiredFieldTXT);
        errorElement.sendTextToInput(step1InstallationDetailsInput, "-", AutomationData.WAIT_TIME_1S);
        errorElement.sendTab(step1InstallationDetailsInput, AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1InstallationDetailsError, 1,
                Arrays.asList(LocaleWeb.PrimaryAddress.step1InstallationDetailsOnlyCharactersTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.PrimaryAddress.step1InstallationDetailsOnlyCharactersTXT);
    }

    @Override
    public void verifyUserIsInProfileAndPreferencesPageUI() throws Exception {
        scrollToElement(profilePreferencesPage);
        WebElement profilePReferencesTitle = findElementByAndTime(profilePreferencesPage, AutomationData.WAIT_TIME_3S);
        verifyInnerText(profilePReferencesTitle, LocaleWeb.PrimaryAddress.profilePreferencesTXT);
    }

    @Override
    public void getPrimaryAddressFromProfileAPI() throws Exception {
        try {
            Logger.logComment("Primary Address data setup");
            // set diff user Address
            setUserAddressToUpdate(LocaleWeb.PrimaryAddress.addressToUpdate);
            // set user Address
            BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
            setProductsFromApi((TreeMap) BOS_GetMyAccountSummary.getAllProductAccountsForClient(false));
            setUserAddressFromApi(BOS_GetProfileInfo.getAddressFromProfileInfo("primaryAddress"));
        } catch (Exception e) {
            Logger.logWarning("Exception in Primary Address data setup");
            e.printStackTrace();
        }
    }

    @Override
    public void editPrimaryAddressPageUI() throws Exception {
        HashMap<String, String> addressToUpdate = getUserAddressToUpdate();
        //verify fields info
        // streetNumber
        ElementInLineErrors errorElement = new ElementInLineErrors(new ByChained(takeOver, step1StreetNumberFDCInput));
        errorElement.wipeOutText(step1StreetNumberInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1StreetNumberInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.streetNumber),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1StreetNumberInlineErrors, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // streetName
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1StreetNameFDCInput));
        errorElement.wipeOutText(step1StreetNameInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1StreetNameInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.streetName),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1StreetNameInlineErrors, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // unit Type - apt
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1unitDropDown));
        errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectStep1UnitDropDown), addressToUpdate.get(AutomationData.ProfileCustomerAddress.apartmentSuiteType));
        errorElement.assertInLineErrors(step1UnitDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // apt number
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1AptNumberFDCInput));
        errorElement.wipeOutText(step1AptNumberInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1AptNumberInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1AptNumberInlineErrors, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // city
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1CityFDCInput));
        errorElement.wipeOutText(step1CityInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1CityInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.city),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1CityError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // province
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ProvinceDropDown));
        errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectStep1ProvinceDropDown),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.province));
        errorElement.assertInLineErrors(step1ProvinceDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // postalCode
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1PostalCodeFDCInput));
        errorElement.wipeOutText(step1PostalCodeInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1PostalCodeInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.postal),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1PostalCodeError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // accordion rural
        Accordion ruralAddress = new Accordion(step1AccordionRuralLocator, step1AccordionRuralBody, step1AccordionRuralButton);
        if (!ruralAddress.isExpanded(AutomationData.WAIT_TIME_3S)) {
            ruralAddress.clickOnAccordion(AutomationData.WAIT_TIME_3S);
        }

        // Delivery mode (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1RuralDeliveryModeDropDown));
        errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryModeType));
        errorElement.assertInLineErrors(step1RuralDeliveryModeDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Delivery Details/label
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1RuralDeliveryDetailsFDCInput));
        errorElement.wipeOutText(step1RuralDeliveryDetailsInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1RuralDeliveryDetailsInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryModeName),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1RuralDeliveryDetailsError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Installation name (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationNameFDCInput));
        errorElement.wipeOutText(step1InstallationNameInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1InstallationNameInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryInstallationName),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1InstallationNameError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Installation type (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationTypeDropDown));
        errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectStep1InstallationTypeDropDown),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryInstallationType));
        errorElement.assertInLineErrors(step1InstallationTypeDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Installation details/label
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationDetailsFDCInput));
        errorElement.wipeOutText(step1InstallationDetailsInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1InstallationDetailsInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryInstallationQualifier),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1InstallationDetailsError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // accordion extra info
        Accordion extraInfo = new Accordion(step1AccordionExtraInfo, step1AccordionExtraInfoBody, step1AccordionExtraInfoButton);
        if (!extraInfo.isExpanded(AutomationData.WAIT_TIME_1S)) {
            extraInfo.clickOnAccordion(AutomationData.WAIT_TIME_1S);
        }

        // Site/compartment, Lot/Concession (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ExtraInfoSiteLotFDCInput));
        errorElement.wipeOutText(step1ExtraInfoSiteLotInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1ExtraInfoSiteLotInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.extraDeliveryLotInfo),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1ExtraInfoSiteLotError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Building (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ExtraInfoBuildingFDCInput));
        errorElement.wipeOutText(step1ExtraInfoBuildingInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1ExtraInfoBuildingInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.building),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1ExtraInfoBuildingError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Floor (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ExtraInfoFloorFDCInput));
        errorElement.wipeOutText(step1ExtraInfoFloorInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1ExtraInfoFloorInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.floor),
                AutomationData.WAIT_TIME_1S);
        errorElement.assertInLineErrors(step1ExtraInfoFloorError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
    }

    @Override
    public void clickOnContinueButtonPrimaryAddressPageUI() throws Exception {
        // click continue button
        WebElement continueButton = modal.getElementFromModal(step1ContinueBtn, AutomationData.WAIT_TIME_3S);
        continueButton.click();
    }

    @Override
    public void validateEditPrimaryAddressSecondPageHeaderUI() throws Exception {
        //verify header and step details
        WebElement primaryAddressSecondPageTitle = modal.getElementFromModal(step2EditAddressPageTitle, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStepLabelSecondPageView = modal.getElementFromModal(stepLabel, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStepNameSecondPageView = modal.getElementFromModal(stepName, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStep2FdcLineSecondPageView = modal.getElementFromModal(step2FdcLine, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStep2TakeoverSeparatorSecondPageView = modal.getElementFromModal(takeoverSeparator, AutomationData.WAIT_TIME_3S);

        verifyInnerText(primaryAddressSecondPageTitle, LocaleWeb.PrimaryAddress.initialPageTitleTXT, true);
        verifyInnerText(primaryAddressStepLabelSecondPageView, LocaleWeb.PrimaryAddress.step2LabelTXT, true);
        verifyInnerText(primaryAddressStepNameSecondPageView, LocaleWeb.PrimaryAddress.step2NameTXT, true);
        String classFdcLineStep2 = primaryAddressStep2FdcLineSecondPageView.getAttribute("class");
        assertTrue(classFdcLineStep2.contains("progress complete"), " Assert if underLine for step 1 is highlighted " + classFdcLineStep2);
        assertTrue(primaryAddressStep2TakeoverSeparatorSecondPageView instanceof WebElement);
    }

    @Override
    public void validateEditPrimaryAddressSecondPageFooterUI() throws Exception {
        // takeover bottom
        WebElement primaryAddressStep2TakeoverSeparatorInitialViewBottom = modal.findElementByAndTime(takeoverSeparatorBottom, AutomationData.WAIT_TIME_3S);
        assertTrue(primaryAddressStep2TakeoverSeparatorInitialViewBottom instanceof WebElement);

        // texts
        WebElement primaryAddressStep2FooterShouldKnow = modal.findElementByAndTime(step2FooterShouldKnow, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressStep2FooterShouldKnow, LocaleWeb.PrimaryAddress.step2FooterShouldKnowTXT, true);

        WebElement primaryAddressStep2FooterShouldKnowMessage = modal.findElementByAndTime(step2FooterShouldKnowMessage, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressStep2FooterShouldKnowMessage, LocaleWeb.PrimaryAddress.step2FooterShouldKnowMessageTXT, true);

        WebElement primaryAddressStep2FooterPrivacyCode = modal.findElementByAndTime(step2FooterPrivacyCode, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressStep2FooterPrivacyCode, LocaleWeb.PrimaryAddress.privacyCodeTXT, true);

        // buttons
        WebElement cancelButton = modal.getElementFromModal(step2CancelBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(cancelButton, LocaleWeb.PrimaryAddress.cancelBtnTXT, true);

        WebElement continueButton = modal.getElementFromModal(step2UpdateBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(continueButton, LocaleWeb.PrimaryAddress.updateBtnTXT, true);

        WebElement editButton = modal.getElementFromModal(step2EditBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(editButton, LocaleWeb.PrimaryAddress.editBtnTXT, true);

        scrollToElement(step2EditBtn);
        // check privacy url and switch back to calling context page
        String winHandleBefore = getDriver().getWindowHandle();
        primaryAddressStep2FooterPrivacyCode.click();
        for (String winHandle : getDriver().getWindowHandles()) {
            if (!winHandle.equals(winHandleBefore))
                getDriver().switchTo().window(winHandle);
        }
        Assert.assertTrue(isBrowserLinkContainsUrl(LocaleWeb.PrimaryAddress.privacyPageURL),String.format("URL does not match %s", LocaleWeb.PrimaryAddress.privacyPageURL));
        getDriver().switchTo().window(winHandleBefore);
    }

    @Override
    public void validateEditPrimaryAddressSecondPageBodyCanadaPostValidationUI() throws Exception {
        HashMap<String, String> userAddressUpdate = getUserAddressToUpdate();

        //verify info
        // banner canada Post
        Banner step2ContactInfoSecondPageBannerCanadaPost = new Banner(new ByChained(takeOver, step2BannerAddress));
        step2ContactInfoSecondPageBannerCanadaPost.isBannerType(step2BannerAddressIconClass,
                "class", "icon notification-icon medium warning-yellow", AutomationData.WAIT_TIME_1S);
        String bannerTitle = step2ContactInfoSecondPageBannerCanadaPost
                .getBannerTitleOrContent(step2BannerAddressTitle, AutomationData.WAIT_TIME_1S);
        String bannerBody = step2ContactInfoSecondPageBannerCanadaPost
                .getBannerTitleOrContent(step2BannerAddressBody, AutomationData.WAIT_TIME_1S);
        assertEquals(bannerTitle, LocaleWeb.PrimaryAddress.step2BannerAddressTitleTXT, "assert canada post banner is: " + LocaleWeb.PrimaryAddress.step2BannerAddressTitleTXT);
        assertEquals(bannerBody, LocaleWeb.PrimaryAddress.step2BannerAddressBodyTXT, "assert canada post banner is: " + LocaleWeb.PrimaryAddress.step2BannerAddressBodyTXT);

        // canada post address
        WebElement step2ContactInfoCanadaPostElement = modal.getElementFromModal(step2ContactInfoCanadaPost, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step2ContactInfoCanadaPostElement, LocaleWeb.PrimaryAddress.step2ContactInfoCanadaPostTXT, true);

        WebElement step2UpdateAddressMessageCanadaPostElement = modal.getElementFromModal(step2UpdateAddressMessageCanadaPost, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step2UpdateAddressMessageCanadaPostElement, LocaleWeb.PrimaryAddress.step2UpdateAddressMessageTXT, true);

        // check address text
        // TODO more when format is confirmed
        WebElement step2ContactInfoAddressValueCanadaPostElement = modal.getElementFromModal(step2ContactInfoAddressValueCanadaPost, AutomationData.WAIT_TIME_3S);
        String address = step2ContactInfoAddressValueCanadaPostElement.getAttribute("innerText");
        assertTrue(address.contains(userAddressUpdate.get(AutomationData.ProfileCustomerAddress.city).toUpperCase()));
        String strPostal = userAddressUpdate.get(AutomationData.ProfileCustomerAddress.postal).toUpperCase();
        String postalToCompare = strPostal.substring(0, 3) + " " + strPostal.substring(3, 6);
        assertTrue(address.contains(postalToCompare));

    }

    @Override
    public void validateEditPrimaryAddressSecondPageBodyProductsUI() throws Exception {
        TreeMap<String, List<String>> clientProductsFromScreen = new TreeMap<>();
        TreeMap<String, List<String>> productsAPI = getProductsFromApi();

        // check products
        List<WebElement> productAll = modal.getElementsFromModal(step2ProductsAll, AutomationData.WAIT_TIME_3S);
        productAll.forEach(product -> {
            clientProductsFromScreen.computeIfAbsent(product.findElement(step2ProductName).getAttribute("innerText").trim(),
                    k -> new ArrayList<>()).add(product.findElement(step2ProductValue).getAttribute("innerText").trim());
        });

        assertEquals(clientProductsFromScreen, productsAPI, "Assert that products from screen are " + productsAPI);
    }

    @Override
    public void userClickOnEditButtonEditPrimaryAddressSecondPageUI() throws Exception {
        // click edit button
        WebElement editButton = modal.getElementFromModal(step2EditBtn, AutomationData.WAIT_TIME_3S);
        editButton.click();
    }

    @Override
    public void userValidatePreviousEnteredDataEditPrimaryAddressPageUI() throws Exception {
        HashMap<String, String> addressToUpdate = getUserAddressToUpdate();
        //verify fields info entered before
        // streetNumber
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1StreetNumberFDCInput, step1StreetNumberInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.streetNumber));

        // streetName
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1StreetNameFDCInput, step1StreetNameInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.streetName));

        // unit Type - apt
        assertEquals(common.getSelectedDropDownValue(new ByChained(takeOver, selectStep1UnitDropDown), AutomationData.WAIT_TIME_3S),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.apartmentSuiteType));

        // apt number
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1AptNumberFDCInput, step1AptNumberInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber));

        // city
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1CityFDCInput, step1CityInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.city));

        // province
        assertEquals(common.getSelectedDropDownValue(new ByChained(takeOver, selectStep1ProvinceDropDown), AutomationData.WAIT_TIME_3S),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.province));

        // postalCode
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1PostalCodeFDCInput, step1PostalCodeInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.postal));

        // accordion rural
        Accordion ruralAddress = new Accordion(step1AccordionRuralLocator, step1AccordionRuralBody, step1AccordionRuralButton);
        if (!ruralAddress.isExpanded(AutomationData.WAIT_TIME_3S)) {
            ruralAddress.clickOnAccordion(AutomationData.WAIT_TIME_3S);
        }

        // Delivery mode (optional)
        assertEquals(common.getSelectedDropDownValue(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown), AutomationData.WAIT_TIME_3S),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryModeType));

        // Delivery Details/label
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1RuralDeliveryDetailsFDCInput, step1RuralDeliveryDetailsInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryModeName));

        // Installation name (optional)
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1InstallationNameFDCInput, step1InstallationNameInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryInstallationName));

        // Installation type (optional)
        assertEquals(common.getSelectedDropDownValue(new ByChained(takeOver, selectStep1InstallationTypeDropDown), AutomationData.WAIT_TIME_3S),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryInstallationType));

        // Installation details/label
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1InstallationDetailsFDCInput, step1InstallationDetailsInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.deliveryInstallationQualifier));

        // accordion extra info
        Accordion extraInfo = new Accordion(step1AccordionExtraInfo, step1AccordionExtraInfoBody, step1AccordionExtraInfoButton);
        if (!extraInfo.isExpanded(AutomationData.WAIT_TIME_1S)) {
            extraInfo.clickOnAccordion(AutomationData.WAIT_TIME_1S);
        }
        // Site/compartment, Lot/Concession (optional)
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1ExtraInfoSiteLotFDCInput, step1ExtraInfoSiteLotInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.extraDeliveryLotInfo));

        // Building (optional)
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1ExtraInfoBuildingFDCInput, step1ExtraInfoBuildingInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.building));

        // Floor (optional)
        assertEquals(findElementByAndTime(new ByChained(takeOver, step1ExtraInfoFloorFDCInput, step1ExtraInfoFloorInput), AutomationData.WAIT_TIME_1S).getAttribute("value"),
                addressToUpdate.get(AutomationData.ProfileCustomerAddress.floor));

    }

    @Override
    public void userEnterDataNormalAddressEditPrimaryAddressPageUI() throws Exception {
        HashMap<String, String> userAddress = getUserAddressFromApi();
        ElementInLineErrors errorElement = null;
        // streetNumber
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1StreetNumberFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.streetNumber).equals("")) {
            errorElement.sendTextToInput(step1StreetNumberInput, userAddress.get(AutomationData.ProfileCustomerAddress.streetNumber),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1StreetNumberInlineErrors, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.wipeOutText(step1StreetNumberInput, AutomationData.WAIT_TIME_1S);
        }

        // streetName
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1StreetNameFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.streetName).equals("")) {
            errorElement.wipeOutText(step1StreetNameInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1StreetNameInput, userAddress.get(AutomationData.ProfileCustomerAddress.streetName),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1StreetNameInlineErrors, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.wipeOutText(step1StreetNameInput, AutomationData.WAIT_TIME_1S);
        }

        // unit Type - apt
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1unitDropDown));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.apartmentSuiteType).equals("")) {
            errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectStep1UnitDropDown),
                    userAddress.get(AutomationData.ProfileCustomerAddress.apartmentSuiteType));
            errorElement.assertInLineErrors(step1UnitDropDownError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1UnitDropDown), 0);
        }

        // apt number
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1AptNumberFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber).equals("") &&
                !userAddress.get(AutomationData.ProfileCustomerAddress.apartmentSuiteType).equals(LocaleWeb.PrimaryAddress.step1UnitDropDownDefault)) {
            errorElement.wipeOutText(step1AptNumberInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1AptNumberInput, userAddress.get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1AptNumberInlineErrors, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            try {
                errorElement.wipeOutText(step1AptNumberInput, AutomationData.WAIT_TIME_1S);
            } catch (Exception e) {
                Logger.logWarning("Apartment number not present on screen - nothing to delete");
            }
        }

        // city
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1CityFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.city).equals("")) {
            errorElement.wipeOutText(step1CityInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1CityInput, userAddress.get(AutomationData.ProfileCustomerAddress.city),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1CityError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.wipeOutText(step1CityInput, AutomationData.WAIT_TIME_1S);
        }

        // province
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ProvinceDropDown));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.province).equals(LocaleWeb.Provinces.provinceDropDefault)) {
            errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectStep1ProvinceDropDown),
                    LocaleWeb.Provinces.provinces.get(userAddress.get(AutomationData.ProfileCustomerAddress.province)));
            errorElement.assertInLineErrors(step1ProvinceDropDownError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1ProvinceDropDown), 0);
        }

        // postalCode
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1PostalCodeFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.postal).equals("")) {
            errorElement.wipeOutText(step1PostalCodeInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1PostalCodeInput, userAddress.get(AutomationData.ProfileCustomerAddress.postal),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1PostalCodeError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.wipeOutText(step1PostalCodeInput, AutomationData.WAIT_TIME_1S);
        }

        // accordion rural
        Accordion ruralAddress = new Accordion(step1AccordionRuralLocator, step1AccordionRuralBody, step1AccordionRuralButton);
        if (!ruralAddress.isExpanded(AutomationData.WAIT_TIME_3S)) {
            ruralAddress.clickOnAccordion(AutomationData.WAIT_TIME_3S);
        }

        // Delivery mode (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1RuralDeliveryModeDropDown));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.province).equals(LocaleWeb.PrimaryAddress.step1RuralDeliveryModeDropDefault)) {
            errorElement.selectOptionByPartialText(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown),
                    userAddress.get(AutomationData.ProfileCustomerAddress.deliveryModeType));
            errorElement.assertInLineErrors(step1RuralDeliveryModeDropDownError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.selectDropdownByIndex(new ByChained(takeOver, selectRuralStep1DeliveryModeDropDown), 0);
        }

        // Delivery Details/label
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1RuralDeliveryDetailsFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.deliveryModeName).equals("")) {
            errorElement.wipeOutText(step1RuralDeliveryDetailsInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1RuralDeliveryDetailsInput, userAddress.get(AutomationData.ProfileCustomerAddress.deliveryModeName),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1RuralDeliveryDetailsError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            try {
                errorElement.wipeOutText(step1RuralDeliveryDetailsInput, AutomationData.WAIT_TIME_1S);
            } catch (Exception e) {
                Logger.logWarning("Delivery Details not present on screen - nothing to delete");
            }
        }

        // Installation name (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationNameFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationName).equals("")) {
            errorElement.wipeOutText(step1InstallationNameInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1InstallationNameInput, userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationName),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1InstallationNameError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.wipeOutText(step1InstallationNameInput, AutomationData.WAIT_TIME_1S);
        }

        // Installation type (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationTypeDropDown));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.province).equals(LocaleWeb.PrimaryAddress.step1InstallationTypeDropDefault)) {
            errorElement.selectOptionByPartialText(new ByChained(takeOver, selectStep1InstallationTypeDropDown),
                    userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationType));
            errorElement.assertInLineErrors(step1InstallationTypeDropDownError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.selectDropdownByIndex(new ByChained(takeOver, selectStep1InstallationTypeDropDown), 0);
        }

        // Installation details/label
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1InstallationDetailsFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationQualifier).equals("")){
            errorElement.wipeOutText(step1InstallationDetailsInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1InstallationDetailsInput, userAddress.get(AutomationData.ProfileCustomerAddress.deliveryInstallationQualifier),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1InstallationDetailsError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        }else{
            try {
                errorElement.wipeOutText(step1InstallationDetailsInput, AutomationData.WAIT_TIME_1S);
            } catch (Exception e) {
                Logger.logWarning("Installation details not present on screen - nothing to delete");
            }
        }


        // accordion extra info
        Accordion extraInfo = new Accordion(step1AccordionExtraInfo, step1AccordionExtraInfoBody, step1AccordionExtraInfoButton);
        if (!extraInfo.isExpanded(AutomationData.WAIT_TIME_1S)) {
            extraInfo.clickOnAccordion(AutomationData.WAIT_TIME_1S);
        }

        // Site/compartment, Lot/Concession (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ExtraInfoSiteLotFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.extraDeliveryLotInfo).equals("")) {
            errorElement.wipeOutText(step1ExtraInfoSiteLotInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1ExtraInfoSiteLotInput, userAddress.get(AutomationData.ProfileCustomerAddress.extraDeliveryLotInfo),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1ExtraInfoSiteLotError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.wipeOutText(step1ExtraInfoSiteLotInput, AutomationData.WAIT_TIME_1S);
        }

        // Building (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ExtraInfoBuildingFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.building).equals("")) {
            errorElement.wipeOutText(step1ExtraInfoBuildingInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1ExtraInfoBuildingInput, userAddress.get(AutomationData.ProfileCustomerAddress.building),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1ExtraInfoBuildingError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.wipeOutText(step1ExtraInfoBuildingInput, AutomationData.WAIT_TIME_1S);
        }

        // Floor (optional)
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ExtraInfoFloorFDCInput));
        if (!userAddress.get(AutomationData.ProfileCustomerAddress.floor).equals("")) {
            errorElement.wipeOutText(step1ExtraInfoFloorInput, AutomationData.WAIT_TIME_1S);
            errorElement.sendTextToInput(step1ExtraInfoFloorInput, userAddress.get(AutomationData.ProfileCustomerAddress.floor),
                    AutomationData.WAIT_TIME_1S);
            errorElement.assertInLineErrors(step1ExtraInfoFloorError, 0,
                    new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        } else {
            errorElement.wipeOutText(step1ExtraInfoFloorInput, AutomationData.WAIT_TIME_1S);
        }
    }

    @Override
    public void userValidateEditPrimaryAddressSecondPageNormalAddressUI() throws Exception {
        HashMap<String, String> userAddress = getUserAddressFromApi();
        WebElement step2ContactInfoSecondPageBannerCanadaPost = null;

        try {
            step2ContactInfoSecondPageBannerCanadaPost = getElementChainedByAndTime(takeOver, step2BannerAddress, AutomationData.WAIT_TIME_3S);
        } catch (Exception e) {
        }
        assertNull(step2ContactInfoSecondPageBannerCanadaPost);
        WebElement step2ContactInfoSecondPage = modal.getElementFromModal(step2ContactInfo, AutomationData.WAIT_TIME_3S);
        WebElement step2UpdateAddressMessageSecondPage = modal.getElementFromModal(step2UpdateAddressMessage, AutomationData.WAIT_TIME_3S);

        verifyInnerText(step2ContactInfoSecondPage, LocaleWeb.PrimaryAddress.step2ContactInfoTXT, true);
        verifyInnerText(step2UpdateAddressMessageSecondPage, LocaleWeb.PrimaryAddress.step2UpdateAddressMessageTXT, true);

        // check address text
        // TODO more when format is confirmed
        WebElement step2ContactInfoAddressSecondPage = modal.getElementFromModal(step2ContactInfoAddress, AutomationData.WAIT_TIME_3S);
        String address = step2ContactInfoAddressSecondPage.getAttribute("innerText");
        assertTrue(address.contains(userAddress.get(AutomationData.ProfileCustomerAddress.city).toUpperCase()));
        String strPostal = userAddress.get(AutomationData.ProfileCustomerAddress.postal).toUpperCase();
        String postalToCompare = strPostal.substring(0, 3) + " " + strPostal.substring(3, 6);
        assertTrue(address.contains(postalToCompare));
    }

    @Override
    public void userEnterDataEditPrimaryAddressErrorPageUI() throws Exception {
        // province - setup wrong province to trigger error page
        ElementInLineErrors errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ProvinceDropDown));
        errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectStep1ProvinceDropDown),
                LocaleWeb.Provinces.provinces.get("QC"));
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1PostalCodeFDCInput));
        errorElement.wipeOutText(step1PostalCodeInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1PostalCodeInput, "J4J4W1", AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void userValidatePrimaryAddressSecondErrorPageUI() throws Exception {
        // error page title
        WebElement primaryAddressSecondPageTitle = modal.getElementFromModal(step2EditAddressPageTitle, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressSecondPageTitle, LocaleWeb.PrimaryAddress.initialPageTitleTXT, true);

        WebElement primaryAddressSecondOops = modal.getElementFromModal(primaryAddressErrorOops, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressSecondOops, LocaleWeb.PrimaryAddress.primaryAddressSecondOopsTXT, true);

        WebElement primaryAddressErrorMessageElement = modal.getElementFromModal(primaryAddressErrorMessage, AutomationData.WAIT_TIME_3S);
        verifyInnerText(primaryAddressErrorMessageElement, LocaleWeb.PrimaryAddress.primaryAddressErrorMessageTXT, true);

        // buttons
        WebElement step2ErrorPageCancelBtnButton = modal.getElementFromModal(step2ErrorPageCancelBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step2ErrorPageCancelBtnButton, LocaleWeb.PrimaryAddress.cancelBtnTXT, true);

        WebElement step2ErrorPageBackBtnButton = modal.getElementFromModal(step2ErrorPageBackBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(step2ErrorPageBackBtnButton, LocaleWeb.PrimaryAddress.backBtnTXT, true);
    }

    @Override
    public void userClickPrimaryAddressErrorPageBackButtonUI() throws Exception {
        // click back Button
        WebElement step2ErrorPageBackBtnButton = modal.getElementFromModal(step2ErrorPageBackBtn, AutomationData.WAIT_TIME_3S);
        step2ErrorPageBackBtnButton.click();
    }

    @Override
    public void userEnterDataToRemoveAddressErrorPageUI() throws Exception {
        HashMap<String, String> addressToUpdate = getUserAddressToUpdate();
        // province - setup  province to remove error page
        ElementInLineErrors errorElement = new ElementInLineErrors(new ByChained(takeOver, step1ProvinceDropDown));
        errorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectStep1ProvinceDropDown),
                LocaleWeb.Provinces.provinces.get("ON"));
        errorElement = new ElementInLineErrors(new ByChained(takeOver, step1PostalCodeFDCInput));
        errorElement.wipeOutText(step1PostalCodeInput, AutomationData.WAIT_TIME_1S);
        errorElement.sendTextToInput(step1PostalCodeInput, addressToUpdate.get(AutomationData.ProfileCustomerAddress.postal),
                AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void userClickUpdateButtonOnSecondPageUI() throws Exception {
        // click Update Button Second page
        WebElement step2UpdateBtnButton = modal.getElementFromModal(step2UpdateBtn, AutomationData.WAIT_TIME_3S);
        step2UpdateBtnButton.click();
    }

    @Override
    public void userValidatePrimaryAddressHeaderOnConfirmationPageUI() throws Exception {
        //verify header and step details
        WebElement primaryAddressStep3PageTitle = modal.getElementFromModal(step3EditAddressPageTitle, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStep3Label = modal.getElementFromModal(stepLabel, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStep3Name = modal.getElementFromModal(stepName, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStep3FdcLine = modal.getElementFromModal(step3FdcLine, AutomationData.WAIT_TIME_3S);
        WebElement primaryAddressStep3TakeoverSeparator = modal.getElementFromModal(takeoverSeparator, AutomationData.WAIT_TIME_3S);

        verifyInnerText(primaryAddressStep3PageTitle, LocaleWeb.PrimaryAddress.initialPageTitleTXT, true);
        verifyInnerText(primaryAddressStep3Label, LocaleWeb.PrimaryAddress.step3LabelTXT, true);
        verifyInnerText(primaryAddressStep3Name, LocaleWeb.PrimaryAddress.step3NameTXT, true);
        String classFdcLineStep1 = primaryAddressStep3FdcLine.getAttribute("class");
        assertTrue(classFdcLineStep1.contains("progress complete"), " Assert if underLine for step 1 is highlighted " + classFdcLineStep1);
        assertTrue(primaryAddressStep3TakeoverSeparator instanceof WebElement);
    }

    @Override
    public void userValidatePrimaryAddressFooterOnConfirmationPageUI() throws Exception {
        // takeover bottom
        WebElement primaryAddressStep3TakeoverSeparatorInitialViewBottom = modal.findElementByAndTime(takeoverSeparatorBottom, AutomationData.WAIT_TIME_3S);
        assertTrue(primaryAddressStep3TakeoverSeparatorInitialViewBottom instanceof WebElement);

        // buttons
        WebElement okayButton = modal.getElementFromModal(okayBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(okayButton, LocaleWeb.PrimaryAddress.okayBtnTXT, true);
    }

    @Override
    public void userClickOkayButtonOnConfirmationPageUI() throws Exception {
        // click Okay button
        WebElement okayButton = modal.getElementFromModal(okayBtn, AutomationData.WAIT_TIME_3S);
        okayButton.click();
    }
}
