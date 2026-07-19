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


package com.astra.enterprise.flashlight.client;

/**
 * @author Mahesh Kannan
 */
public interface ProbeClientMethodHandle {

    public int getId();

    public boolean isEnabled();

    public void enable();

    public void disable();
    
}
