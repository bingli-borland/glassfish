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


package com.astra.enterprise.tests.embedded.localejbs;

import org.junit.Test;

import java.net.HttpURLConnection;
import java.net.URL;

/**
 * @author bhavanishankar@dev.java.net
 */

public class EjbTest {

    @Test
    public void test() throws Exception {
        URL url = new URL("http://localhost:8080/test/TesterServlet");
        HttpURLConnection uc = (HttpURLConnection)url.openConnection();
        System.out.println("Test status : " + uc.getResponseMessage());
        if(uc.getResponseCode() != 200) {
            throw new Exception(uc.getResponseMessage());
        }
        uc.disconnect();
    }
}
