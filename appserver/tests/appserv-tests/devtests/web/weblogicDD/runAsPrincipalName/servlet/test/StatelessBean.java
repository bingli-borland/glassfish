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


package test;

import javax.annotation.security.RolesAllowed;
import javax.ejb.Stateless;

@Stateless
public class StatelessBean {

    @RolesAllowed("arole")
    public String hello() {
        return "Hello";
    }
}
