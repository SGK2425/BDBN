package com.quantum.steps.ui.rioJump;

import com.quantum.interfaces.RioJumpInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public abstract class RioJumpBase extends PageObject_Base implements RioJumpInterface {

    private static By mainWindow = By.id("main_body");
    private static By acctSummaryRIO = By.xpath(".//*[@id='myAccountSummary']//a");
    private static By acctSummaryRIOImg = By.xpath(".//*[@id='myAccountSummary']//img");
    private static By logOutRIOImg = By.id("signOut_logo");


    @Override
    public void clickOnRioAccount() throws Exception {
        String rioAccount = AutomationData.getBMORIOAccount();
        By rioAccountPath = By.xpath(
                String.format("//app-accounts-list-group-item//span[contains(@class, 'account-number') and contains(.,'%s')]",getLast4Characters(rioAccount)));
        findElementBy(rioAccountPath).click();
    }

    @Override
    public void verifyUserIsInRioPageUI() throws Exception {
        Assert.assertTrue(isBrowserLinkContainsUrl(LocaleWeb.RIOPage.urlRIOTXT),String.format("URL does not match %s", LocaleWeb.RIOPage.urlRIOTXT));
    }

    @Override
    public void clickToGoBackToCDBPageFromRIOPage() throws Exception {
        WebElement summary = getElementChainedByAndTime(mainWindow, acctSummaryRIO, AutomationData.WAIT_TIME_10S);
        WebElement summaryIMG = getElementChainedByAndTime(mainWindow, acctSummaryRIOImg, AutomationData.WAIT_TIME_10S);
        verifyInnerText(summary,LocaleWeb.RIOPage.rioAcctSummaryTXT,true);
        summaryIMG.click();
    }

    @Override
    public void signOutFromRioApp() throws Exception {
        WebElement summary = getElementChainedByAndTime(mainWindow, acctSummaryRIO, AutomationData.WAIT_TIME_3S);
        verifyInnerText(summary,LocaleWeb.RIOPage.rioAcctSummaryTXT,true);

        WebElement logOutIMG = findElementByAndTime(logOutRIOImg, AutomationData.WAIT_TIME_3S);
        logOutIMG.click();
    }
}
