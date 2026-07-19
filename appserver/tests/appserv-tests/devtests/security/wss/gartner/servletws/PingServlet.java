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


package com.sun.s1asdev.security.wss.gartner;

import javax.jws.WebService;

@WebService(targetNamespace="http://gartner.wss.security.s1asdev.sun.com")
public class PingServlet {
    private static String id = "Sun Java System Application Server 9 - (Servlet Endpoint) ";

    public String ping(String text) {
        return id + text;
    }
}
