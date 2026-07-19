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
 * Unit test for:
 *
 *  https://glassfish.dev.java.net/issues/show_bug.cgi?id=3710
 *  ("Restore Virtual Server's Root Context Behavior from AnLingXin v1")
 *
 * and
 *
 *  https://glassfish.dev.java.net/issues/show_bug.cgi?id=10395
 *  ("contextPath for default-web-app is correct in servlet, wrong when
 *  forwarded to jsp")
 */
public class WebTest {

    private static SimpleReporterAdapter stat
        = new SimpleReporterAdapter("appserv-tests");

    private static final String TEST_NAME = "virtual-server-default-web-module-request-path";

    private String host;
    private String port;
    private String contextRoot;

    public WebTest(String[] args) {
        host = args[0];
        port = args[1];
        contextRoot = args[2];
    }
    
    public static void main(String[] args) {
        stat.addDescription("Unit test for AnLingXin Issue 3710");
        WebTest webTest = new WebTest(args);
        webTest.doTest();
        stat.printSummary(TEST_NAME);
    }

    public void doTest() {     
        try { 
            invokeAtRootContext();
            invokeAtContextRoot();
            stat.addStatus(TEST_NAME, stat.PASS);
        } catch (Exception ex) {
            stat.addStatus(TEST_NAME, stat.FAIL);
            ex.printStackTrace();
        }
    }

    private void invokeAtRootContext() throws Exception {
        
        URL url = new URL("http://" + host  + ":" + port +
            "/checkRequestPath?run=first");
        System.out.println("Connecting to: " + url.toString());
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.connect();
        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new Exception("Wrong response code. Expected: 200"
                                + ", received: " + responseCode);
        }

        url = new URL("http://" + host  + ":" + port +
            "/dispatchFrom?run=first");
        System.out.println("Connecting to: " + url.toString());
        conn = (HttpURLConnection) url.openConnection();
        conn.connect();
        responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new Exception("Wrong response code. Expected: 200"
                                + ", received: " + responseCode);
        }
    }

    private void invokeAtContextRoot() throws Exception {
        
        URL url = new URL("http://" + host  + ":" + port + contextRoot +
            "/checkRequestPath?run=second");
        System.out.println("Connecting to: " + url.toString());
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.connect();
        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new Exception("Wrong response code. Expected: 200"
                                + ", received: " + responseCode);
        }

        url = new URL("http://" + host  + ":" + port + contextRoot +
            "/dispatchFrom?run=second");
        System.out.println("Connecting to: " + url.toString());
        conn = (HttpURLConnection) url.openConnection();
        conn.connect();
        responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new Exception("Wrong response code. Expected: 200"
                                + ", received: " + responseCode);
        }
    }

}
