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


package com.sun.s1asdev.security.wss.roles.ejb;

import javax.annotation.security.RolesAllowed;
import javax.ejb.Local;
import javax.ejb.Stateful;

@Stateful
@Local({SfulLocal.class})
public class SfulEJB implements SfulLocal {
    @RolesAllowed(value={"javaee"})
    public String hello() {
        return "hello from Sful";
    }

    @RolesAllowed(value={"ejbuser"})
    public String goodBye() {
        return "goodBye from Sful";
    }
}
