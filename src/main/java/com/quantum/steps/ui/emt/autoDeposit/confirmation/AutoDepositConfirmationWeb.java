package com.quantum.steps.ui.emt.autoDeposit.confirmation;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

public class AutoDepositConfirmationWeb extends AutoDepositConfirmationBase {

    private static final By successNotificationBanner = By.xpath("//*[@id='mah-ll-success-notification']/div");
    private static final By successNotificationCloseButtonXpath = By.xpath(".//*[contains(@class,'close')]");


    @Override
    public void waitForAutoDepositConfirmationScreen() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifyConfirmationScreen() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void selectGotItButton() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void registerAndVerifyEmailAndAccountOnConfirmation() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifyAutoDepositConfirmationBanner() throws Exception {
        waitForElementToPresentAndDisplayed(successNotificationBanner, AutomationData.WAIT_TIME_60S);
        String bannerContent = findElementBy(successNotificationBanner).getAttribute("innerText").trim();
        waitForElementToPresentAndDisplayed(new ByChained(successNotificationBanner, successNotificationCloseButtonXpath), AutomationData.WAIT_TIME_60S);
        String[] expectedAccount = autoDeposits.getAccount().split("::");
        String expectedBanner = String.format(LocaleWeb.AutoDeposit.autoDepositConfirmationTxt, autoDeposits.getEmail(), replaceNBSP(expectedAccount[0]).replaceAll("     ", " "));
        String accountName = String.format("%s %s", expectedAccount[0].replaceAll("[^\\p{IsAlphabetic}]", ""), expectedAccount[1]);
        Logger.logComment(String.format("Account Name : '%s'", accountName));
        autoDeposits.setAccount(accountName);
        autoDepositConfirmation.addToAutoDepositsObject();
        Logger.logComment(String.format("Verifying the banner content: '%s'", expectedBanner));
        Assert.assertTrue(bannerContent.contains(expectedBanner),
                String.format("'%s' expected Banner content not matching actual banner '%s'", expectedBanner, bannerContent));
        findElementBy(new ByChained(successNotificationBanner, successNotificationCloseButtonXpath)).click();
    }
}
