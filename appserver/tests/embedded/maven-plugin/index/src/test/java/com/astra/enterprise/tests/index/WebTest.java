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


package com.astra.enterprise.tests.index;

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
    
    @BeforeClass
    public static void setup() throws IOException {
    }

    @Test
    public void testWeb() throws Exception {
        try {
            URL servlet = new URL("http://localhost:8080");
            URLConnection yc = servlet.openConnection();
            BufferedReader in = new BufferedReader(new InputStreamReader(
                    yc.getInputStream()));

            String originalLoc = servlet.toString();
            System.out.println("\n Invoking url: " + servlet.toString());
            if (yc instanceof HttpURLConnection) {
                HttpURLConnection urlConnection = (HttpURLConnection)yc;
                urlConnection.setDoOutput(true);

                DataOutputStream out =
                   new DataOutputStream(urlConnection.getOutputStream());
                                    out.writeByte(1);

               int responseCode=  urlConnection.getResponseCode();
               System.out.println("Response code: " + responseCode + " Expected code: 200");
               Assert.assertTrue(urlConnection.getResponseCode()==200);
            }

        } catch(Exception e) {
            e.printStackTrace();
            throw e;
        }
   }

}
