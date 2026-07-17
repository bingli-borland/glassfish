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


package com.astra.enterprise.resourcebase.resources.listener;


import org.jvnet.hk2.annotations.Contract;


@Contract

public interface ResourceManagerLifecycleListener {
    public enum EVENT {STARTUP, SHUTDOWN}

    void resourceManagerLifecycleEvent(EVENT event);
}
