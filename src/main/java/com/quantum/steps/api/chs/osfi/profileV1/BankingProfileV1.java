/**
 * Handles Channel Service API's for Banking Profile V 1. Get call.
 * Created by Param Pandi on 2018-05-27
 */
package com.quantum.steps.api.chs.osfi.profileV1;

import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.ChannelServices_Base;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.jodah.failsafe.Failsafe;
import net.jodah.failsafe.RetryPolicy;

import java.net.ConnectException;
import java.net.SocketException;
import java.time.Duration;

/**
 * Created by Param Pandi on 2018-05-27
 */

public class BankingProfileV1 extends ChannelServices_Base {

    // retryPolicy setup
    public static final RetryPolicy<Response> RETRY_POLICY_BANKINGPROFILE =
            new RetryPolicy<Response>()
                    .onFailure((a) -> Logger.logWarning("Api call failed but will retry 5 times at every 2 seconds"))
                    .onRetry(e -> Logger.logAction(String.format("Failure %s. retrying again in 2 seconds : ", e.getAttemptCount())))
                    .handle(ConnectException.class, SocketException.class)
                    .handleResultIf(response -> response.getStatusCode() != 200)
                    .withDelay(Duration.ofSeconds(2))
                    .withMaxRetries(5);


    /**
     * Class to hold standard request or response Key's
     */
    public static class Key {
        public static final String ecifId = "ecifID";
        public static final String ocifId = "ocifID";
    }

    /**
     * Performing get call for : api.banking.secure.channels.qa1.bmogc.net: Banking-profile-v1
     *
     * @return response
     * @throws Exception
     */
    private static Response bankingProfileV1() throws Exception {
        Logger.logAction("BankingProfileV1 API Get call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader();
        request.header("x-api-key", "7399d9ce8ac96a6a26ed8dae1f4ad2be");
        // URL to add BankingProfileV1 API
        String url = String.format("%s%s", URL_Base_Banking_Osft, BankingProfile.bankingprofilevOneBase);
        Logger.logComment(url);

        //BankingProfileV1 API Get call Initiated.
        response = sendRequest(request, Method.GET, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("BankingProfileV1 Success");
        } else {
            Logger.logWarning(String.format("BankingProfileV1 returned status as : %s", response.getStatusCode()));
        }
        return response;
    }

    /**
     * This methond takes no parameters, Simply sets ECIF and OCIF from BankingProfilev1 and set to "setECIF" and "setOCIF"
     *
     * @throws Exception
     */
    public static void setEcifOcifFromBankingProfileV1() throws Exception {
        try {
            Logger.logComment("Started BankingProfileV1 API to get ECIF and OCIF Values:");
            Response response = bankingProfileV1();
            Logger.logAction(response.toString());
            if (response.getStatusCode() == 200) {
                //Re-setting BankingProfileV1 from previous response
                resetBankingProfileV1();
                Logger.logAction("Passing ECIF and OCIF to setter..");
                //If ecifID is null from response, we must setECIF to empty string.
                setECIF((response.jsonPath().getString(Key.ecifId) == null) ? "" : (response.jsonPath().getString(Key.ecifId)));
                setOCIF(response.jsonPath().getString(Key.ocifId));
                //set response to setBankingProfileV1, so that we can use later in execute process
                setBankingProfileV1(response);
                Logger.logComment("Completed BankingProfilev1 API..Lastest ECIF: " + getECIF() + " OCIF: " + getOCIF());
            } else {
                Logger.logWarning("We were not able to get latest ECIF and OCIF.Setting both to empty");
            }
        } catch (Exception ex) {
            Logger.logWarning("We were not able to get latest ECIF and OCIF.Setting both to empty");
        }
    }


    /**
     * overloaded method to be used with new approach: reading all cards from excel(json) file and parse all cards
     * in the file to generate ecifIDs
     * Performing get call for : api.banking.secure.channels.qa1.bmogc.net: Banking-profile-v1
     *
     * @return response
     * @throws Exception
     */
    private static Response bankingProfileV1(String cardNumber) throws Exception {
        Logger.logAction("BankingProfileV1 API Get call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader(cardNumber);
        request.header("x-api-key", "7399d9ce8ac96a6a26ed8dae1f4ad2be");
        // URL to add BankingProfileV1 API
        String url = String.format("%s%s", URL_Base_Banking_Osft, BankingProfile.bankingprofilevOneBase);
        Logger.logComment(url);

        //BankingProfileV1 API Get call Initiated.- retryPolicy applied
        response = Failsafe.with(RETRY_POLICY_BANKINGPROFILE)
                .onSuccess(result -> Logger.logComment("bankingProfileV1 Api Success call"))
                .onFailure(result -> Logger.logWarning("bankingProfileV1 Api Error call"))
                .get(() -> sendRequest(request, Method.GET, url));


        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("BankingProfileV1 Success");
        } else {
            Logger.logWarning(String.format("BankingProfileV1 returned status as : %s", response.getStatusCode()));
        }
        return response;
    }

    /**
     * overloaded method to be used with new approach: reading all cards from excel(json) file and parse all cards
     * in the file to generate ecifIDs
     * This methond takes no parameters, Simply sets ECIF and OCIF from BankingProfilev1 and set to "setECIF" and "setOCIF"
     *
     * @throws Exception
     */
    public static void setEcifOcifFromBankingProfileV1(String cardNumber) throws Exception {
        try {
            Logger.logComment("Started BankingProfileV1 API to get ECIF and OCIF Values:");
            Response response = bankingProfileV1(cardNumber);
            Logger.logAction(response.toString());
            if (response.getStatusCode() == 200) {
                //Re-setting BankingProfileV1 from previous response
                resetBankingProfileV1();
                Logger.logAction("Passing ECIF and OCIF to setter..");
                //If ecifID is null from response, we must setECIF to empty string.
                setECIF((response.jsonPath().getString(Key.ecifId) == null) ? "" : (response.jsonPath().getString(Key.ecifId)));
                setOCIF(response.jsonPath().getString(Key.ocifId));
                //set response to setBankingProfileV1, so that we can use later in execute process
                setBankingProfileV1(response);
                Logger.logComment("Completed BankingProfilev1 API..Lastest ECIF: " + getECIF() + " OCIF: " + getOCIF());
            } else {
                Logger.logWarning("We were not able to get latest ECIF and OCIF.Setting both to empty");
            }
        } catch (Exception ex) {
            Logger.logWarning("We were not able to get latest ECIF and OCIF.Setting both to empty");
        }
    }
}
