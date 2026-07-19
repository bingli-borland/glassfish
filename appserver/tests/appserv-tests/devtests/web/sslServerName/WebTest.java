/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.KeyStore;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

import com.sun.appserv.test.BaseDevTest;

/**
 * Bugster 6480567
 */
public class WebTest extends BaseDevTest {

    public WebTest(String host, String port, String contextRoot, String trustStorePath) {
        HttpsURLConnection connection = null;
        try {
            SSLSocketFactory ssf = getSSLSocketFactory(trustStorePath);
            connection = doSSLHandshake("https://" + host + ":" + port + "/", ssf);
            int count = 1;
            checkStatus(connection, count++);
            connection.disconnect();

            connection = doSSLHandshake("https://" + host  + ":" + port + "/" + contextRoot + "/ServletTest", ssf);
            checkStatus(connection, count++);
        } catch (Throwable t) {
            t.printStackTrace();
        } finally {
            if(connection != null) {
                connection.disconnect();
            }
        }

        stat.printSummary();
    }

    @Override
    protected String getTestName() {
        return "sslServerName";
    }

    @Override
    protected String getTestDescription() {
        return "serverName SSL";
    }

    public static void main(String args[]) throws Exception{
        new WebTest(args[0], args[1], args[2], args[3]);

    }

    private SSLSocketFactory getSSLSocketFactory(String trustStorePath) throws Exception {
        SSLContext sc = SSLContext.getInstance("TLS");
        sc.init(null, getTrustManagers(trustStorePath), null);
        return sc.getSocketFactory();
    }

    private HttpsURLConnection doSSLHandshake(String urlAddress, SSLSocketFactory ssf) throws Exception {
        URL url = new URL(urlAddress);
        HttpsURLConnection.setDefaultSSLSocketFactory(ssf);
        HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();

        connection.setHostnameVerifier(new HostnameVerifier() {
                public boolean verify(String rserver, SSLSession sses) {
                    return true;
                }
        });
        connection.setDoOutput(true);
        return connection;
    }

    private void checkStatus(HttpsURLConnection connection, final int iteration) throws Exception {
        report("response-code-" + iteration, connection.getResponseCode() == 200);
    }

    private TrustManager[] getTrustManagers(String path) throws Exception {
        TrustManager[] tms = null;
        InputStream stream;

        stream = new FileInputStream(path);
        try {
            KeyStore trustStore = KeyStore.getInstance("JKS");
            trustStore.load(stream, null);
            stream.close();
            stream = null;
            TrustManagerFactory tmf = TrustManagerFactory.getInstance(
                    TrustManagerFactory.getDefaultAlgorithm());
            tmf.init(trustStore);
            tms = tmf.getTrustManagers();

        } finally {
            if (stream != null) {
                try {
                    stream.close();
                } catch (IOException ioe) {
                    // Do nothing
                }
            }
        }

        return tms;
    }

}
