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


package com.sun.s1asdev.ejb.ejb30.hello.session;

import javax.ejb.Stateless;

@Stateless
public class SlessEJB implements Sless
{

    @javax.annotation.Resource javax.ejb.TimerService ts;

    public String hello() {
        System.out.println("In SlessEJB:hello()");
        return "hello";
    }

}
