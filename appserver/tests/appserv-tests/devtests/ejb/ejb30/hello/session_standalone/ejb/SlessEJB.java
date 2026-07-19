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


package com.sun.s1asdev.ejb.ejb30.hello.session_standalone;

import javax.ejb.*;
import javax.annotation.Resource;

@Stateless
@Remote({Sless.class})
public class SlessEJB implements Sless
{
    @Resource TimerService timerSvc;

    private static boolean timeoutWasCalled = false;

    public String hello() {
        System.out.println("In SlessEJB:hello()");
        timerSvc.createTimer(1, "timer");
        return "hello";
    }

    public boolean timeoutCalled() {
        return timeoutWasCalled;
    }

    @Timeout 
    private void timeout(Timer t) {

        System.out.println("in SlessEJB:timeout");
        timeoutWasCalled = true;

    }
    
}
