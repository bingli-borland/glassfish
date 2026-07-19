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
import javax.annotation.PostConstruct;

@WebService(
        name="Hello",
        serviceName="HelloService",
        targetNamespace="http://example.com/Hello"
)
public class Hello {
    String str = "postconstruct NOT called";

    public Hello() {}

    @PostConstruct
    public void postConstMethod() { str = "postconstruct called"; }

    @WebMethod(operationName="sayHello", action="urn:SayHello")
    public String sayHello(String who) {
        return "WebSvcTest-Hello " + who + " " + str;
    }
}
