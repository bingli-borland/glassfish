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


import java.net.HttpURLConnection;
import java.net.URL;

import com.sun.appserv.test.BaseDevTest;

/*
 * Unit test for 6328909
 */
public class WebTest extends BaseDevTest {
    private static final String EXPECTED_CONTENT_TYPE = "text/plain;charset=iso-8859-1";
    private String host;
    private int port;

    public WebTest() {
        host = antProp("http.host");
        port = Integer.valueOf(antProp("http.port"));
    }

    public static void main(String[] args) {
        new WebTest().doTest();
    }

    public void doTest() {
        try {
            invoke(null);
            report("no-content-type", invoke(null));
            report("set-content-type-value", asadmin("set",
                "configs.config.server-config.network-config.protocols.protocol.http-listener-1.http."
                    + "default-response-type=" + EXPECTED_CONTENT_TYPE));
            report("default-content-type", invoke(EXPECTED_CONTENT_TYPE));
            report("set-content-type-value", asadmin("set",
                "configs.config.server-config.network-config.protocols.protocol.http-listener-1.http."
                    + "default-response-type="));
            report("no-content-type-again", invoke(null));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        } finally {
            stat.printSummary();
        }
    }

    private boolean invoke(final String expected) throws Exception {
        URL url = new URL("http://" + host + ":" + port + "/test.xyz");
        System.out.println("Connecting to: " + url.toString());
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.connect();
        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new Exception("Wrong response code. Expected: 200, received: " + responseCode);
        }
        String contentType = conn.getHeaderField("Content-Type");
        return expected == null ? contentType == null : contentType.equals(expected);
    }

    @Override
    protected String getTestName() {
        return "default-content-type";
    }

    @Override
    protected String getTestDescription() {
        return "Tests that the default content type can be set correctly";
    }
}
