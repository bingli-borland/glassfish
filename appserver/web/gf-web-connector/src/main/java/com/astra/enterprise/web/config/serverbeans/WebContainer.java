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


package com.astra.enterprise.web.config.serverbeans;

import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.types.Property;
import org.jvnet.hk2.config.types.PropertyBag;

import java.beans.PropertyVetoException;
import java.util.List;

import com.astra.enterprise.config.support.datatypes.PositiveInteger;

import com.astra.enterprise.api.admin.config.ConfigExtension;
import com.astra.enterprise.api.admin.config.PropertiesDesc;
import com.astra.enterprise.api.admin.config.PropertyDesc;

import javax.validation.constraints.NotNull;


@Configured
public interface WebContainer extends ConfigBeanProxy, PropertyBag, ConfigExtension {

    /**
     * Gets the value of the sessionConfig property.
     *
     * @return possible object is
     *         {@link SessionConfig }
     */
    @Element
    @NotNull
    SessionConfig getSessionConfig();

    /**
     * Sets the value of the sessionConfig property.
     *
     * @param value allowed object is
     *              {@link SessionConfig }
     */
    void setSessionConfig(SessionConfig value) throws PropertyVetoException;

    @Attribute(defaultValue = "false")
    String getJspCachingEnabled();

    void setJspCachingEnabled(String value) throws PropertyVetoException;

    /**
        Properties.
     */
@PropertiesDesc(
    props={
        @PropertyDesc(name="dispatcher-max-depth", defaultValue="20", dataType=PositiveInteger.class,
            description="Prevents recursive include or forward statements from creating an infinite loop by setting a maximum " +
                "nested dispatch level. If this level is exceeded, the following message is written to the server log: " +
                "Exceeded maximum depth for nested request dispatches")
    }
    )
    @Element
    List<Property> getProperty();
}
