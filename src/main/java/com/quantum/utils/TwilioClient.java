package com.quantum.utils;

import com.quantum.listeners.ProxyListener;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.twilio.Twilio;
import com.twilio.base.ResourceSet;
import com.twilio.http.HttpClient;
import com.twilio.http.NetworkHttpClient;
import com.twilio.http.TwilioRestClient;
import com.twilio.rest.api.v2010.account.Message;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.ProxyAuthenticationStrategy;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;

import java.util.stream.Stream;
import java.util.stream.StreamSupport;


public class TwilioClient {
    private String username;
    private String password;
    private String proxyHost;
    private int proxyPort;
    private HttpClient httpClient;

    public static final String ACCOUNT_SID = "AC5a8da1cb9b073e5aadbe365f7f82d249";
    public static final String AUTH_TOKEN = "f3a53bb999c21c7e43df788e99b31931";

    /**
     * Constructor for ProxiedTwilioClientCreator
     * @param username
     * @param password
     * @param proxyHost
     * @param proxyPort
     */
    public TwilioClient(String username, String password, String proxyHost, int proxyPort) {
        this.username = username;
        this.password = password;
        this.proxyHost = proxyHost;
        this.proxyPort = proxyPort;
    }

    /**
     * Creates a custom HttpClient based on default config as seen on:
     * {@link com.twilio.http.NetworkHttpClient#NetworkHttpClient() constructor}
     */
    private void createHttpClient() {
        RequestConfig config = RequestConfig.custom()
                .setConnectTimeout(10000)
                .setSocketTimeout(30500)
                .build();

        PoolingHttpClientConnectionManager connectionManager = new PoolingHttpClientConnectionManager();
        connectionManager.setDefaultMaxPerRoute(10);
        connectionManager.setMaxTotal(10*2);

        HttpHost proxy = new HttpHost(proxyHost, proxyPort);

        CredentialsProvider credsProvider = new BasicCredentialsProvider();
        credsProvider.setCredentials(
                new AuthScope(ProxyListener.proxyHost, ProxyListener.proxyPort),
                new UsernamePasswordCredentials(ProxyListener.proxyUser, ProxyListener.proxyPassword));


        HttpClientBuilder clientBuilder = HttpClientBuilder.create();
        clientBuilder
                .setConnectionManager(connectionManager)
                .setProxy(proxy)
                .setProxyAuthenticationStrategy(new ProxyAuthenticationStrategy())
                .setDefaultCredentialsProvider(credsProvider)
                .setDefaultRequestConfig(config);

        // Inclusion of Twilio headers and build() is executed under this constructor
        this.httpClient = new NetworkHttpClient(clientBuilder);
    }

    /**
     * Get the custom client or builds a new one
     * @return a TwilioRestClient object
     */
    public TwilioRestClient getClient() {
        if (this.httpClient == null) {
            this.createHttpClient();
        }

        TwilioRestClient.Builder builder = new TwilioRestClient.Builder(username, password);
        return builder.httpClient(this.httpClient).build();
    }

    /**
     * Method to get the OTP via SMS from Twilio
     * @return OTP as string
     */
    public static String getOTPSMS() throws Exception {
        if (AutomationData.Environments.isProd()) {
            Logger.logComment("Using Twilio Client to get OTP in Production");

            Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
            TwilioClient clientCreator = new TwilioClient(ACCOUNT_SID, AUTH_TOKEN, ProxyListener.proxyHost, ProxyListener.proxyPort);
            TwilioRestClient twilioRestClient = clientCreator.getClient();
            Twilio.setRestClient(twilioRestClient);

            String sms = getMessage();
            String onlyDigits = sms.replaceAll("[^-?0-9]", "").substring(0, 6);

            return onlyDigits;
        } else {
            Logger.logComment("Using Static OTP since Non Production environment");
            return AutomationData.STATIC_OTP;
        }
    }

    /**
     * Method to get the first inbound message
     * @return
     */
    public static String getMessage() throws Exception {
        String otpPhoneNumber = AutomationData.getOtpPhoneNumber();
        return getMessages().filter(m -> m.getDirection().compareTo(Message.Direction.INBOUND) == 0)
                .filter(m -> m.getTo().equals(otpPhoneNumber)).map(Message::getBody).findFirst()
                .orElseThrow(IllegalStateException::new);
    }

    /**
     * Method to get all messages from the twilio account
     * @return
     */
    private static Stream<Message> getMessages() {
        ResourceSet<Message> messages = Message.reader(ACCOUNT_SID).read();
        return StreamSupport.stream(messages.spliterator(), false);

    }
}
