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


package com.astra.enterprise.embeddable.web;

import com.astra.enterprise.embeddable.GlassFishException;

/**
 * Interface for lifecycle events.
 */
public interface Lifecycle {

    /**
     * Enables this component.
     * 
     * @throws GlassFishException if this component fails to be enabled
     */
    public void enable() throws GlassFishException;

    /**
     * Disables this component.
     * 
     * @throws GlassFishException if this component fails to be disabled
     */
    public void disable() throws GlassFishException;

}
