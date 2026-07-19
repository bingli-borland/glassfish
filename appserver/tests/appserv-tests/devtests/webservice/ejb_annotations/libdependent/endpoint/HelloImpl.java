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
import outsidepkg.RetVal;

@WebService
@Stateless
public class HelloImpl {

    public RetVal sayHello(String who) {
        return new RetVal("WebSvcTest-Hello " + who);
    }
}
