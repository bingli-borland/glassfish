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

import javax.servlet.http.HttpServletResponse;

/**
 * Implementation of the HttpResponseInfo interface
 *
 * @author Jerome Dochez
 */
public class HttpResponseInfoImpl extends HttpTransportInfo 
    implements HttpResponseInfo {
    
    
    final HttpServletResponse response;
    
    /** Creates a new instance of HttpResponseInfoImpl */
    public HttpResponseInfoImpl(HttpServletResponse response) {
        this.response =response;
    }
    
    /**
     * @return the http servlet response
     */
    public HttpServletResponse getResponse() {
        return response;
    }
}
