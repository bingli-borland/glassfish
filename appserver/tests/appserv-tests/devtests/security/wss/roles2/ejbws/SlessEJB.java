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


package com.sun.s1asdev.security.wss.roles2.ejb;

import javax.annotation.security.RolesAllowed;
import javax.ejb.Local;
import javax.ejb.Stateless;

@Stateless
@Local({SlessLocal.class})
public class SlessEJB implements SlessLocal {
    @RolesAllowed(value={"j2ee"})
    public String hello() {
        return "hello from Sless";
    }

    @RolesAllowed(value={"javaee"})
    public String goodBye() {
        return "goodBye from Sless";
    }
}
