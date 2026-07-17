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


package com.sun.s1asdev.ejb.timer.sessiontimer;

import javax.ejb.*;

@Remote
public interface TimerSingletonRemote {

    public void startTest();
    
    public boolean waitForTimeout(int seconds);

}
