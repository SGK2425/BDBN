package com.quantum.steps.ui.bankAccount.statements.consolidateStatements;

import com.quantum.steps.AutomationData;
import org.openqa.selenium.By;

import static org.testng.Assert.assertTrue;
public class ConsolidateStatementsWeb extends ConsolidateStatementsBase {

    @Override
    public void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception {
        if (checkForOpen) {
            waitForElementToPresentAndDisplayed(consolidateStatementTakeoverBy,AutomationData.WAIT_TIME_20S);
            assertTrue(takeover.isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
        } else {
            takeover.exitInAnyCase();
        }
    }
}