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


package com.sun.s1asdev.deployment.ejb30.web.jsp;

import javax.ejb.Remote;
import javax.ejb.Stateless;

@Stateless
@Remote({Dummy.class})
public class DummyEJB implements Dummy {

    public String hello() {
        return "Hello World";
    }
}
