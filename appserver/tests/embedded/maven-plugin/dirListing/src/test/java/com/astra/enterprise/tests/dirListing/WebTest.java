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


package com.astra.enterprise.tests.dirListing;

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

    private String contextPath = "test";
    
    @BeforeClass
    public static void setup() throws IOException {
    }

    @Test
    public void testWeb() throws Exception {
        goGet("localhost", 8080, "", contextPath+"/");
    }

    private static void goGet(String host, int port,
                              String result, String contextPath) throws Exception {
        try {
            URL servlet = new URL("http://localhost:8080/test");
            URLConnection yc = servlet.openConnection();
            BufferedReader in = new BufferedReader(new InputStreamReader(
                    yc.getInputStream()));
            String line = null;            
            int index=0, lineNum=0;
            String cookies = "";
            while ((line = in.readLine()) != null) {
                System.out.println(lineNum + ": " + line);
                if (line.indexOf("Directory Listing") != -1){
                    System.out.println("Getting a \"Directory Listing\"");
                    count++;
                    break;
                }
                lineNum++;
            }
            Assert.assertTrue(count==EXPECTED_COUNT);
        } catch(Exception e) {
            e.printStackTrace();
            throw e;
        }
   }

}
