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


package com.sun.enterprise.resource.listener;


import com.astra.enterprise.resourcebase.resources.api.PoolInfo;

/**
 * Pool Life cycle listener that can be implemented by listeners for getting
 * events on the pool's lifecycle like creation/destruction.
 * 
 * @author Jagadish Ramu
 */
public interface PoolLifeCycle {
    void poolCreated(PoolInfo poolInfo);
    void poolDestroyed(PoolInfo poolInfo);
}
