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


package com.astra.enterprise.tests.sse.basic;

import org.junit.Assert;
import org.junit.Test;

import java.net.HttpURLConnection;
import java.net.URL;
import java.io.*;

/**
 * This tests basic Server-Sent Events API
 *
 * @author Jitendra Kotamraju
 */
public class BasicTest {
    @Test
    public void testException() throws Exception {
        URL url = new URL("http://localhost:8080/sse-basic-test/exception");
        HttpURLConnection uc = (HttpURLConnection) url.openConnection();
        if (uc.getResponseCode() != 200) {
            throw new RuntimeException("Invoked main page, got HTTP response code="+uc.getResponseCode());
        }
        BufferedReader rdr = new BufferedReader(new InputStreamReader(uc.getInputStream()));
        String str = rdr.readLine();
        Assert.assertEquals("data:message1", str);
        str = rdr.readLine();
        Assert.assertEquals("", str);
        str = rdr.readLine();
        Assert.assertNull(str);
        rdr.close();
    }
}
