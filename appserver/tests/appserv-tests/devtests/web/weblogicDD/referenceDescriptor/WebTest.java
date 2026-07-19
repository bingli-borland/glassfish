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
 * Unit test for resource-description, resource-env-description
 * and ejb-reference-description in weblogicDD.
 * Note that service-reference-description is not tested here.
 */
public class WebTest {

    private static SimpleReporterAdapter stat
        = new SimpleReporterAdapter("appserv-tests");
    private static final String TEST_NAME = "wl-reference-descriptor";
    private static final String EXPECTED_RESPONSE = "Hello:my_queue";

    private String host;
    private String port;
    private String contextRoot;

    public WebTest(String[] args) {
        host = args[0];
        port = args[1];
        contextRoot = args[2];
    }
    
    public static void main(String[] args) {
        stat.addDescription("Unit test for run-as-principal-name in weblogic.xml");
        WebTest webTest = new WebTest(args);
        webTest.doTest();
        stat.printSummary(TEST_NAME);
    }

    public void doTest() {
        try {
            boolean ok = runTest("/mytest", 200, EXPECTED_RESPONSE);
            stat.addStatus(TEST_NAME, ((ok)? stat.PASS : stat.FAIL));
        } catch (Exception ex) {
            stat.addStatus(TEST_NAME, stat.FAIL);
            ex.printStackTrace();
        }
    }

    private boolean runTest(String urlPattern, int statusCode,
            String expectedResponse) throws Exception {

        String url = "http://" + host + ":" + port + contextRoot + urlPattern;
        HttpURLConnection conn = (HttpURLConnection)
            (new URL(url)).openConnection();
        conn.setRequestProperty("Authorization", "Basic amF2YWVlOmphdmFlZQ==");
        conn.connect();

        int code = conn.getResponseCode();
        boolean testStatus = (code == statusCode);

        if (!testStatus) {
            System.out.println("Unexpected return code: " + code);
        }

        if (!testStatus || expectedResponse == null) {
            return testStatus;
        }

        InputStream is = null;
        BufferedReader input = null;
        String line = null;
        try {
            is = conn.getInputStream();
            input = new BufferedReader(new InputStreamReader(is));
            line = input.readLine();
        } finally {
            try {
                if (is != null) {
                    is.close();
                }
            } catch(IOException ioe) {
                // ignore
            }
            try {
                if (input != null) {
                    input.close();
                }
            } catch(IOException ioe) {
                // ignore
            }
        }
        if (!expectedResponse.equals(line)) {
            System.out.println("Wrong response. Expected: " + 
                expectedResponse + ", received: " + line);
            testStatus = false;
        }

        return testStatus;
    }
}
