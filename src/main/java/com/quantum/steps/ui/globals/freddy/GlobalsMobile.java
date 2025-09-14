package com.quantum.steps.ui.globals.freddy;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;

import static com.quantum.steps.ui.accountSummary.AccountSummaryBase.listOfAllAccounts;

public class GlobalsMobile extends GlobalsBase {

    private By appHeaderProfileIcon = By.id("hps-profile-sm");
    public static By appHeaderProfile = By.id("hps-profile-md");

    @Override
    public void clickOnProfileIcon() throws Exception {
        Logger.logAction("Click Profile Icon Button");
        waitForAnElementPresenceToBeLocatedBy(appHeaderProfileIcon, AutomationData.WAIT_TIME_20S);
        findElementBy(appHeaderProfileIcon).click();
    }

    @Override
    public void clickOnProfileHeaderAndNavigateToProfileAndSettings() throws Exception {

        Logger.logAction("Click Profile Icon and Navigate to Profile and Settings");
        waitForAnElementPresenceToBeLocatedBy(appHeaderProfile, AutomationData.WAIT_TIME_30S);

        if (!isElementExistsOnScreenBy(appHeaderProfile))
            scrollToElement(listOfAllAccounts);
        findElementBy(appHeaderProfile).click();
    }
}
