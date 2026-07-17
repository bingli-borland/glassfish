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


package com.oracle.javaee7.samples.batch.simple.batchlet;

import javax.ejb.Remote;

@Remote
public interface Sless {

    public long submitJob();

    public boolean wasEjbCreateCalled();

    public String getJobExitStatus(long executionId);

}

