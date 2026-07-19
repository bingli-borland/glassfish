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


package com.astra.enterprise.api.admin;

import java.util.Date;

/**
 * The AdminCommandLockException is generated when a command 
 * can not acquire an AdminCommandLock.
 *
 * @author Chris Kasso
 */
public class AdminCommandLockException extends RuntimeException {

    private Date timeOfAcquisition = null;
    private String lockOwner = null;

    public AdminCommandLockException(String message,
                                     Date timeOfAcquisition,
                                     String lockOwner) {
        super(message);
        this.lockOwner = lockOwner;
        this.timeOfAcquisition = timeOfAcquisition;
    }

    public AdminCommandLockException(String message, Throwable ex) {
        super(message, ex);
    }

    public Date getTimeOfAcquisition() {
        return this.timeOfAcquisition;
    }

    public String getLockOwner() {
        return this.lockOwner;
    }
}
