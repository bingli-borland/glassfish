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


package com.sun.enterprise.v3.server;


import org.jvnet.hk2.annotations.Contract;


/**
 * Interface for service to take care of vm related tasks.
 *
 * @author Tom Beerbower
 */
@Contract
public interface SystemTasks {

    /**
     * Write the process ID to a file.
     */
    public void writePidFile();
}
