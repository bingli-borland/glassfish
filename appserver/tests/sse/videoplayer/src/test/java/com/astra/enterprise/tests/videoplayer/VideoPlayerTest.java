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


package com.astra.enterprise.tests.videoplayer;

import org.junit.Assert;
import org.junit.Test;

import java.net.HttpURLConnection;
import java.net.URL;

/**
 * This application really need to be tested from browser as it makes SSE.
 * The following tests the CDI injection of ServerSentEventHandlerContext
 *
 * @author Jitendra Kotamraju
 */
public class VideoPlayerTest {
    @Test
    public void testBroadcast() throws Exception {
        URL url = new URL("http://localhost:8080/videoplayer/");
        HttpURLConnection uc = (HttpURLConnection) url.openConnection();
        if (uc.getResponseCode() != 200) {
            throw new RuntimeException("Invoked main page, got HTTP response code="+uc.getResponseCode());
        }

        url = new URL("http://localhost:8080/videoplayer/remotecontrol/play");
        uc = (HttpURLConnection) url.openConnection();
        if (uc.getResponseCode() != 200) {
            throw new RuntimeException("Invoked play URL, got HTTP response code="+uc.getResponseCode());
        }
    }
}
