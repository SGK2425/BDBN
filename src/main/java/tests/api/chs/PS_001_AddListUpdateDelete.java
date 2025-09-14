package tests.api.chs;

import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.emt.autoDeposit.*;

import com.quantum.steps.api.chs.emt.profile.CHS_Profile;
import org.testng.annotations.Test;

/**
 * Created by roland.castelino on 2018-03-31
 */

public class PS_001_AddListUpdateDelete {

    @Test
    public void testAddListUpdateDelete() throws Exception {

        Logger.logStep("Get EMT Email");
        CHS_Profile.getEMTRegisteredEmail();

        Logger.logStep("List all AD registrations");
        CHS_AutoDeposit.listAutoDepositRegistration();

        Logger.logStep("Delete AD registrations");
        CHS_AutoDeposit.deleteAllAutoDepositRegistrations();

    }
}
