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


package com.astra.enterprise.connectors.config;

import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Attribute;

import javax.validation.constraints.NotNull;
import java.beans.PropertyVetoException;

@Configured
public interface GroupMap extends ConfigBeanProxy {

    /**
     * Gets the value of the EISGroup - a Group in the EIS security
     * domain that is being mapped to a Group in the application server's
     * security domain
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute(key=true)
    @NotNull
    public String getEisGroup();

    /**
     * Sets the value of the EISGroup - a Group in the EIS security
     * domain that is being mapped to a Group in the application server's
     * security domain
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setEisGroup(String value) throws PropertyVetoException;

    /**
     * Gets the value of the MappedGroup - a Group that is valid in
     * the application server's security domain
     * 
     * @return possible object is
     *         {@link String }
     */
    @Attribute
    @NotNull
    public String getMappedGroup();

    /**
     * Sets the value of the MappedGroup - a Group that is valid in
     * the application server's security domain
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setMappedGroup(String value) throws PropertyVetoException;

}
