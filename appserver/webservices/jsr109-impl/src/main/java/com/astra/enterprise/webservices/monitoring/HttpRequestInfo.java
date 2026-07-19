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

public interface HttpRequestInfo {
    /**
        * Return the Http request instance
        * @return the http request
        */
       public HttpServletRequest getRequest();
            
}
