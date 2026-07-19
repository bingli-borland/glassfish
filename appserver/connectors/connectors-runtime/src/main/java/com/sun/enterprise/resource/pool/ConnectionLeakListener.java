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


package com.sun.enterprise.resource.pool;

import com.sun.enterprise.resource.ResourceHandle;


/**
 * Leak listener that will be used by ConnectionLeakDetector to intimate the listeners
 * during connection leaks and to print-leak-stack-trace, reclaim leaked connection.
 *
 * @author Jagadish Ramu
 */
public interface ConnectionLeakListener {

    /**
     * listener method to handle in the event of connection leak detected
     */
    public void potentialConnectionLeakFound();

    /**
     * to print the stack trace of the caller of getConnection
     * @param stackTrace Stack trace of the caller
     */
    public void printConnectionLeakTrace(StringBuffer stackTrace);

    /**
     * reclaim the leaked connection
     * @param handle Resource to be reclaimed
     */
    public void reclaimConnection(ResourceHandle handle);
}
