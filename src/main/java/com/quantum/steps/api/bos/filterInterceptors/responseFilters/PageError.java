package com.quantum.steps.api.bos.filterInterceptors.responseFilters;

import com.google.common.base.Joiner;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import com.quantum.steps.Logger;
import io.netty.handler.codec.http.HttpResponse;
import net.lightbody.bmp.filters.ResponseFilter;
import net.lightbody.bmp.util.HttpMessageContents;
import net.lightbody.bmp.util.HttpMessageInfo;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Response filter implementation in a generic way.
 * Will intercept response based on endpoint parameter provided in constructor (endpoint)
 * and will generate a new response json according to values provided in the constructor of this class (node, errorCode, errorMessage).
 * Endpoint and node to be passed in constructor of this class as properties from BOS_Base class
 * Error Message is setup as an optional parameter so it can be ignored in construction of this class.
 * Initial ReqId will be extracted from request and assembled with new values in responseFilter json.
 *
 * Example on how to call this class is bellow
 * NetworkInterceptor.enableCapture();
 * NetworkInterceptor
 * .browserMobProxyServer
 * .addResponseFilter(new PageError(BOS_Base.API.getProfileInfo, BOS_Base.getResponseNode(BOS_Base.Node.getProfileInfo), "CPR/BOS/109"));
 *
 * To disable capture use
 *  NetworkInterceptor.disableCapture();
 */
public class PageError implements ResponseFilter {
    private final static org.slf4j.Logger LOG =
            LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final String modulePath = System.getProperty("user.dir");
    private static final String errorJsonFile = "errorTemplate.json";
    private static final String nodeKey = "NodeRs";
    private static final String codePath = "$.NodeRs.BodyRs.errorList[0].code";
    private static final String messagePath = "$.NodeRs.BodyRs.errorList[0].errorMessage";
    private static final String headerRqIdPath = "$.NodeRs.HdrRs.rqUID";
    private static final String headerServerDatePath = "$.NodeRs.HdrRs.serverDate";

    private String endpoint;
    private String apiNode;
    private String errorCode;
    private String errorMessage;

    public PageError(String endpoint, String apiNode, String errorCode, String... errorMessage) {
        this.endpoint = endpoint;
        this.apiNode = apiNode;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage.length > 0 ? errorMessage[0] : "";
    }

    @Override
    public void filterResponse(HttpResponse response, HttpMessageContents contents, HttpMessageInfo messageInfo) {
        if (messageInfo.getUrl().contains(this.endpoint)) {
            if (contents != null) {
                Logger.logAction("filterResponse interceptor on : " + LOG);
                List<Map.Entry<String, String>> entries = messageInfo.getOriginalRequest().headers().entries();
                // get error Json template
                JSONObject errorJson = (JSONObject) getJsonFromFile(new File(getErrorFilePath()));
                // extract reqID
                List<Map.Entry<String, String>> reqId = entries.stream()
                        .filter(entry -> entry.getKey().equals("X-App-Current-Path"))
                        .collect(Collectors.toList());
                DocumentContext errorJsonUpdated = JsonPath.using(Configuration.defaultConfiguration()).parse(errorJson);
                // setup error json with desired values
                errorJsonUpdated.set(codePath, this.errorCode);
                errorJsonUpdated.set(messagePath, this.errorMessage);
                errorJsonUpdated.set(headerRqIdPath, reqId.get(0).getValue());
                errorJsonUpdated.set(headerServerDatePath, LocalDateTime.now());
                errorJsonUpdated.renameKey("$", nodeKey, this.apiNode);
                contents.setTextContents(errorJsonUpdated.jsonString());
            }
        }
    }

     private JSONObject getJsonFromFile(File file) {
        JSONParser jsonParser = new JSONParser();
        JSONObject errorJson = null;
        try {
            FileReader reader = new FileReader(file);
            //Read JSON file
            Object obj = jsonParser.parse(reader);
            errorJson = (JSONObject) obj;

        } catch (FileNotFoundException e) {
            Logger.logWarning(String.format("Cannot find file : %s", file));
            e.printStackTrace();
        } catch (IOException e) {
            Logger.logWarning(String.format("Error when reading file : %s", file));
            e.printStackTrace();
        } catch (ParseException e) {
            Logger.logWarning(String.format("Error when parsing file : %s", file));
            e.printStackTrace();
        }
        return (errorJson);
    }

    private String getErrorFilePath() {
        String errorJsonPath = Joiner.on(File.separator)
                .join(modulePath, "src", "main", "java", "com", "quantum", "steps", "api", "bos", "filterInterceptors");
        return Joiner.on(File.separator).join(errorJsonPath, errorJsonFile);
    }
}
