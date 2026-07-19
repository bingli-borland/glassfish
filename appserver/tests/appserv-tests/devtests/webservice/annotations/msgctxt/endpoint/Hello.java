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
import javax.annotation.Resource;
import javax.xml.ws.WebServiceContext;

@WebService
public class Hello {
	
    @Resource WebServiceContext wsc;

    public String sayHello(String param) {
        javax.xml.ws.handler.MessageContext m = wsc.getMessageContext();
        if(m == null)
            return "WebService Context injection failed";
        if(wsc != null)
            return "WebSvcTest-Hello " + param;
        return "WebService Context injection failed";
    }
}
