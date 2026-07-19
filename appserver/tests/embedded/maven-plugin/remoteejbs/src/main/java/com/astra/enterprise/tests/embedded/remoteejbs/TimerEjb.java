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


package com.astra.enterprise.tests.embedded.remoteejbs;

import javax.ejb.*;
import javax.naming.InitialContext;

@Stateless
public class TimerEjb implements TimerRemote {

    private static volatile boolean timeoutWasCalled = false;
    private static volatile boolean autotimeoutWasCalled = false;

    public void createTimer() throws Exception {
        System.err.println("In SimpleEjb:createTimer()");
        TimerService timerSvc = (TimerService) new InitialContext().lookup(
                "java:comp/TimerService");
        Timer t = timerSvc.createTimer(2, "timer01");
    }

    public boolean verifyTimer() {
        return timeoutWasCalled && autotimeoutWasCalled;
    }

    @Timeout
    private void timeout(Timer t) {
        System.err.println("in SimpleEjb: timeout " + t.getInfo());
        timeoutWasCalled = true;
    }

    @Schedule(second = "*", minute = "*", hour = "*")
    public void autotest() {
        if (!autotimeoutWasCalled) {
            System.err.println("AUTO-TIMEOUT called!!!");
        }
        autotimeoutWasCalled = true;
    }

}
