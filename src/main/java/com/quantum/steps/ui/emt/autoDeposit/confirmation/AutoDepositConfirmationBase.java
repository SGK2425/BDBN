/**
 * eTransfer related common methods to be defined in here. Created by Vivek Gupta - 25th January 2022
 */
package com.quantum.steps.ui.emt.autoDeposit.confirmation;

import com.quantum.interfaces.AutoDepositConfirmationInterface;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.AutoDepositRegistration;
import org.json.simple.JSONObject;

public abstract class AutoDepositConfirmationBase extends PageObject_Base implements AutoDepositConfirmationInterface {

    /**
     * Add the AutoDeposit Item to a JSONObject so that it can be compared later with Verification / Confirmation / History screens
     *
     * @throws Exception
     */
    @Override
    public void addToAutoDepositsObject() throws Exception {
        Logger.logAction("Creating AutDeposits Object");
        if (autoDeposits.getStatus() == null || autoDeposits.getStatus().trim().length() == 0) {
            autoDeposits.setStatus(AutoDepositRegistration.autoDepositStatusEnum.PENDING.toString());
        }
        JSONObject autoDepositObj;
        autoDepositObj = autoDeposits.addAutoDepositItem(autoDeposits.getEmail(), autoDeposits.getAccount(),
                autoDeposits.getStatus(), autoDeposits.getLegalName());
        autoDeposits.createAutoDepositsRegistrationObject(autoDepositObj);
        Logger.logComment("JSON Transaction: " + autoDeposits.getTotalAutoDeposits().toJSONString());
        autoDeposits.resetAll();
    }

}