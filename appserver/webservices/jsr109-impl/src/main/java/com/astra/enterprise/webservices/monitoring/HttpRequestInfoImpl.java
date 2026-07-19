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


package com.astra.enterprise.webservices.monitoring;

import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author dochez
 */
public class HttpRequestInfoImpl extends HttpTransportInfo 
    implements HttpRequestInfo {
    
    final HttpServletRequest request;
    
    /** Creates a new instance of HttpRequestInfoImpl */
    public HttpRequestInfoImpl(HttpServletRequest request) {
        this.request = request;
    }
    
    /**
     * @return the http servlet request
     */
    public HttpServletRequest getRequest() {
        return request;
    }
}
