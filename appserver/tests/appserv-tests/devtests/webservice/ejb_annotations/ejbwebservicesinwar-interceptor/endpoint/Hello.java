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
import javax.annotation.Resource;
import javax.ejb.SessionContext;


@javax.ejb.Stateless
@WebService(
    name="Hello",
    serviceName="HelloService",
    targetNamespace="http://example.com/Hello"
)
public class Hello {
@Resource
   private SessionContext sc;

	public Hello() {}

	@WebMethod(operationName="sayHello", action="urn:SayHello")
        @javax.interceptor.Interceptors(SimpleInterceptor.class)
	public String sayHello(Object who) {
		return "Hello " + who  ;

	}
}
