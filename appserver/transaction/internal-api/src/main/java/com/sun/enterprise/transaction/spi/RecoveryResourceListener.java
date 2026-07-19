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


package com.sun.enterprise.transaction.spi;

import javax.transaction.xa.XAResource;

/**
 * Interface implemented by the consumers of recoveryResource
 * registry and recoveryresourcelistener.
 *
 * @author Binod PG
 * @since 9.1
 */
public interface RecoveryResourceListener  {

    /**
     * Return the XAResource objects for recovery processing.
     */
    XAResource[] getXAResources();

    /**
     * Indicate to the listener that recovery started.
     */
    void recoveryStarted();

    /**
     * Indicate to the listener that recovery is over.
     */
    void recoveryCompleted();
}
