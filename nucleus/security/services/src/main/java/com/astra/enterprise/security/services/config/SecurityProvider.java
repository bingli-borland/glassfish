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

import java.util.List;

import java.beans.PropertyVetoException;
import javax.validation.constraints.NotNull;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Element;

/**
 * The configuration that is used by a security service to identify the
 * set of security providers which are created and consumed by the service. 
 */
@Configured
public interface SecurityProvider extends ConfigBeanProxy {
    /**
     * Gets the name of the security provider.
     * The name represents the qualifier @Named given to the security provider. 
     */
    @Attribute
    @NotNull
    public String getName();
    public void setName(String value) throws PropertyVetoException;

    /**
     * Gets the type of the security provider.
     * The type represents a String used by the security service for the security provider interface.
     */
    @Attribute(required=true)
    @NotNull
    String getType();
    void setType(String type) throws PropertyVetoException;

    /**
     * Gets the name of the security provider configuration instance.
     * The provider name is used to reference specific provider configuration objects.
     */
    @Attribute(required=true, key=true)
    @NotNull
    String getProviderName();
    void setProviderName(String name) throws PropertyVetoException;

    /**
     * Gets configuration object specific to the security provider implementation.
     * Security provider configuration must extend the SecurityProviderConfig interface.
     */
    @Element("*")
    List<SecurityProviderConfig> getSecurityProviderConfig();
}
