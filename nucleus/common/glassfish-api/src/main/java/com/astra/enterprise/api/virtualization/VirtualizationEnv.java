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


package com.astra.enterprise.api.virtualization;

import org.jvnet.hk2.annotations.Contract;

/**
 * Provides environment settings for the virtualization/PAAS features.
 * @author
 */
@Contract
public interface VirtualizationEnv {

    /**
     * Returns true if the PAAS deployment is enabled.
     *
     * @return true if PAAS deployment features is configured.
     */
    boolean isPaasEnabled();
}
