package com.quantum.steps.ui.reorderCheques;

import com.quantum.interfaces.ReorderChequesInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class ReorderChequesBase extends PageObject_Base implements ReorderChequesInterface {

    protected ThreadLocal<String> accountSelected = new ThreadLocal<>();
    protected ThreadLocal<List<String>> acctList = new ThreadLocal<>();
    private static By reorderChequesHeading = By.xpath(String.format("//app-inline-takeover//span[contains(text(),'%s')]", LocaleWeb.BankingServices.reorderChequesTile));
    // Reorder Cheques - Step 1
    private static By reorderChequesStepper1 = By.xpath("//fdc-stepper-group//span[contains(@class,'step label')]");
    private static By reorderChequesStepperDetails = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.ReorderCheque.reorderChequesStepperDetails));
    private static By step1WarningBanner = By.xpath("//fdc-notification-banner[@id='reorder-cheque-step-1reorder-cheques-step-1-notification']");
    private static By step1WarningBannerHeading = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.ReorderCheque.reorderChequesWarningBannerHeader));
    private static By step1WarningBannerTxt = By.xpath("//fdc-notification-banner[@id='reorder-cheque-step-1reorder-cheques-step-1-notification']//p[@class='regular']");
    private static By step1WarningBannerCloseBtn = By.xpath("//fdc-notification-banner[@id='reorder-cheque-step-1reorder-cheques-step-1-notification']//button");
    private static By step1useOfFormTxt = By.xpath("//form[contains(@class,'ng-invalid')]//p[contains(@class,'fdc-body1')]");
    private static By step1optionalTxt = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.ReorderCheque.reorderChequesOptionalTxt));
    private static By step1AccountLabel = By.xpath("//fdc-dropdown[@id='reorder-cheque-step-1-index-account']//label");
    private static By step1AccountDrpdwn = By.xpath("//fdc-dropdown[@id='reorder-cheque-step-1-index-account']//select");
    private final By reorderChequePage1BodyBy = By.xpath("//*[@class='takeover-body']");
    private final By reorderChequePage1BodyYourAccountFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='account']");
    private final By reorderChequePage1BodyYourAccountFDCSelectDropDownBy = By.xpath(".//select[contains(@class,'select')]");
    private static By step1AccountDrpdwnDefaultTxt = By.xpath(String.format("//fdc-dropdown[@id='reorder-cheque-step-1-index-account']//option[contains(text(),'%s')]",LocaleWeb.ReorderCheque.reorderChequesAccountDrpDwnDefaultValue));
    private static By step1AccountInlineErr = By.xpath(String.format("//fdc-inline-error//span[contains(text(),'%s')]", LocaleWeb.ReorderCheque.reorderChequesAccountDrpDwnInlineErr));
    private static By step1CalloutHeader = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.ReorderCheque.reorderChequesCalloutHeader));
    private static By step1CalloutTxt = By.xpath("//div[contains(@class,'heads-up-container')]//p");
    private static By step1AccountSelectedXpath = By.xpath(".//select[contains(@class,'select')]//option[@selected='true']");

    // Reorder Cheques - Step 2
    private final By step2StepperDetails = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.ReorderCheque.reorderChequesStepper2Details));
    private final By step2PageTitle = By.xpath(String.format("//h2[contains(text(),'%s')]",LocaleWeb.ReorderCheque.reorderChequesStepper2Details));
    private final By step2BodyTxt = By.xpath("//div[@class='takeover-body']//div[@class='mb-32p']");
    private final By step2AccountLabel = By.xpath(String.format("//div[contains(text(),'%s')]",LocaleWeb.ReorderCheque.reorderChequesAccountLabel));
    private final By step2AccountValue = By.xpath(String.format("//div[@class='takeover-body']//div[contains(text(),'%s')]//following-sibling::div",LocaleWeb.ReorderCheque.reorderChequesAccountLabel));
    private final By step2EditBtn = By.xpath("//fdc-button[@id='reorder-cheque-step-2-inline-takeover-takeover-secondary-button']//button");

    //Reorder Cheques - Step 3
    private static By step3StepperDetails = By.id("reorder-cheques-step-3-takeover-takeover-stepper-step-name");
    private static By step3SubHeading = By.xpath("//app-reorder-cheques-step3//h1[@id='reorder-cheques-step-3-title']");
    private static By step3BodyTxtHead = By.xpath("//div[@id='reorder-cheques-step-3']//div[@class='fdc-body1']");
    private static By step3BodyTxt = By.xpath("//div[@id='reorder-cheques-step-3']//div[@class='fdc-body1 mt-24p']");
    private static By step3RefNum = By.id("reorder-cheques-step-3-reference");
    private static By step3PrintLink = By.xpath("//fdc-print-button[@id='reorder-cheques-step-3-print-button']//a");

    private static List<By> primaryButtonBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='reorder-cheque-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='reorder-cheque-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='reorder-cheque-step-2-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='reorder-cheques-step-3-takeover-takeover-primary-button']//button"));

    private static List<By> exitButtonsBys =
            List.of(By.xpath("//*[@id='reorder-cheque-step-1-inline-takeover-takeover-bottom-link']//button"),
                    By.xpath("//*[@id='reorder-cheque-step-1-inline-takeover-takeover-bottom-link']//button"));

    private List<Takeover> takeovers =
            List.of(new Takeover(By.xpath("//app-reorder-cheque-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-reorder-cheque-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-reorder-cheque-step2//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-reorder-cheques-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> stepLabelBys =
            List.of(By.id("reorder-cheque-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("reorder-cheque-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("reorder-cheque-step-2-inline-takeover-takeover-stepper-step-label"),
                    By.id("reorder-cheques-step-3-takeover-takeover-stepper-step-label"));

    private static List<By> cancelButtonsBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='reorder-cheque-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='reorder-cheque-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='reorder-cheque-step-2-inline-takeover-takeover-bottom-link']"));

    /**
     *Get the account selected in Account dropdown
     * @return
     */
    public String getAccountSelected() {
       Logger.logAction("Getting the account selected in the Account dropdown");
        return accountSelected.get();
    }

    /**
     * Set the account to be selected in the Accounts dropdown
     * @param accountToBeSelected
     */
    public void setAccountSelected(String accountToBeSelected) {
        Logger.logAction("Setting the account to be Selected in the Account dropdown on Reorder Cheques");
        accountSelected.set(accountToBeSelected);
    }

    /**
     * Get the list of eligible Accounts to be displayed in the Accounts dropdown
     * @return
     */
    public List<String> getAcctList() {
        Logger.logAction("Getting the list of accounts eligible to be displayed on Accounts dropdown");
        return acctList.get();
    }

    /**
     * Set the list of eligible Accounts to be displayed in the Accounts dropdown
     * @param eligibleAcctList
     */
    public void setAcctList(List<String> eligibleAcctList) {
        Logger.logAction("Setting the list of accounts eligible to be displayed on Accounts dropdown");
        acctList.set(eligibleAcctList);
    }

    /**
     * Verify the content of Reorder Cheques Step 1 of 3 takeover
     * @throws Exception
     */
    @Override
    public void verifyReorderChequesStep1Content() throws Exception {
        Logger.logAction("Verifying the content of Reorder Cheques Step 1 of 3");
        //Verify Reorder cheques header
        accountSummary.verifyTextByLocatorAndExpectedText(reorderChequesHeading,LocaleWeb.BankingServices.reorderChequesTile);
        //Verify Reorder cheques Stepper text
        accountSummary.verifyTextByLocatorAndExpectedText(reorderChequesStepper1,LocaleWeb.ReorderCheque.reorderChequeStepper1Txt);
        accountSummary.verifyTextByLocatorAndExpectedText(reorderChequesStepperDetails,LocaleWeb.ReorderCheque.reorderChequesStepperDetails);
        //Verify Warning Banner text
        accountSummary.verifyTextByLocatorAndExpectedText(step1WarningBannerHeading,LocaleWeb.ReorderCheque.reorderChequesWarningBannerHeader);
        accountSummary.verifyTextByLocatorAndExpectedText(step1WarningBannerTxt,LocaleWeb.ReorderCheque.reorderChequesWarningBannerBody);
        //Verify Use of form text
        accountSummary.verifyTextByLocatorAndExpectedText(step1useOfFormTxt,LocaleWeb.ReorderCheque.reorderChequesUseOfFormTxt);
        //Verify Optional text
        accountSummary.verifyTextByLocatorAndExpectedText(step1optionalTxt,LocaleWeb.ReorderCheque.reorderChequesOptionalTxt);
        //Verify Account Label text
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountLabel,LocaleWeb.ReorderCheque.reorderChequesAccountLabel);
        //Verify Default Account dropdown text
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountDrpdwnDefaultTxt,LocaleWeb.ReorderCheque.reorderChequesAccountDrpDwnDefaultValue);
        //Verify Callout text
        accountSummary.verifyTextByLocatorAndExpectedText(step1CalloutHeader,LocaleWeb.ReorderCheque.reorderChequesCalloutHeader);
        accountSummary.verifyTextByLocatorAndExpectedText(step1CalloutTxt,LocaleWeb.ReorderCheque.reorderChequesCalloutTxt);
    }

    /**
     * Verify the user is on Reorder Cheques Step X
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        Logger.logAction(String.format("Verifying the stepper on %s of Reorder Cheques",currentStep));
        waitForAnElementPresenceToBeLocatedBy(stepLabelBys.get(currentStep),AutomationData.WAIT_TIME_20S);
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    /**
     * User clicks Primary button on Reorder Cheqyes Step X
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void clickPrimaryButtonOnStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Primary button on Step %s of Reorder Cheques",currentStep));
        waitForAnElementPresenceToBeLocatedBy(primaryButtonBys.get(currentStep),AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    /**
     * User selects the first account which is eligible from the Accounts dropdown
     * @throws Exception
     */
    @Override
    public void userSelectsFirstAccountFromDropdown() throws Exception{
        Logger.logAction("Selecting Account from the account dropdown");
        List<String> acctListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.ReorderCheque.reorderChequesAccountDrpDwnDefaultValue).stream(),
                                getAcctList().stream())
                        .collect(Collectors.toList());
        String acctList = acctListDrop.get(1);
        Logger.logComment(String.format("Account to be selected is '%s'",acctList));
        common.selectMenuAndClickOnOption(new ByChained(reorderChequePage1BodyBy, reorderChequePage1BodyYourAccountFDCSelectBy, reorderChequePage1BodyYourAccountFDCSelectDropDownBy), 1,
                acctList, AutomationData.WAIT_TIME_3S);
        String accountSelected = common.getSelectedDropDownValue(new ByChained(reorderChequePage1BodyBy, reorderChequePage1BodyYourAccountFDCSelectBy, reorderChequePage1BodyYourAccountFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        setAccountSelected(accountSelected);
    }

    /**
     * Verify mandatory inline error for Accounts dropdown field
     * @throws Exception
     */
    @Override
    public void verifyAccountMandatoryInlineError() throws Exception{
        Logger.logAction("Verifying the inline error message when Account is not selected");
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountInlineErr,LocaleWeb.ReorderCheque.reorderChequesAccountDrpDwnInlineErr);
    }

    /**
     * Setting accounts eligble to be displayed in the Accounts dropdown from the API
     * @throws Exception
     */
    @Override
    public void setupExecutionData() throws Exception {
        Logger.logAction("Fetching Account list from BOS API based on entitlement");
        setAcctList(BOS_Base.getAcctList(AutomationData.ACCT_DROPDOWN_LIST.REORDERCHEQUES));
    }

    /**
     * Verifying Cancel banner content on Step x of Reorder Cheques
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyCancelBannerReorderChequesStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Verifying the content of Cancel Banner Warning %s of Reorder Cheques",currentStep));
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
     * Click "Leave" CTA of Cancel Banner on Step x of Reorder Cheques
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnLeaveButtonReorderChequesStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Leave button on Step %s of Reorder Cheques",currentStep));
        takeovers.get(currentStep).clickOnLeaveButton();
    }

    /**
     * Click "Stay" CTA of Cancel Banner on Step x of Reorder Cheques
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnStayButtonReorderChequesStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Stay button on Step %s of Reorder Cheques",currentStep));
        takeovers.get(currentStep).clickOnStayButton();
    }

    /**
     * Click "Cancel" CTA on Step x of Reorder Cheques
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnCancelButtonReorderChequesStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Cancel button on Step %s of Reorder Cheques",currentStep));
        takeovers.get(currentStep).clickOnExitButton(cancelButtonsBys.get(currentStep));
    }

    /**
     * Verify content of Reorder cheques Step 2
     * @throws Exception
     */
    @Override
    public void verifyReorderChequesStep2Content() throws Exception{
        Logger.logAction("Verifying the content of Reorder cheques - Step 2 of 3");
        //Verify Reorder Cheques Step 2 - Page title
        accountSummary.verifyTextByLocatorAndExpectedText(reorderChequesHeading,LocaleWeb.BankingServices.reorderChequesTile);
        //Verify Reorder Cheques Step 2 - Stepper
        accountSummary.verifyTextByLocatorAndExpectedText(reorderChequesStepper1,LocaleWeb.ReorderCheque.reorderChequesStepper2Txt);
        accountSummary.verifyTextByLocatorAndExpectedText(step2StepperDetails,LocaleWeb.ReorderCheque.reorderChequesStepper2Details);
        //Verify Reorder Cheques Step 2 - Body title and Text
        accountSummary.verifyTextByLocatorAndExpectedText(step2PageTitle,LocaleWeb.ReorderCheque.reorderChequesStepper2Details);
        accountSummary.verifyTextByLocatorAndExpectedText(step2BodyTxt,LocaleWeb.ReorderCheque.reorderChequesBodyTxt);
        //Verify Reorder Cheques Step 2 - Account field label and Value selected in Step 1
        accountSummary.verifyTextByLocatorAndExpectedText(step2AccountLabel,LocaleWeb.ReorderCheque.reorderChequesAccountLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step2AccountValue, getAccountSelected());
        //Verify Reorder Cheques Step 2 - CTA's
        accountSummary.verifyTextByLocatorAndExpectedText(step2EditBtn,LocaleWeb.ReorderCheque.reorderChequesEditBtn);
        accountSummary.verifyTextByLocatorAndExpectedText(cancelButtonsBys.get(2),LocaleWeb.ReorderCheque.reorderChequesCancelBtn);
        accountSummary.verifyTextByLocatorAndExpectedText(primaryButtonBys.get(2),LocaleWeb.ReorderCheque.reorderChequesContinueBtn);
    }

    /**
     * Validate Edit button functionality - Reorder Cheques Step 2
     */
    public void validateEditButtonFunctionalityReorderCheques() throws Exception{
        Logger.logAction("Verifying Edit button functionality");
        Logger.logComment("Click on Edit button - Reorder Cheques Step 2");
        clickElementBy(step2EditBtn,AutomationData.WAIT_TIME_5S);
        verifyUserIsOnTakeoverStepX(1);
        Logger.logComment("Verifying the values selected previously is still present.");
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountSelectedXpath,getAccountSelected());
    }

    /**
     * Verify content on Reorder Cheques Step 3
     */
    @Override
    public void verifyReorderChequesStep3Content() throws Exception{
        Logger.logAction("Verifying content on Reorder Cheques Step 3 of 3 ");
        //Verify Reorder Cheques Step 3 - Page title
        accountSummary.verifyTextByLocatorAndExpectedText(reorderChequesHeading,LocaleWeb.BankingServices.reorderChequesTile);
        //Verify Reorder Cheques Step 3 - Stepper
        accountSummary.verifyTextByLocatorAndExpectedText(reorderChequesStepper1,LocaleWeb.ReorderCheque.reorderChequesStepper3Txt);
        accountSummary.verifyTextByLocatorAndExpectedText(step3StepperDetails,LocaleWeb.ReorderCheque.reorderChequesStepper3Details);
        //Verify Reorder Cheques Step 3 - Body
        accountSummary.verifyTextByLocatorAndExpectedText(step3SubHeading,LocaleWeb.ReorderCheque.reorderChequesSubHeader);
        accountSummary.verifyTextByLocatorAndExpectedText(step3BodyTxtHead,LocaleWeb.ReorderCheque.reorderChequesStep3BodyTxtHeading);
        accountSummary.verifyTextByLocatorAndExpectedText(step3BodyTxt,LocaleWeb.ReorderCheque.reorderChequesStep3BodyTxt);
        //Verify Reorder Cheques Step 3 - Reference #
        accountSummary.verifyTextByLocatorAndExpectedText(step3RefNum,LocaleWeb.ReorderCheque.reorderChequesRefNum);
        //Verify Reorder Cheques Step 3 - Print and Done CTA
        accountSummary.verifyTextByLocatorAndExpectedText(step3PrintLink,LocaleWeb.ReorderCheque.reorderChequesPrintLink);
        accountSummary.verifyTextByLocatorAndExpectedText(primaryButtonBys.get(3),LocaleWeb.ReorderCheque.reorderChequesDoneBtn);
    }
}
