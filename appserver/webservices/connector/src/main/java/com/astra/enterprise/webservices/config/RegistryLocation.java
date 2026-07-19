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


package com.astra.enterprise.webservices.config;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.ConfigBeanProxy;
import static com.astra.enterprise.config.support.Constants.NAME_REGEX;

import java.beans.PropertyVetoException;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

/**
 * Specifies the registry where web service end point artifacts are published.
 */

/* @XmlType(name = "") */

@Configured
public interface RegistryLocation extends ConfigBeanProxy {

    /**
     * Gets the value of the connectorResourceJndiName property.
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute(key=true)
    @NotNull
    @Pattern(regexp=NAME_REGEX)
    public String getConnectorResourceJndiName();

    /**
     * Sets the value of the connectorResourceJndiName property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setConnectorResourceJndiName(String value) throws PropertyVetoException;

}
