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


package com.astra.enterprise.tests.jmxUndeployEvent;

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.net.HttpURLConnection;

public class WebTest {
           
    private String contextPath = "test";
    
    @BeforeClass
    public static void setup() throws IOException {
    }

    @Test
    public void testWeb() throws Exception {
        URL url = new URL("http://localhost:8080/"+contextPath+"/ServletTest");
        URLConnection conn = url.openConnection();
        if (conn instanceof HttpURLConnection) {
            HttpURLConnection urlConnection = (HttpURLConnection)conn;
            urlConnection.setDoOutput(true);
            DataOutputStream out =
                    new DataOutputStream(urlConnection.getOutputStream());
            out.writeByte(1);
            int responseCode=  urlConnection.getResponseCode();
            System.out.println("responseCode: " + responseCode);
            Assert.assertTrue(urlConnection.getResponseCode()==404);
        }
   }

}
