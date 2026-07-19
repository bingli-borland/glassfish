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


package com.astra.enterprise.api.monitoring;

import org.jvnet.hk2.annotations.Contract;

/**
 * A TelemetryProvider provides monitoring data using the flashlight
 * framework.
 *
 * @author Jerome Dochez
 */
@Contract
public interface TelemetryProvider {

    /**
     * The requested monitoring level has changed.
     * @param newLevel the new monitoring level
     */
    public void onLevelChange(String newLevel);

}
