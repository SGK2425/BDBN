/**
 * Holds Methods for Read Raw file from BitBucket
 * This method will access to Raw file content and return the file content as a String.
 * getFileContentFromRepository(urlToAccess,userName,password) --> This method can be used to read and return the file path content in String.
 * Example fileAccess path
 * CDB --> https://bitbucket.bmogc.net/projects/CDB/repos/cdb-configs/raw/qa5/cdb-app-properties.json
 * Mobile --> https://bitbucket.bmogc.net/projects/MPF/repos/mobile-configs-mfp8/raw/Environments/production/app.properties
 * Created by Vivek Gupta on 2022-06-20
 */

package com.quantum.utils;

import com.quantum.steps.Logger;
import org.apache.commons.io.IOUtils;
import org.testng.Assert;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class ReadBitBucketRawFile {

    /**
     * GetFileContentFromRepository - This method is to read the content of RAW file
     * @param urlToAccess - BitBucket URL path to the file that needs to be read
     * Example urlToAccess -> https://bitbucket.bmogc.net/projects/CDB/repos/cdb-configs/raw/qa5/cdb-app-properties.json
     * @param userName - userName with repo access
     * @param password - password with repo access
     * @return --> The file content will returned as a String
     * Note: Branch Name passed as System property will be used to append to the file Access URL
     * @throws Exception
     */
    public static String getFileContentFromRepository(String urlToAccess, String userName, String password) throws Exception {
        String encodedCredentials = Base64.getEncoder().encodeToString((userName + ":" + password).getBytes(StandardCharsets.UTF_8));
        //App Branch Name parameter that has been given in the Bamboo plan will be used to generate the indexRef and appended to URL access
        String indexRef = ReadBitBucketRawFile.generateIndexUsingBranchName();
        urlToAccess = urlToAccess + "?" + indexRef;
        URL repositoryUrl = new URL(urlToAccess);
        Logger.logComment("URL for BitBucket Repo Property file: " + repositoryUrl);
        HttpURLConnection connection = (HttpURLConnection) repositoryUrl.openConnection();
        //Authentication
        connection.addRequestProperty("Authorization", "Basic " + encodedCredentials);
        connection.setRequestMethod("GET");
        connection.connect();
        Assert.assertTrue(connection.getResponseCode() == 200,
                String.format(" '%s' URL connect is not successful please check the '%s' user access and the url", urlToAccess, userName));
        InputStream connectionDataStream = connection.getInputStream();
        return IOUtils.toString(connectionDataStream, StandardCharsets.UTF_8);
    }

    /**
     * Generate the Encoded BitBucket URL index based on head of the branch based on the appBranch System property parameter
     *
     * @return index Ref with branch Name
     * @throws Exception
     */
    private static String generateIndexUsingBranchName() {
        /*
         * App Branch Name parameter has been given in the Bamboo plan
         * This property is used to pick the property file from BitBucket, so it need to match with the Application Deployment branch name
         * Branch Name should include any prefix branch like release/feature/bugfix also in the branch name
         * e.g : release/5.35.0 or develop or bugfix/BDBN-6091-more-missing-urls or hotfix/UpdateSSOURLsPerfEnv or feature/updating_perf_with_server
         */
        String branch = System.getProperty("appBranch");
        return String.format("at=refs%s", URLEncoder.encode("/heads/" + branch, StandardCharsets.UTF_8));
    }


}


