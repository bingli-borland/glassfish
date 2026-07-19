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
 * Unit test for https://glassfish.dev.java.net/issues/show_bug.cgi?id=9181
 * ("Impossible for Servlets added via ServletContext#addServlet to override
 * the mappings of the container's Default- and JspServlet"):
 *
 * Make sure that Servlet added via ServletContext#addServlet may be mapped
 * to '/', which is the URL pattern mapped to the container's DefaultServlet,
 * and "*.jsp(x)", which is the URL pattern mapped to the container's
 * JspServlet.
 */
public class WebTest {

    private static final String TEST_NAME =
        "servlet-context-add-servlet-override-default-and-jsp-servlet-mappings";

    private static SimpleReporterAdapter stat =
        new SimpleReporterAdapter("appserv-tests");

    private static final String EXPECTED = "SUCCESS";

    private String host;
    private String port;
    private String contextRoot;

    public WebTest(String[] args) {
        host = args[0];
        port = args[1];
        contextRoot = args[2];
    }
    
    public static void main(String[] args) {

        stat.addDescription("Unit test for IT 9181");
        WebTest webTest = new WebTest(args);

        try {
            webTest.doTest("/");
            webTest.doTest("/abc.jsp");
            webTest.doTest("/abc.jspx");
            stat.addStatus(TEST_NAME, stat.PASS);
        } catch (Exception ex) {
            ex.printStackTrace();
            stat.addStatus(TEST_NAME, stat.FAIL);
        }

	stat.printSummary();
    }

    public void doTest(String path) throws Exception {
        URL url = new URL("http://" + host  + ":" + port + contextRoot + path);
        System.out.println("Connecting to: " + url.toString());

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.connect();
        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new Exception("Unexpected return code: " + responseCode);
        }

        InputStream is = null;
        BufferedReader input = null;
        try {
            is = conn.getInputStream();
            input = new BufferedReader(new InputStreamReader(is));
            String line = input.readLine();
            if (!EXPECTED.equals(line)) {
                throw new Exception("Wrong response. Expected: " + EXPECTED +
                    ", received: " + line);
            }
        } finally {
            try {
                if (is != null) {
                    is.close();
                }
            } catch (IOException ioe) {
                // ignore
            }
            try {
                if (input != null) {
                    input.close();
                }
            } catch (IOException ioe) {
                // ignore
            }
        }
    }
}
