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

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.DuckTyped;
import org.jvnet.hk2.config.Element;

import javax.validation.constraints.NotNull;
import java.beans.PropertyVetoException;
import java.util.List;

/**
 * Base interface for all security service configurations.
 * 
 * Each security service configuration has a name, indication of the service
 * configuration being the default when multiple service configurations are
 * present and an optional list of the specific security provider plugins. 
 */
@Configured
public interface SecurityConfiguration extends ConfigBeanProxy {
    /**
     * Gets the name of the security service instance.
     */
    @Attribute(required=true, key=true)
    @NotNull
    public String getName();
    public void setName(String value) throws PropertyVetoException;

    /**
     * Determine if this is the default instance.
     */
    @Attribute(defaultValue = "false")
    boolean getDefault();
    void setDefault(boolean defaultValue) throws PropertyVetoException;

    /**
     * Gets the list of the security provider plugins used by the security service.
     */
    @Element("security-provider")
    List<SecurityProvider> getSecurityProviders();

    /**
     * Gets a named security provider.
     */
    @DuckTyped
    SecurityProvider getSecurityProviderByName(String name);

    class Duck {
        /**
         * Gets a named security provider.
         */
    	public static SecurityProvider getSecurityProviderByName(SecurityConfiguration securityServiceConfiguration, String name) {
            for (SecurityProvider config : securityServiceConfiguration.getSecurityProviders()) {
                if (config.getProviderName().equals(name)) {
                    return config;
                }
            }
            return null;
        }
    }
}
