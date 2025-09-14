/**
 * To execute Perfecto REST API's
 * Created by Jack Deng on 10th Sep 2019
 */
package com.quantum.utils;

import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.qmetry.qaf.automation.ui.webdriver.QAFExtendedWebDriver;
import com.quantum.listeners.ProxyListener;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.apache.commons.lang.SystemUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.XML;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.*;
import java.security.KeyStore;
import java.util.*;

public class PerfectoExtUtils {

    public static String exeRestCmd(String cmd, String subcmd, Map<String, String> params) throws Exception {
        QAFExtendedWebDriver d = DriverUtils.getDriver();
        Map<String, String> actions = new HashMap<String, String>();

        actions.put("command", cmd);
        actions.put("subcommand", subcmd);

        params.put("deviceId", d.getCapabilities().getCapability("deviceName").toString());
        String svcStr = "executions/" + d.getCapabilities().getCapability("executionId").toString();
        return exeRestOps("command", svcStr, actions, params);

    }

    public static String retrieveDeviceInfo(String deviceId) throws Exception {
        Map<String, String> actions = new HashMap<String, String>();
        Map<String, String> params = new HashMap<String, String>();

        String svcStr = "handsets/" + deviceId;

        return exeRestOps("info", svcStr, actions, params);

    }

    public static void releaseDevice(String deviceId) throws Exception {
        Map<String, String> actions = new HashMap<String, String>();
        Map<String, String> params = new HashMap<String, String>();
        actions.put("admin", "true");

        String svcStr = "handsets/" + deviceId;

        exeRestOps("release", svcStr, actions, params);

    }

    /**
     * Get Map of devices available for use along with OS versions
     *
     * @param actions       - parameters for REST API to get list of devices
     * @param osList        - list of OS versions. If only 1 value of OS version, then considers it as min OS version. Max OS version is min + 3, else the last item in list
     * @param ignoreDevices - list of device ID's to ignore. OR 'tablet' / 'phone' to ignore
     * @return Map of devices available for use along with OS versions
     * @throws Exception
     */
    public Map<String, String> getMapOfDevicesNotAssignedButAvailableForUse(Map<String, String> actions, List<String> osList, List<String> ignoreDevices) throws Exception {
        Map<String, String> params = new HashMap<>();
        Map<String, String> mapOfAvailableDeviceAndOSVersions = new HashMap<>();

        actions.put("admin", "false");

        String svcStr = "handsets/";

        // Convert XML to JSON
        JSONObject xmlToJson = XML.toJSONObject(exeRestOps("list", svcStr, actions, params));

        JSONObject allHandsetsObject = xmlToJson.getJSONObject("handsets");
        Logger.logComment(String.format("List Response for OS version - %s", allHandsetsObject.toString()));

        // When 1 device in return list, the 'handset' key is a JSONObject, so need to add it into a JSONArray.
        Object handsetObject = allHandsetsObject.get("handset");
        JSONArray allHandsetArray = new JSONArray();
        if (handsetObject instanceof JSONObject) {
            Logger.logComment("Response back as handsetObject - JSONObject");
            allHandsetArray.put(handsetObject);
        } else if (handsetObject instanceof JSONArray) {
            Logger.logComment("Response back as handsetObject - JSONArray");
            allHandsetArray = allHandsetsObject.getJSONArray("handset");
        } else {
            Logger.logWarning(String.format("Response back as handsetObject - '%s' NOT handled", handsetObject.getClass()));
            throw new Exception(String.format("Response back as handsetObject - '%s' NOT handled", handsetObject.getClass()));
        }

        // Keywords to ignore. If we want to ignore Android Tablet and Apple iPad, then we check the Perfecto Device model name if it contains these keywords.
        String[] deviceModelsToIgnore = {"tab", "ipad"};

        // Get minimum OS version of device to acquire
        int minDesiredVersion = Integer.parseInt(osList.get(0));
        int maxDesiredVersion;

        // Get maximum OS version of device to acquire
        if (osList.size() > 1) {
            // Last item of OS list to be considered as maximum OS version
            maxDesiredVersion = Integer.parseInt(osList.get(osList.size() - 1));
        } else {
            // If OS list has 1 item only, then consider max as n+3
            maxDesiredVersion = minDesiredVersion + 3;
        }

        // Loop to get available device ID's list
        for (Object handset : allHandsetArray) {
            JSONObject localHandset = (JSONObject) handset;
            // Sometimes the parameters for devices are not available or set in Perfecto, hence we shall ignore those devices and log the exception.
            try {
                String deviceModel = localHandset.get("model").toString().toLowerCase();
                String deviceID = localHandset.get("deviceId").toString();

                // ignore any devices with deviceID
                if (ignoreDevices.contains(deviceID)) {
                    Logger.logComment(String.format("ignoring deviceID '%s' with deviceModel '%s'", deviceID, deviceModel));
                    continue;
                } else if (ignoreDevices.contains("tablet")) {
                    // ignore any tablets
                    if (Arrays.stream(deviceModelsToIgnore).anyMatch(deviceModel::contains)) {
                        Logger.logComment(String.format("ignoring tablet deviceModel '%s' with deviceID '%s'", deviceModel, deviceID));
                        continue;
                    }
                } else if (ignoreDevices.contains("phone")) {
                    // ignore any phones
                    if (Arrays.stream(deviceModelsToIgnore).noneMatch(deviceModel::contains)) {
                        Logger.logComment(String.format("ignoring phone deviceModel '%s' with deviceID '%s'", deviceModel, deviceID));
                        continue;
                    }
                }

                // Set condition for device based on OS version
                String actualOSVersion = localHandset.get("osVersion").toString();
                int actualOSMajorVersion = Integer.parseInt(actualOSVersion.split("\\.")[0]);
                boolean isOSVersionInRange = (actualOSMajorVersion >= minDesiredVersion) && (actualOSMajorVersion <= maxDesiredVersion);

                // Add devices that are available for this execution
                if (localHandset.get("inUse").toString().equalsIgnoreCase("false") &&
                        localHandset.get("reserved").toString().equalsIgnoreCase("false") &&
                        localHandset.get("available").toString().equalsIgnoreCase("true") && isOSVersionInRange) {
                    mapOfAvailableDeviceAndOSVersions.put(deviceID, actualOSVersion);
                }
            } catch (Exception ex) {
                Logger.logWarning(String.format("Unable to get the devices %s due to exception - %s\nWe shall ignore this device", localHandset.get("deviceId"), ex.getMessage()));
            }
        }
        Logger.logComment(String.format("Devices available based on '%s', %s to use for this session are: %s", actions, osList, mapOfAvailableDeviceAndOSVersions));
        return mapOfAvailableDeviceAndOSVersions;
    }

    /**
     * Get Map of available devices and osVersion
     *
     * @param deviceIDs list of assigned DeviceID's
     * @param os        String 'Android' or 'iOS' (case does not matter). To compare if device ID matches expected execution OS platform
     * @return map of 'Assigned and Available' devices and their osVersion
     * @throws Exception
     */
    public Map<String, String> getMapOfAssignedDevicesAndOSVersion(List<String> deviceIDs, String os) throws Exception {
        Map<String, String> mapOfAvailableDeviceAndOSVersions = new HashMap<>();
        JSONObject xmlToJson;

        Map<String, String> params = new HashMap<>();
        Map<String, String> actions = new HashMap<>();

        String svcStr = "handsets/";

        // Loop all Assigned Device ID's to check if they are available for Use in Perfecto
        for (String deviceID : deviceIDs) {
            try {
                // Convert XML to JSON
                xmlToJson = XML.toJSONObject(exeRestOps("info", svcStr + deviceID, actions, params));
            } catch (Exception ex) {
                Logger.logWarning(String.format("Device ID '%s' appears to be incorrect as we could not find it in Perfecto Cloud\nOr you may not have access to this device", deviceID));
                ex.printStackTrace();
                throw new Exception(String.format("Device ID '%s' appears to be incorrect as we could not find it in Perfecto Cloud\nOr you may not have access to this device", deviceID));
            }
            JSONObject handsetObject = xmlToJson.getJSONObject("handset");

            // Add only available devices to map
            if (handsetObject.get("inUse").toString().equalsIgnoreCase("false") &&
                    handsetObject.get("reserved").toString().equalsIgnoreCase("false") &&
                    handsetObject.get("available").toString().equalsIgnoreCase("true") &&
                    handsetObject.get("os").toString().equalsIgnoreCase(os)) {
                mapOfAvailableDeviceAndOSVersions.put(deviceID, handsetObject.get("osVersion").toString());
            } else {
                Logger.logWarning(String.format("DeviceID '%s' appears Busy, Reserved or does not belong to OS '%s' in Perfecto, hence not adding it to list of available devices", deviceID, os));
            }
            Logger.logComment("Assigned Devices");
            Logger.logComment(handsetObject.toString());
        }
        return mapOfAvailableDeviceAndOSVersions;
    }


    private static String exeRestOps(String Ops, String serviceStr, Map<String, String> actions, Map<String, String> params) throws Exception {

        String cloudServer =
                new URL(ConfigurationManager.getBundle().getString("remote.server")).getHost();
        String securityToken = AutomationData.getPerfectoToken();
        String user = ConfigurationManager.getBundle().getString("perfecto.capabilities.user");
        String password = ConfigurationManager.getBundle().getString("perfecto.capabilities.password");
        String authStr;
        String actionStr;
        String paramStr;

        if (null == securityToken || securityToken.trim().isEmpty())
            authStr = "&user=" + user + "&password=" + password;
        else
            authStr = "&securityToken=" + securityToken;

        actionStr = "";
        for (Map.Entry<String, String> et : actions.entrySet()) {
            actionStr = actionStr + "&" + et.getKey() + "=" + et.getValue();

        }

        paramStr = "";
        for (Map.Entry<String, String> et : params.entrySet()) {
            paramStr = paramStr + "&param." + et.getKey() + "=" + URLEncoder.encode(et.getValue(), "UTF-8");

        }

        String url = "https://"
                + cloudServer
                + "/services/"
                + serviceStr
                + "?operation=" + Ops
                + authStr
                + actionStr
                + paramStr;

        Logger.logComment("Perfecto REST API: " + url);

        URL obj = new URL(url);
        Proxy proxy = getProxy();

        if (SystemUtils.IS_OS_WINDOWS)
            proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("ebcswg.bmogc.net", 8080));

        HttpURLConnection con = null;

        con = proxy != null ? (HttpURLConnection) obj.openConnection(proxy) : (HttpURLConnection) obj.openConnection();

        con.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuffer response = new StringBuffer();

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        return response.toString();
    }

    private static Proxy getProxy() {
        Proxy proxy = null;

        if (ProxyListener.proxyHost != null && !ProxyListener.proxyHost.toString().equals("")) {

            String authUser = (ProxyListener.proxyDomain + "").trim() != "" ? ProxyListener.proxyUser + "" : ProxyListener.proxyDomain + "" + "\\" + ProxyListener.proxyUser + "";
            String authPass = ProxyListener.proxyPassword + "";

            Authenticator authenticator = new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return (new PasswordAuthentication(authUser, authPass.toCharArray()));
                }
            };

            Authenticator.setDefault(authenticator);

            proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(ProxyListener.proxyHost, ProxyListener.proxyPort));

        }
        return proxy;
    }

    public static JSONObject parseRestApiResponse(String res) throws JSONException {
        JSONObject jsonObject = new JSONObject(res);
        return jsonObject;
    }

    public static void loadMyCert() throws Exception {
        KeyStore keyStore = KeyStore.getInstance("JKS");
        System.setProperty("javax.net.ssl.trustStore", "resources/cacerts");
    }
}
