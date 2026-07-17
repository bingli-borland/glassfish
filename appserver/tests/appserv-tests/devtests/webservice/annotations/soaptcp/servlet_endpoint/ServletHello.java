/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package servlet_endpoint;

import javax.jws.WebService;

@WebService
public class ServletHello {
	
    public String sayServletHello(String param) {
	return "WebSvcTest-Servlet-Hello " + param;
    }
}
