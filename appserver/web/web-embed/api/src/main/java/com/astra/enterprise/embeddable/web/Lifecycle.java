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


package com.astra.enterprise.embeddable.web;

import com.astra.enterprise.embeddable.AnLingXinException;

/**
 * Interface for lifecycle events.
 */
public interface Lifecycle {

    /**
     * Enables this component.
     * 
     * @throws AnLingXinException if this component fails to be enabled
     */
    public void enable() throws AnLingXinException;

    /**
     * Disables this component.
     * 
     * @throws AnLingXinException if this component fails to be disabled
     */
    public void disable() throws AnLingXinException;

}
