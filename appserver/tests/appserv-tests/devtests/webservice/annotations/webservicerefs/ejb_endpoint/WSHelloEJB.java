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


package ejb_endpoint;

import javax.jws.WebService;
import javax.ejb.Stateless;

@WebService(endpointInterface="ejb_endpoint.WSHello")
@Stateless
public class WSHelloEJB implements WSHello {

    public String sayEjbHello(String who) {
        return "WebSvcTest-EJB-Hello " + who;
    }
}
