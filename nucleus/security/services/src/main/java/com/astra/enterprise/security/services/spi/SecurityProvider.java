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


package com.astra.enterprise.security.services.spi;

/**
 * Base interface used by all security providers
 */
public interface SecurityProvider {
    /**
     * Initialize the security provider instance with the specific security provider configuration.
     */
    public void initialize(com.astra.enterprise.security.services.config.SecurityProvider providerConfig);
}
