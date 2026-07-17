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


package com.acme.ejb32.timer.getalltimers;

@javax.ejb.Remote
public interface StlesTimeout {

    public void createProgrammaticTimers();
    public void verify();
}
