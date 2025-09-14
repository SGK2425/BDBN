package com.quantum.steps.api.bos.westernUnion;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class BOS_GetDestinationCities extends BOS_Base {
    static ThreadLocal<Response> wuDestinationCitiesResponse = new ThreadLocal<>();
    static ThreadLocal<List<Map>> cityList = ThreadLocal.withInitial(ArrayList::new);

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API getDestinationCities
     *
     * @return response
     * @throws Exception
     */
    private static Response getDestinationCities (JSONObject BodyRq) throws Exception {
        Logger.logAction("WU BOS - Get Destination Cities");
        // URL getCountryInfo
        String url = String.format("%s%s", URL_Base, API.getDestinationCities);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.getDestinationCities, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     *
     * @param countryIndex
     * @param provinceIndex
     * @return
     * @throws Exception
     */
    private static JSONObject getBody(String countryIndex,String provinceIndex) throws Exception {
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.countryIndex, countryIndex);
        BodyRq.put(Key.provinceIndex,provinceIndex);
        return BodyRq;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Western Union Money Transfer : Get Destination Countries
     * ********* NOTE: This needs to be called after selecting the Province*********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Get Destination Cities for Country \"(.+)\" and Province \"(.+)\"")
    public static Response bosGetDestinationCitiesInfo(String countryIndex,String provinceIndex) throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer : Get Destination Cities");
        Response response = getDestinationCities(getBody(countryIndex,provinceIndex));
        assertBOSCallSuccess(getResponseNode(Node.getDestinationCities), response);
        setDestinationCitiesInfoResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Destination Cities Info Response globally so it can be used later
     *
     * @param response original init response whenever the init intRemitLanding API call is being made
     * @throws Exception
     */
    public static void setDestinationCitiesInfoResponse(Response response) throws Exception {
        wuDestinationCitiesResponse.set(response);
    }

    /**
     * Get Destination Cities Info Response globally so it can be used later
     *
     * @return original init response whenever the init intRemitLanding API call is being made
     * @throws Exception
     */
    public static Response getDestinationCitiesInfoResponse() throws Exception {
        return wuDestinationCitiesResponse.get();
    }

    /**
     * Set the list of Cities
     * @param cityListMap
     * @throws Exception
     */
    public static void setCityList(List<Map> cityListMap) throws Exception {
        cityList.set(cityListMap);
    }

    /**
     * Get the list of Cities
     *
     * @return
     * @throws Exception
     */
    public static List<Map> getCityList() throws Exception {
        return cityList.get();
    }
    /**
     * Get the list of Cities based on the Country and Province
     * @param countryIndex
     * @param provinceIndex
     * @return
     * @throws Exception
     */
    public static List<String> getCityNamesFromAPI(String countryIndex, String provinceIndex) throws Exception {
        // Get list of cities from the getDestinationCities API
        List<Map> cityLists = bosGetDestinationCitiesInfo(countryIndex,provinceIndex).jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getDestinationCities), BodyRs, "cities"));
        setCityList(cityLists);
        List<String> cityToBeDisplayed = new ArrayList<>();
        for (Map city : cityLists) {
            String cityName = ((String)city.get(Key.name));
            Logger.logComment(cityName);
            cityToBeDisplayed.add(cityName);
        }
        // Check if no city available.
        if (cityToBeDisplayed.size() == 0) {
            String warningMsg = String.format("No City found in Response '%s'", getResponseNode(Node.getDestinationCities));
            Logger.logWarning(warningMsg);
        }
        return cityToBeDisplayed;
    }

    /**
     * Get the City index from the City Name
     * @param cityName
     * @return
     * @throws Exception
     */
    public static int getCityIndex(String cityName) throws Exception {
        List<Map> cityList = getCityList();
        int index= -1;
        for(Map city : cityList)
        {
            if(city.containsValue(cityName))
            {
                index = (int) city.get(Key.index);
                break;
            }
        }
        return index;
    }
}