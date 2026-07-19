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


import java.lang.*;
import java.io.*;
import java.util.*;
import java.net.*;

import com.sun.ejte.ccl.reporter.*;
/**
 * Test HttpServletResponse#reset and #setCharacterEncoding.
 */
public class WebTest {
    
    private static final String TEST_NAME = "servlet-3.1-servlet-context-get-virtual-server-name";
    
    static SimpleReporterAdapter stat=
        new SimpleReporterAdapter("appserv-tests");

    public static void main(String args[]) {

        stat.addDescription("Test ServletContext.getVirtualServerName");

        String host = args[0];
        String portS = args[1];
        String contextRoot = args[2];
        String virtualServerName = args[3];

        int port = new Integer(portS).intValue();
        try {
            boolean result = goGet(host, port, contextRoot + "/test", virtualServerName);
            stat.addStatus(TEST_NAME, (result)? stat.PASS : stat.FAIL);
        } catch(Exception ex) {
            ex.printStackTrace();
            stat.addStatus(TEST_NAME, stat.FAIL);
        }

        stat.printSummary();
    }

    private static boolean goGet(String host, int port, String contextPath,
            String expectedResult) throws Exception {
        
        boolean result = false;

        try (Socket sock = new Socket(host, port);
             OutputStream os = sock.getOutputStream();
             InputStream is = sock.getInputStream();
             BufferedReader bis = new BufferedReader(new InputStreamReader(is));
        ) {
            String getPath = "GET " + contextPath + " HTTP/1.0\n";
            System.out.println(getPath);
            os.write(getPath.getBytes());
            os.write("\n".getBytes());

            String line = null;

            int lineNum=0;
            while ((line = bis.readLine()) != null) {
                System.out.println(line);
                if (line.equals(expectedResult)) {
                    result = true;
                    break;
                }
            }
            
        } 

        return result;
    }
}
