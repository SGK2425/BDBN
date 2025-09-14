package tests.api.chs;

import com.quantum.listeners.CustomITestListener;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer;
import com.quantum.steps.api.chs.emt.profile.CHS_Profile;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(CustomITestListener.class)
public class PS_API_Test_Playground {

    @Test(groups = {"@GIVE-TAG-NAME"})
    public void apiTestPlayground() throws Exception {

        Logger.logStep("Playground: Step to perform API action. Add any supported API calls in here");
        CHS_Profile.setProfileID();
        CHS_MoneyTransfer.sendMoneyTransfers(1);
    }
}
