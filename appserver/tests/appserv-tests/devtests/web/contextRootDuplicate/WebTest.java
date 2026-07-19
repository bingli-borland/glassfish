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

/*
 * Unit test for GLASSFISH-18861 
 * 
 * After setting context root of two wars which deployed on the server target with the same value,
 * both of the two wars accessed failed.
 *
 */
public class WebTest {

    private static SimpleReporterAdapter stat
        = new SimpleReporterAdapter("appserv-tests");
    private static final String TEST_NAME = "context-root-duplicate";

    private String host;
    private String port;
    private String contextRoot1;
    private String contextRoot2;

    public WebTest(String[] args) {
        host = args[0];
        port = args[1];
        contextRoot1 = args[2];
        contextRoot2 = args[3];
    }
    
    public static void main(String[] args) {
        stat.addDescription("Unit test for GLASSFISH-18861");
        WebTest webTest = new WebTest(args);
        webTest.doTest();
        stat.printSummary(TEST_NAME);
    }

    public void doTest() {     
        try { 
            invokeJsp();
        } catch (Exception ex) {
            System.out.println(TEST_NAME + " test failed.");
            stat.addStatus(TEST_NAME, stat.FAIL);
            ex.printStackTrace();
        }
    }

    private void invokeJsp() throws Exception {

        URL url = new URL("http://" + host + ":" + port + "/"
                          + contextRoot1 + "/jsp/test.jsp");
        System.out.println("Connecting to: " + url.toString());
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.connect();

        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            System.out.println("Wrong response code. Expected: 200, received: "
                           + responseCode);
            stat.addStatus(TEST_NAME, stat.FAIL);
            return;
        }

        url = new URL("http://" + host + ":" + port + "/"
                          + contextRoot2 + "/jsp/test.jsp");
        System.out.println("Connecting to: " + url.toString());
        conn = (HttpURLConnection) url.openConnection();
        conn.connect();
        responseCode = conn.getResponseCode();

        if (responseCode == 200) {
            stat.addStatus(TEST_NAME, stat.PASS);
        } else {
            System.out.println("Wrong response code. Expected: 200, received: "
                           + responseCode);
            stat.addStatus(TEST_NAME, stat.FAIL);
        }
    }
}
