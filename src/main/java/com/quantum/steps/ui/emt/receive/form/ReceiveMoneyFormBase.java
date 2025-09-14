package com.quantum.steps.ui.emt.receive.form;

import com.quantum.interfaces.ReceiveMoneyFormInterface;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.emt.BOS_initReceiveEMTV02;
import com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer;
import org.json.simple.JSONObject;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

import static com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer.defaultAnswer;

public abstract class ReceiveMoneyFormBase extends PageObject_Base implements ReceiveMoneyFormInterface {

    @Override
    public String getReceiveToken() throws Exception {
        // Return the token (payment reference number) by making a Money Transfer
        String token;
        try {
            token = CHS_MoneyTransfer.sendMoneyTransfers(1).get(0);
        } catch (Exception ex) {
            Logger.logWarning("Unable to Send Money Transfer via API");
            throw new Exception("Unable to Send Money Transfer via API");
        }
        return token;
    }

    @Override
    public void bosInitReceiveEMTV02ForSessionToken() throws Exception {
        Logger.logStep(String.format("BOS - EMT : Init Receive EMT V02 for token '%s'", moneyReceive.getToken()));
        HashMap initReceiveEMTResponseMap = BOS_initReceiveEMTV02.getInitReceiveEMTResponse(moneyReceive.getToken());
        moneyReceive.setAmount((String) initReceiveEMTResponseMap.get(BOS_Base.Key.amount));
        moneyReceive.setMessage((String) initReceiveEMTResponseMap.get(BOS_Base.Key.message));
        moneyReceive.setSecurityQuestion((String) initReceiveEMTResponseMap.get(BOS_Base.Key.securityQuestion0));
        moneyReceive.setSenderName((String) initReceiveEMTResponseMap.get(BOS_Base.Key.senderName));
        JSONObject receiveEMTObj;
        receiveEMTObj = moneyReceive.addMoneyReceiveTransaction(moneyReceive.getAmount(), moneyReceive.getToken(), moneyReceive.getSenderName(),
                moneyReceive.getSecurityQuestion(), defaultAnswer, moneyReceive.getMessage(),moneyReceive.getReceiveEMTConfirmationNumber(),moneyReceive.getReceiveEMTDate());
        //Add the transaction Object
        moneyReceive.createTransactionObject(receiveEMTObj);
        Logger.logComment("Receive JSON Transaction: " + moneyReceive.getTotalMoneyReceivedRequests().toJSONString());
        moneyReceive.resetAll();
    }
}
