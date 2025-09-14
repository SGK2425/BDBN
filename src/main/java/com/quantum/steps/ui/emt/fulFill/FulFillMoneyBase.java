package com.quantum.steps.ui.emt.fulFill;

import com.quantum.interfaces.FulFillMoneyInterface;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.emt.BOS_initFulfillMoneyRequest;
import com.quantum.steps.api.chs.emt.moneyRequest.CHS_MoneyRequest;
import org.json.simple.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public abstract class FulFillMoneyBase extends PageObject_Base implements FulFillMoneyInterface {

    static String defaultMessage = "Fulfilling your Money Request since you are special.";

    @Override
    public String getFulFillToken() throws Exception {
        // Return the token (money request reference number) by making money Request
        String token;
        try {
            token = CHS_MoneyRequest.sendMoneyRequests(1).get(0);
            Map moneyRequestMap = CHS_MoneyRequest.getMoneyRequest(token);
            String sentDate = (String) moneyRequestMap.get("moneyRequestDate");
            sentDate = sentDate.split("T")[0];
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date sentTransferDate = dateFormat.parse(sentDate);
            String expectedDate = common.getShortDateFormat(sentTransferDate);
            moneyFulfill.setEMTDate(expectedDate);
            moneyFulfill.setToken(token);
        } catch (Exception ex) {
            Logger.logWarning("Unable to Request Money via API");
            throw new Exception("Unable to Request Money via API");
        }
        return token;
    }

    @Override
    public void bosInitFulfillMoneyRequestDetailsForToken() throws Exception {
        Logger.logStep(String.format("BOS - EMT : Init Fulfill Money Request Details for token '%s'", moneyFulfill.getToken()));
        HashMap initFulfillEMTResponseMap = BOS_initFulfillMoneyRequest.getInitFulfillEMTResponse(moneyFulfill.getToken());
        moneyFulfill.setAmount((String) initFulfillEMTResponseMap.get(BOS_Base.Key.amount));
        moneyFulfill.setMessage((String) initFulfillEMTResponseMap.get(BOS_Base.Key.message));
        String apiExpiryDate = (String) initFulfillEMTResponseMap.get(BOS_Base.Key.expiryDate);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date expiryDate = dateFormat.parse(apiExpiryDate);
        String expectedExpiryDate = common.getShortDateFormat(expiryDate);
        moneyFulfill.setEmtExpiryDate(expectedExpiryDate);
        moneyFulfill.setRequesterName((String) initFulfillEMTResponseMap.get(BOS_Base.Key.requesterLegalName));
        moneyFulfill.setRequesterEmail((String) initFulfillEMTResponseMap.get(BOS_Base.Key.requesterEmail));
        moneyFulfill.setSenderName((String) initFulfillEMTResponseMap.get(BOS_Base.Key.senderName));
        moneyFulfill.setSenderEmail((String) initFulfillEMTResponseMap.get(BOS_Base.Key.senderEmail));
        JSONObject fulfillEMTObj;
        fulfillEMTObj = moneyFulfill.addMoneyFulfillTransaction(moneyFulfill.getAmount(),moneyFulfill.getToken(),moneyFulfill.getRequesterName(),moneyFulfill.getRequesterEmail(),
                moneyFulfill.getSenderName(),moneyFulfill.getSenderEmail(),moneyFulfill.getMessage(),moneyFulfill.getEmtDate(),moneyFulfill.getEmtExpiryDate(),moneyFulfill.getAccount());
        //Add the transaction Object
        moneyFulfill.createTransactionObject(fulfillEMTObj);
        moneyFulfill.resetAll();
    }
}
