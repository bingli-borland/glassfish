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


package wftest;

import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class WFStatelessBean {
    @EJB WFStatelessBean2 wfsb2;

    public String hello() {
        return wfsb2.hello();
    }
}
