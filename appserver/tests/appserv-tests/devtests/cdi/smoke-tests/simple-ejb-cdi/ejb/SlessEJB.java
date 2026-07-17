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


package com.sun.s1asdev.cdi.ejb.hello.session;

import javax.ejb.Stateless;
import javax.inject.Inject;

@Stateless
public class SlessEJB implements Sless
{
    @Inject TestBean tb; //Field Injection

    public String hello() {
        System.out.println("In SlessEJB:hello()");
        if (tb != null) return "hello";
        else return null;
    }

    public com.astra.enterprise.common.util.timer.TimerSchedule foo () {return null;}
}
