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


package com.sun.s1asdev.deployment.noappxml.ejb;

import com.sun.s1asdev.deployment.noappxml.util.Util;
import javax.ejb.Stateful;
import javax.ejb.Remote;

@Stateful
@Remote({Sful.class})
public class SfulEJB implements Sful
{
    public String hello() {
        Util.log("In SfulEJB:hello()");
        return "hello";
    }
}
