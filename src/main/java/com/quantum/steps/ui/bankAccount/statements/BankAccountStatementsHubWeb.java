package com.quantum.steps.ui.bankAccount.statements;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;

public class BankAccountStatementsHubWeb extends BankAccountStatementsHubBase {

    @Override
    public void verifyConsolidateStatementsCardTitle() throws Exception {
        waitForElementToLoadBy(consolidateStatementsBy, false, AutomationData.WAIT_TIME_20S);
    }
    @Override
    public void clickOnConsolidateStatementsCard() throws Exception {
        Logger.logAction("Click on Consolidate Statements Card");
        waitForElementToLoadBy(consolidateStatementsBy, false, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(consolidateStatementsBy);
    }
}