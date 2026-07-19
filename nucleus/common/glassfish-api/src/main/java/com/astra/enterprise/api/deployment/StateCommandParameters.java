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


package com.astra.enterprise.api.deployment;

import com.astra.enterprise.api.Param;

/**
 * parameters passed to commands changing the state of a deployed application
 */
public class StateCommandParameters extends OpsParams {

    @Param(primary=true)
    public String component = null;

    @Param(optional=true)
    public String target;

    public String name() {
        return component;
    }

    public String libraries() {
        throw new IllegalStateException("We need to be able to get access to libraries when enabling/disabling");
    }
}
