package com.quantum.steps.api.bos;

import com.quantum.listeners.ProxyListener;
import com.quantum.steps.Logger;

import javax.net.ssl.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BOS_Logs_Retrieve {

    public static final String bosLogPath = "https://10.194.33.158/nfs/host-wise/bolbbcclq2app01/apps/common/logs/BDBBOS-server11/BDBBOSServices.log";
    //public static final String bosLogPath = "https://olb-bcclqaihs01.srvmgt.bmogc.net/nfs/host-wise/bolbbcclq2app01/apps/common/logs/BDBBOS-server11/BDBBOSServices.log";

    public static Stack getMatchingStringList(int sizeToSearchMB,Pattern searchPattern) throws Exception {
        //Converting Size to Bytes
        int sizeInBytes = sizeToSearchMB * 1048576;
        Stack<String> matchingValuesStack = new Stack<>();
        InputStream stream = null;
        // Create a trust manager that does not validate certificate chains
        TrustManager[] trustAllCerts = new TrustManager[]{
                new X509TrustManager() {
                    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                        return new X509Certificate[0];
                    }

                    public void checkClientTrusted(
                            java.security.cert.X509Certificate[] certs, String authType) {
                    }

                    public void checkServerTrusted(
                            java.security.cert.X509Certificate[] certs, String authType) {
                    }
                }
        };
        // Install the all-trusting trust manager
        try {
            SSLContext sc = SSLContext.getInstance("SSL");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
            HttpsURLConnection.setDefaultHostnameVerifier(new NullHostnameVerifier());
            // Now we can access an https URL without having the certificate in the truststore
            URL url = new URL(bosLogPath);
            HttpsURLConnection urlConnection = (HttpsURLConnection) url.openConnection();
            int contentLength = urlConnection.getContentLength();
            urlConnection.disconnect();
            urlConnection = (HttpsURLConnection) url.openConnection();
            if (sizeInBytes < contentLength) {
                String range = (contentLength - sizeInBytes) + "-" + contentLength;
                Logger.logComment("Range being read: " + range);
                urlConnection.setRequestProperty("Range", "bytes=" + range);
            }
            stream = urlConnection.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(stream));
            Pattern pattern = searchPattern;
            String strLine;
            while ((strLine = br.readLine()) != null) {
                Matcher matcher = pattern.matcher(strLine);
                if (matcher.find()) {
                    Logger.logComment(String.format("Matching '%s' log line matches pattern '%s'",strLine,pattern));
                    matchingValuesStack.add(matcher.group());
                }
            }
            br.close();
            stream.close();
            urlConnection.disconnect();
        } catch (Exception e) {
            Logger.logWarning("Unable to create a fetch logs exception seen " + e.getMessage());
            throw e;
        }
        return matchingValuesStack;
    }

    public static class NullHostnameVerifier implements HostnameVerifier {
        public boolean verify(String hostname, SSLSession session) {
            return true;
        }
    }

    //Main Method to check the log functionality
    public static void main(String[] args) {
        String ocifIDSessionIDRegx = "OcifId from ISAM: .*, SessionId from ISAM: .*, OcifId in CCM: \\d{15}, SessionId in CCM: [^}]*";
        Pattern p = Pattern.compile(ocifIDSessionIDRegx);
        try {
            Stack returnedStack = BOS_Logs_Retrieve.getMatchingStringList(20, p);
            Logger.logComment((String)returnedStack.lastElement());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
