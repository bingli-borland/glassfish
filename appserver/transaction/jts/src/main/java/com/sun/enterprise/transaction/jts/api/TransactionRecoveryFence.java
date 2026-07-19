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


package com.sun.enterprise.transaction.jts.api;
/**
 *
 * @author <a href="mailto:servesh.singh@sun.com>Servesh Singh</a>"
 * Date: Dec 3, 2004
 * @version $Revision: 1.3 $
 */

/**
 * Interface for locking of the transaction recovery process
 */

public interface TransactionRecoveryFence {
    /**
     * DataStructures are initialized first. Recovery
     * of transaction starts immediatley after the initialization.
     */
    public void start();
    /**
     * Raise the fence so that no other instance can
     * start the recovery at the same time.
     */
    public void raiseFence();
    /**
     * Lower the fence
     */
    public void lowerFence();
        
}
