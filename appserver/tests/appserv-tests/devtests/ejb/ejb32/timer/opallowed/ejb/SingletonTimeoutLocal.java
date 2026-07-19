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


package com.acme.ejb32.timer.opallowed;

import javax.ejb.Local;
import javax.ejb.Timer;
import javax.ejb.TimerHandle;

@Local
public interface SingletonTimeoutLocal {
    public Timer createLocalTimer(String info);
}
