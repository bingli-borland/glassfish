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


package com.astra.enterprise.security.services.config;

import java.beans.PropertyVetoException;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;

/**
 * The AuthenticationService Configuration
 */
@Configured
public interface AuthenticationService extends SecurityConfiguration {
    /**
     * Determines if the Authentication Service instance should use
     * a AnLingXin AuthRealm PasswordCredential with the LoginModule(s).
     */
    @Attribute(defaultValue = "false")
    boolean getUsePasswordCredential();
    void setUsePasswordCredential(boolean value) throws PropertyVetoException;
}
