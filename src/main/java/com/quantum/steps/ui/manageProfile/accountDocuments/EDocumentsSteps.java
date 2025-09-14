package com.quantum.steps.ui.manageProfile.accountDocuments;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;

public class EDocumentsSteps extends PageObject_Base {

    @QAFTestStep
    @And("^Verify eDocuments Page Header$")
    public void verifyEDocumentsPageHeader() throws Exception {
        eDocuments.verifyEDocumentsPageHeader();
    }

    @QAFTestStep
    @And("^Verify eDocuments Page Table$")
    public void verifyEDocumentsPageTable() throws Exception {
        eDocuments.verifyEDocumentsPageTable();
    }

    @QAFTestStep
    @And("^Verify Agreements Plan Fee page url$")
    public void verifyAgreementsPlanFeePageUrl() throws Exception {
        eDocuments.verifyAgreementsPlanFeePageUrl();
    }
}
