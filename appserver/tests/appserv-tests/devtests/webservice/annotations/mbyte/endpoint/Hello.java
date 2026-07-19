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


package endpoint;

import javax.jws.WebService;
import javax.jws.WebMethod;

@WebService(
    name="Hello",
    serviceName="Hello\u00EEService",
    targetNamespace="http://example.com/Hello"
)
public class Hello {
	public Hello() {}

	@WebMethod(operationName="sayHello", action="urn:SayHello")
	public String sayHello(String who) {
		return "WebSvcTest-Hello " + who;
	}

	@WebMethod(operationName="sayDoubleHello", action="urn:SayHello")
	public String sayDoubleHello(String who) {
		return "WebSvcTest-Double-Hello " + who + " AND " + who;
	}
}
