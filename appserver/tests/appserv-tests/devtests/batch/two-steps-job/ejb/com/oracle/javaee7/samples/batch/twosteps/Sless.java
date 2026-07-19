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


package com.oracle.javaee7.samples.batch.twosteps;

import javax.ejb.Remote;

@Remote
public interface Sless {

    public long submitJob();

    public String getJobExitStatus(long executionId);

    public boolean wasEjbCreateCalled();

}

