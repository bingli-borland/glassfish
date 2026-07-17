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


package com.sun.appserv.connectors.internal.spi;


/**
 * Interface for RARs to implement to get notified about MCF create and destroy events.
 * <i>Custom api</i>
 * @author  Jagadish Ramu
 */
public interface MCFLifecycleListener {
    /**
     * mcf-created event
     */
    void mcfCreated();

    /**
     * mcf-destroyed event
     */
    void mcfDestroyed();
}
