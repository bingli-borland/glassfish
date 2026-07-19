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


package com.sun.s1asdev.ejb31.timer.reschedule_after_failures;

@javax.ejb.Remote
public interface Stles {

    public void createTimers() throws Exception;

    public void verifyTimers() throws Exception;
}
