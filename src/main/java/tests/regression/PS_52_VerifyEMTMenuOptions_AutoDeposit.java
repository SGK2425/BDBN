package tests.regression;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import tests.TEST_Base;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * @Author - Created by Roland Castelino on 18th Feb 2018
 */

public class PS_52_VerifyEMTMenuOptions_AutoDeposit extends TEST_Base {

    @BeforeClass
    public static void setUp()  {
        Logger.logAction("PS-52 here");
        TEST_Base.setUp();
    }

    @Test(groups = {"AutoDeposit", "PS-52", "Regression"})
    public void testEMTLandingScreen() throws Exception {

        Logger.logStep("Login Retail Cardholder");
        loginScreen.loginCardHolder(AutomationData.BDCRetailCard.BDC_RETAIL_CARD, AutomationData.PASSWORD);

        Logger.logStep("Navigate to e-Transfer Landing screen");
        eTransfer.navigateToETransfer();

        Logger.logStep("Verify 'Send Money' and 'Manage Autodeposit' are displayed in EMT menu options");
        eTransfer.verifyETransferMenuItemExists("Send Money");
        eTransfer.verifyETransferMenuItemExists("Manage Autodeposit");
    }
}
