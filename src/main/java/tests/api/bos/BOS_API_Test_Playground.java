package tests.api.bos;

import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.manageCards.BOS_ManageCards;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import org.testng.annotations.Test;

public class BOS_API_Test_Playground {

    @Test
    public void bosApiTestPlayground() throws Exception {

        Logger.logStep("Playground: Step to perform BOS API action. Add any supported API calls in here");

        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        BOS_ManageCards.bosEligibilityCheck();

    }
}
