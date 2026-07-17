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


package endpoint;

import javax.jws.WebService;

@WebService(
    name="Hello",
    serviceName="HelloService",
    portName="Hello"
)
public class Hello2 {
	
    public String sayHello(String param) {
	return "WebSvcTest-Hello " + param;
    }
}
