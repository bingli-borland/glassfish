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


package com.astra.enterprise.admingui.devtests;

import com.astra.enterprise.admingui.devtests.util.SeleniumHelper;
import com.astra.enterprise.admingui.common.util.RestUtil;
import java.util.HashMap;
import com.astra.enterprise.admingui.common.util.RestResponse;
import org.junit.Test;

import static org.junit.Assert.*;


/**
 *
 * @author jasonlee
 */
/*public class RestResponseTest {
    private static final SeleniumHelper helper = SeleniumHelper.getInstance();
    public static final String BASE_URL = helper.getBaseUrl() + "/management/domain";
    static final String URL_UPTIME = BASE_URL + "/uptime";
    static final String URL_GENERATE_JVM_REPORT = BASE_URL + "/servers/server/server/generate-jvm-report";

    @Test
    public void testPostCommand() {
        RestResponse response = RestUtil.get(URL_GENERATE_JVM_REPORT, new HashMap<String, Object>(){{
            put ("type", "summary");
        }});
        final String responseBody = response.getResponseBody();
        System.err.println(responseBody);
        assertTrue(responseBody.contains("Operating System Information"));
    }

    @Test
    public void testGetCommand() {
        RestResponse response = RestUtil.get(URL_UPTIME);
        assertTrue(response.getResponseBody().contains("\"uptime AdminCommand\""));
    }

    @Test
    public void testEndpointExists() {
        RestResponse response = RestUtil.get(URL_UPTIME);
        assertTrue(response.isSuccess());

        response = RestUtil.get(URL_UPTIME + "/forceFailure");
        assertFalse(response.isSuccess());
    }
}*/
