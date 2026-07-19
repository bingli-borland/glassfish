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
import org.jvnet.hk2.config.ConfigBeanProxy;

/**
 * Base interface for all security provider implementation configuration.
 * 
 * Security plugin configuration objects extend SecurityProviderConfig interface
 * such that the configuration of the plugin can be associated with a specific
 * security service configuration.
 */
@Configured
public interface SecurityProviderConfig extends ConfigBeanProxy {
    /**
     * Gets the name of the security provider implementation.
     */
    @Attribute(required=true, key=true)
    public String getName();
    public void setName(String value) throws PropertyVetoException;
}
