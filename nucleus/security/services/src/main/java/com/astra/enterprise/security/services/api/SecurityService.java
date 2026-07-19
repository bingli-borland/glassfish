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


package com.astra.enterprise.security.services.api;

import com.astra.enterprise.security.services.config.SecurityConfiguration;

/**
 * Base interface used by all security services.
 */
public interface SecurityService {
    /**
     * Initialize the security service instance with the specific security service configuration.
     */
    public void initialize(SecurityConfiguration securityServiceConfiguration);
}
