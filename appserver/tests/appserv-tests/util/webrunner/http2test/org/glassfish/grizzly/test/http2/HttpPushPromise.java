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


package org.glassfish.grizzly.test.http2;

import org.glassfish.grizzly.http.HttpContent;
import org.glassfish.grizzly.http.HttpRequestPacket;
import org.glassfish.grizzly.http.HttpResponsePacket;

/**
 * A simple Http2 push promise based on Grizzly runtime.
 *
 * @author Shing Wai Chan
 */
public class HttpPushPromise {
    private HttpRequestPacket request;
    private boolean push = false;

    HttpPushPromise(HttpContent httpContent) {
        this.request = ((HttpResponsePacket)httpContent.getHttpHeader()).getRequest();
    }

    public String getQueryString() {
        return request.getQueryString();
    }

    public String getMethod() {
        return request.getMethod().toString();
    }

    public String getHeader(String key) {
        return request.getHeader(key);
    }
}
