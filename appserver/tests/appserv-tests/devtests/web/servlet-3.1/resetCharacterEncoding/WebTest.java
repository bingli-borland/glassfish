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
    
    private static final String TEST_NAME = "servlet-3.1-reset-character-encoding";
    private static final String EXPECTED_CONTENT_TYPE = "Content-Type: text/plain;charset=Big5";
    private static final String EXPECTED_RESPONSE="Done";
    
    static SimpleReporterAdapter stat=
        new SimpleReporterAdapter("appserv-tests");

    public static void main(String args[]) {

        stat.addDescription("Test setCharacterEncoding after reset");

        String host = args[0];
        String portS = args[1];
        String contextRoot = args[2];

        int port = new Integer(portS).intValue();
        try {
            boolean result = goGet(host, port, contextRoot + "/test", EXPECTED_CONTENT_TYPE);
            boolean result2 = goGet(host, port, contextRoot + "/test2", null);
            stat.addStatus(TEST_NAME, ((result && result2)? stat.PASS : stat.FAIL));
        } catch(Exception ex) {
            ex.printStackTrace();
            stat.addStatus(TEST_NAME, stat.FAIL);
        }

        stat.printSummary();
    }

    private static boolean goGet(String host, int port, String contextPath,
            String expectedContentType) throws Exception {
        
        boolean result = false;
        boolean hasExpectedContentType = (expectedContentType == null);
        boolean hasDone = false;
        Socket s = null;
        OutputStream os = null;
        InputStream is = null;
        BufferedReader bis = null;

        try{
            s = new Socket(host, port);
            os = s.getOutputStream();
            String getPath = "GET " + contextPath + " HTTP/1.0\n";
            System.out.println(getPath);
            os.write(getPath.getBytes());
            os.write("\n".getBytes());

            is = s.getInputStream();
            bis = new BufferedReader(new InputStreamReader(is));
            String line = null;

            int lineNum=0;
            while ((line = bis.readLine()) != null) {
                System.out.println(lineNum + ": " + line);
                if (expectedContentType == null && line.startsWith("Content-Type:")) {
                    hasExpectedContentType = false;
                } else if (expectedContentType != null && line.equals(expectedContentType)) {
                    hasExpectedContentType = true;
                } else if (EXPECTED_RESPONSE.equals(line)) {
                    hasDone = true;
                }
                lineNum++;
            }
            
            result = hasExpectedContentType && hasDone;

         } finally {
            try {
                if (os != null) os.close();
            } catch (IOException ex) {}
            try {
                if (s != null) s.close();
            } catch (IOException ex) {}
            try {
                if (is != null) is.close();
            } catch (IOException ex) {}
            try {
                if (bis != null) bis.close();
            } catch (IOException ex) {}
        }

        return result;
    }
}
