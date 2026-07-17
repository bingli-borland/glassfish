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
import javax.ejb.*;

@WebService
@Stateless
@Local(NewSessionBeanLocal.class)
@Remote(NewSessionBeanRemote.class)

public class WebServiceEJB implements NewSessionBeanRemote, NewSessionBeanLocal {

    public String sayHello(String who) {
        return "WebSvcTest-Hello " + who;
    }
}
