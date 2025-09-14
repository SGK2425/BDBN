package com.quantum.steps.ui.bankAccount.statements.consolidateStatements;

import com.quantum.steps.Logger;

public class ConsolidateStatementsMobile extends ConsolidateStatementsBase {

    @Override
    public void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception {
        Logger.logComment("Consolidate Statement is not applicable to mobile!");
    }
}
