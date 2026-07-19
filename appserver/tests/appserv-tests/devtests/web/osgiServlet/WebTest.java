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


import java.io.*;
import java.net.*;
import com.sun.ejte.ccl.reporter.*;

/**
 * Unit test for GLASSFISH-18808 [osgi/http] regression of GLASSFISH_13284
 *
 * See also http://java.net/jira/browse/GLASSFISH-13284
 */
public class WebTest{

    private static final String TEST_NAME = "osgi-servlet";

    private static final SimpleReporterAdapter stat=
        new SimpleReporterAdapter("appserv-tests");
    
    private String host;
    private String port;
    private String contextRoot;

    public WebTest(String[] args) {
        host = args[0];
        port = args[1];
        contextRoot = args[2];
    }

    public static void main(String[] args) {

        stat.addDescription("Unit test for 18808");
        WebTest webTest = new WebTest(args);

        try {
            webTest.doTest(webTest.port, 200);
            stat.addStatus(TEST_NAME, stat.PASS);
        } catch (Exception ex) {
            ex.printStackTrace();
            stat.addStatus(TEST_NAME, stat.FAIL);
        }

        stat.printSummary();
    }

    public void doTest(String port, int expectedResponseStatus) throws Exception {

        URL url = new URL("http://" + host  + ":" + port + "/osgi/aa/bb");
        System.out.println("Connecting to: " + url.toString());

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.connect();

        int responseCode = conn.getResponseCode();
        System.out.println("Response code "+responseCode);
        if (responseCode != expectedResponseStatus) {
            throw new Exception("Unexpected return code: " + responseCode +
                ", expected: " + expectedResponseStatus);
        }
    }
}
