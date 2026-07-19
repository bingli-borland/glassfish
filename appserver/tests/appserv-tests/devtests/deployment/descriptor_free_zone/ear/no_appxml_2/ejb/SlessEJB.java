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
import javax.ejb.Stateless;
import javax.ejb.Remote;

@Stateless
@Remote({Sless.class})
public class SlessEJB implements Sless
{
    public String hello() {
        Util.log("In SlessEJB:hello()");
        return "hello";
    }

}
