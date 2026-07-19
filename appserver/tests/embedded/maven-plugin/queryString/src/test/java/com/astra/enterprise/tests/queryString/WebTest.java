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


package com.astra.enterprise.tests.queryString;

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URL;
import java.net.URLConnection;

public class WebTest {
        
    private static int count = 0;
    private static int EXPECTED_COUNT = 1;

    private String contextPath = "/test";
    
    @BeforeClass
    public static void setup() throws IOException {
    }

    @Test
    public void testWeb() throws Exception {
        goGet("localhost", 8080, "TEST", contextPath+"/ServletTest");
    }

    private static void goGet(String host, int port,
                              String result, String contextPath) throws Exception {
        try {
            contextPath += "?url=" + contextPath;
            System.out.println("Connecting "+contextPath);
            URL servlet = new URL("http://localhost:8080/"+contextPath);
            //URL servlet = new URL("http://localhost:8080/test/ServletTest?TEST=PASS");
            URLConnection yc = servlet.openConnection();
            BufferedReader in = new BufferedReader(new InputStreamReader(
                    yc.getInputStream()));
            
            String line = null;
            int index;
            while ((line = in.readLine()) != null) {
                index = line.indexOf(result);
                System.out.println("[Server response]" + line);

                int pos = line.indexOf("Location");
                if (pos != -1){
                   contextPath = line.substring(pos + "Location:".length()).trim();
                   in.close();
                   break;
                }
            }

            servlet = new URL("http://localhost:8080/"+contextPath);
            yc = servlet.openConnection();
            in = new BufferedReader(new InputStreamReader(yc.getInputStream()));
            while ((line = in.readLine()) != null) {
                index = line.indexOf(result);
                System.out.println("[Redirect response]" + line);

                if (index != -1) {
                    index = line.indexOf(":");
                    String status = line.substring(index+1);

                    if (status.equalsIgnoreCase("PASS")){
                        count++;
                    } else {
                        break;
                    }
                }
            }
            
        } catch(Exception e) {
            e.printStackTrace();
            throw e;
        }
   }

}
