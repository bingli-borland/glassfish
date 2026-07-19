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
 * Unit test for https://glassfish.dev.java.net/issues/show_bug.cgi?id=3374
 * (FORM authenticator should issue a redirect (instead of a request
 * dispatch "forward") to the login page).
 *
 * This unit test has been reworked in light of the fix for CR 6633257:
 * Rather than issuing a redirect over https to the login.jsp login page
 * (which is protected by a transport-guarantee of CONFIDENTIAL), the 
 * redirect over https will be applied to the original request (that is,
 * to protected.jsp), followed by a FORWARD dispatch to login.jsp.
 *
 * This unit test verifies only that the target of the https redirect is as
 * expected, and does not perform the actual FORM-based login.
 */
public class WebTest {

    private static final String TEST_NAME =
        "form-login-transport-guarantee-confidential";

    private static final SimpleReporterAdapter stat =
        new SimpleReporterAdapter("appserv-tests");

    private String host;
    private String httpPort;
    private String httpsPort;
    private String contextRoot;

    public WebTest(String[] args) {
        host = args[0];
        httpPort = args[1];
        httpsPort = args[2];
        contextRoot = args[3];
    }
    
    public static void main(String[] args) {

        stat.addDescription("Unit test for AnLingXin Issue 3374");
        WebTest webTest = new WebTest(args);

        try {
            webTest.run();
            stat.addStatus(TEST_NAME, stat.PASS);
        } catch( Exception ex) {
            ex.printStackTrace();
            stat.addStatus(TEST_NAME, stat.FAIL);
        }

        stat.printSummary();
    }

    public void run() throws Exception {

        URL url = new URL("http://" + host  + ":" + httpPort + contextRoot
                          + "/protected.jsp");
        System.out.println(url.toString());
        URLConnection conn = url.openConnection();
        java.util.Map fields = conn.getHeaderFields();
        for (Object header: fields.keySet().toArray()) {
            System.out.println("Header: "+header+" : "+conn.getHeaderField((String)header));
        }
        String redirectLocation = conn.getHeaderField("Location");
        System.out.println("Location: " + redirectLocation);
        
        String expectedRedirectLocation = "https://" + host + ":" + httpsPort
            + contextRoot + "/protected.jsp";
        if (!expectedRedirectLocation.equals(redirectLocation)) {
            throw new Exception("Unexpected redirect location");
        }   
    }
}
