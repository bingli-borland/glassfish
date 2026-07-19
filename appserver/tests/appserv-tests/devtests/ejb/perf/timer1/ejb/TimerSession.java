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


package com.sun.s1asdev.ejb.perf.timer1;

import javax.ejb.*;

@Remote
public interface TimerSession {

    public void createTimer(int intervalInMillis, int numTimeouts);
    
}

