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


package com.sun.enterprise.server.logging;

import java.io.File;

import org.jvnet.hk2.annotations.Contract;

/**
 * @author sandeep.shrivastava
 * 
 * Interface to provide the runtime data in effect for the server logging.
 * 
 */
@Contract
public interface LoggingRuntime {

    /**
     * Gets the current log file for the server.
     * @return
     */
    public File getCurrentLogFile();
    
}
