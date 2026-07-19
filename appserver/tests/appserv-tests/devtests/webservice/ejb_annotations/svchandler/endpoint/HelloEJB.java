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
import javax.ejb.Stateless;

@WebService(endpointInterface="endpoint.Hello")
@Stateless
@javax.jws.HandlerChain(name="some name", file="META-INF/myhandler.xml")
public class HelloEJB implements Hello {

    public String sayHello(String who) {
        return "WebSvcTest-Hello " + who;
    }
}
