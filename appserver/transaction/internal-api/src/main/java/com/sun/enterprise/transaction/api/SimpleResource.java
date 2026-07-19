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


package com.sun.enterprise.transaction.api;

/**
 * Represents a resource that can be queried for open status and can be closed
 * @author  Mitesh Meswani
 */

public interface SimpleResource {

    /**
     * Returns true if the resource is open
     */
    boolean isOpen();

    /**
     * Close the resource
     */
    void close();
}
