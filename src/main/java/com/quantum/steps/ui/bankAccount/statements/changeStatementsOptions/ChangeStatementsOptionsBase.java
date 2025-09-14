package com.quantum.steps.ui.bankAccount.statements.changeStatementsOptions;

import com.quantum.interfaces.ChangeStatementsOptionsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import com.quantum.steps.ui.globals.freddy.TermsAndConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.stream.Collectors;

public abstract class ChangeStatementsOptionsBase extends PageObject_Base implements ChangeStatementsOptionsInterface {
    private Takeover takeover = new Takeover(By.cssSelector("app-inline-takeover"), 3);
    private static ThreadLocal<String> accountName = new ThreadLocal<>();
    private static final By statementOptionsContainerBy = By.xpath("//app-inline-takeover");
    private By accountHeader = By.xpath("//h3[contains(@class,'fdc-title1 block')]");
    private By continueBtnDisabled = By.xpath("//fdc-button[@id='takeover-primary-button']//button[contains(@class,'disabled')]");
    private By changeAllEStatementBtn = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.ChangeStatementOptions.changeAllToEStatements));
    private By step2Header = By.xpath(String.format("//h2[contains(text(),\"%s\")]", LocaleWeb.ChangeStatementOptions.step2Header));
    private By warningBanner = By.xpath("//app-inline-takeover//fdc-notification-banner/div[contains(@class,'alert-notification alert-warning')]");
    private By termsConditionLink = By.id("change-statement-options-terms-and-conditions-link-id");
    private By step3HeaderLoc = By.xpath(String.format("//h2[contains(text(),\"%s\")]", LocaleWeb.ChangeStatementOptions.step3Header));
    private By step3Desc = By.xpath(String.format("//p[contains(text(),\"%s\")]", LocaleWeb.ChangeStatementOptions.step3Content));
    private By referenceNum = By.cssSelector("p.granite");
    private By printBtn = By.id("change-statement-options-print-button");
    private By confirmBtn = By.xpath("//span[@id='takeover-primary-button-text']/ancestor::button");
    JavascriptExecutor js = getDriver();
    private static final By eTermsBy = By.xpath(String.format("//*[contains(text(),'%s')]",
            LocaleWeb.BankAccountStatementsHub.eTerms));
    private By termsConditions = By.xpath("//h1[contains(@id,'change-statement-terms-conditions-modal-title')]");

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(GlobalsWeb.takeoverHeaderBy, AutomationData.WAIT_TIME_10S);
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.ChangeStatementOptions.header);
        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                By.xpath("//*[contains(@class,'takeover-stepper-group')]/p"),
                new String[]{
                        LocaleWeb.ChangeStatementOptions.step1Title,
                        LocaleWeb.ChangeStatementOptions.step2Title,
                        LocaleWeb.ChangeStatementOptions.step3Title
                });
        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep, By.xpath("//*[contains(@class,'takeover-stepper-group')]/p/b"), LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep, GlobalsWeb.takeoverExitButtonBy, LocaleWeb.ChangeStatementOptions.cancelBtn);
    }

    @Override
    public void clickChangeAllToEStatementsButton() throws Exception {
        scrollToElement(findElementBy(changeAllEStatementBtn));
        findElementBy(changeAllEStatementBtn).click();
    }

    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(GlobalsWeb.takeoverHeaderBy, AutomationData.WAIT_TIME_10S);
        takeover.verifyStepLabelOnStepX(currentStep,
                By.xpath("//*[contains(@class,'takeover-stepper-group')]/p"),
                new String[]{
                        LocaleWeb.ChangeStatementOptions.step1Title,
                        LocaleWeb.ChangeStatementOptions.step2Title,
                        LocaleWeb.ChangeStatementOptions.step3Title
                });
    }

    @Override
    public void changeAccountStatementTypeToPaper() throws Exception {
        Boolean statementTypeFound = false;
        for(WebElement accounts : findElementsBy(accountHeader)) {
            String accName = accounts.getText().trim();
            Select statementTypeDrpdwn = new Select(findElementByXpath("//h3[contains(text(),\""+accName+"\")]/following::select[1]"));
            Boolean isEStatementAvailable = findElementsBy(By.xpath("//h3[contains(text(),\""+accName+"\")]/following::select[1]/option")).stream().
                    map(e -> e.getText()).collect(Collectors.toSet()).contains(LocaleWeb.ChangeStatementOptions.paper);
            Boolean statementType = statementTypeDrpdwn.getFirstSelectedOption().getText().equals(LocaleWeb.ChangeStatementOptions.eStatement);
            if(!statementType) {
                statementType = statementTypeDrpdwn.getFirstSelectedOption().getText().equals(LocaleWeb.ChangeStatementOptions.consolidatedEStatement);
            }
            if(isEStatementAvailable && statementType) {
                accountName.set(accName);
                try {
                    statementTypeDrpdwn.selectByVisibleText(LocaleWeb.ChangeStatementOptions.paper);
                } catch (Exception e) {
                    scrollToElement(findElementByXpath("//h3[contains(text(),\""+accName+"\")]/following::select[1]"));
                    statementTypeDrpdwn.selectByIndex(1);
                }
                statementTypeFound = true;
                Logger.logComment(String.format("Changing statement type to %s for account %s", LocaleWeb.ChangeStatementOptions.paper, accountName.get()));
                break;
            }
        }
        if(!statementTypeFound)
            Assert.assertTrue(false, "No Account available to set Paper option");
    }

    @Override
    public void changeAccountStatementTypeToEStatement() throws Exception {
        Boolean statementTypeFound = false;
        for(WebElement accounts : findElementsBy(accountHeader)) {
            String accName = accounts.getText().trim();
            Select statementTypeDrpdwn = new Select(findElementByXpath("//h3[contains(text(),\""+accName+"\")]/following::select[1]"));
            Boolean isEStatementAvailable = findElementsBy(By.xpath("//h3[contains(text(),\""+accName+"\")]/following::select[1]/option")).stream().
                    map(e -> e.getText()).collect(Collectors.toSet()).contains(LocaleWeb.ChangeStatementOptions.eStatement);
            String statementType = statementTypeDrpdwn.getFirstSelectedOption().getText();
            if(isEStatementAvailable && !statementType.startsWith(LocaleWeb.ChangeStatementOptions.eStatement)) {
                accountName.set(accName);
                try {
                    statementTypeDrpdwn.selectByVisibleText(LocaleWeb.ChangeStatementOptions.eStatement);
                } catch (Exception e) {
                    scrollToElement(findElementByXpath("//h3[contains(text(),\""+accName+"\")]/following::select[1]"));
                    statementTypeDrpdwn.selectByIndex(1);
                }
                statementTypeFound = true;
                Logger.logComment(String.format("Changing statement type to %s for account %s", LocaleWeb.ChangeStatementOptions.eStatement, accountName.get()));
                break;
            }
        }
        if(!statementTypeFound)
            Assert.assertTrue(false, "No Account available to set Paper option");
    }

    @Override
    public void verifyPrimaryButtonIsDisabled() throws Exception {
        Assert.assertTrue(findElementBy(continueBtnDisabled).isDisplayed());
    }

    @Override
    public void clickPrimaryButton() throws Exception {
        takeover.clickOnPrimaryButton();
    }

    @Override
    public void clickExitButton() throws Exception {
        takeover.clickOnExitButton();
    }

    @Override
    public void clickEditButton() throws Exception {
        takeover.clickOnEditButton();
    }

    @Override
    public void clickOnTakeoverStayButton() throws Exception {
        takeover.clickOnStayButton(By.xpath("//fdc-button[@id='takeover-banner-secondary-button']//button"));
    }

    @Override
    public void clickOnTakeoverLeaveButton() throws Exception {
        takeover.clickOnLeaveButton(By.xpath("//fdc-button[@id='takeover-banner-primary-button']//button"));
    }

    @Override
    public void verifyChangesHeader() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(step2Header, AutomationData.WAIT_TIME_10S);
        takeover.verifyTakeoverHeader(step2Header, LocaleWeb.ChangeStatementOptions.step2Header);
    }

    @Override
    public void verifyWarningBannerChangeEStatementToPaper() throws Exception {
        String warningTxt = findElementBy(warningBanner).getText().trim();
        Assert.assertTrue(warningTxt.contains(LocaleWeb.ChangeStatementOptions.warningSubtitle), "Warning subtitle not matched");
        Assert.assertTrue(warningTxt.contains(LocaleWeb.ChangeStatementOptions.warningContent), "Warning content not matched");
    }

    @Override
    public void verifyChangesForAccountNameAndStatementType(String statementType) throws Exception {
        String type = (statementType.toLowerCase().startsWith("paper")) ? LocaleWeb.ChangeStatementOptions.paper : LocaleWeb.ChangeStatementOptions.eStatement;
        Logger.logComment(String.format("Verifying statement type for account %s is %s", accountName.get(), type));
        String accName = String.format("//div[contains(@class,'granite')]/div[contains(text(),'%s')]", accountName.get());
        Assert.assertTrue(findElementByXpath(accName).isDisplayed(), "Account Name is not displayed "+accountName.get());
        String statType = String.format("%s/following::div[text()='%s']",accName, type);
        Assert.assertTrue(findElementByXpath(statType).isDisplayed(), "Statement type for Account name is incorrect "+accountName.get());
    }

    @Override
    public void verifyTermsAndConditionLinkManageStatements() throws Exception {
        Assert.assertTrue(findElementBy(termsConditionLink).isDisplayed(), "Terms and condition Link is not present");
    }

    @Override
    public void verifyConfirmationHeaderAndContent() throws Exception {
        verifyUserIsOnTakeoverStepX(3);
        Assert.assertTrue(findElementBy(step3HeaderLoc).isDisplayed(), "Confirmation Header not matched");
        Assert.assertTrue(findElementBy(step3Desc).isDisplayed(), "Confirmation Content not matched");
    }

    @Override
    public void verifyReferenceNumber() throws Exception {
        String refNum = findElementBy(referenceNum).getText();
        Assert.assertTrue(refNum.contains(LocaleWeb.ChangeStatementOptions.referenceNumLabel), "Incorrect Reference Number label");
        refNum = refNum.split(":")[1].trim();
        int length = refNum.length();
        Logger.logComment("Reference number : "+refNum);
        Assert.assertTrue(refNum.matches("[0-9]{"+length+"}"));
    }

    @Override
    public void verifyPrintButtonIsDisplayed() throws Exception {
        Assert.assertTrue(findElementBy(printBtn).isDisplayed(), "Print button is not displayed");
    }

    @Override
    public void clickConfirmChanges() throws Exception {
        findElementBy(confirmBtn).click();
    }

    @Override
    public void userClickOnTermsAndConditionsLink() throws Exception {
        String winHandleBefore = getDriver().getWindowHandle();
        // click on link
        WebElement linkETerms = getElementChainedByAndTime(statementOptionsContainerBy, eTermsBy, AutomationData.WAIT_TIME_3S);
        linkETerms.click();
        // create terms page object and assert Terms and Conditions Page
        TermsAndConditions tcPage = new TermsAndConditions(winHandleBefore, "");
        tcPage.validateTCEStatementsPage();
    }

    @Override
    public void clickTermsConditions() throws Exception {
        findElementBy(termsConditionLink).click();
    }

    @Override
    public void verifyTermsConditionsNavigation() throws Exception {
        BaseTest.navigateToTab("terms-conditions/change-statement-options");
    }

    @Override
    public void verifyTermsModal() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(termsConditions, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(findElementBy(termsConditions).isDisplayed(),
                "Terms and conditions modal is not displayed");
    }

}