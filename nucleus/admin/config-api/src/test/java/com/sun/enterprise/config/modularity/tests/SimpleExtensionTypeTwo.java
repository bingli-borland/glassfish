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


package com.sun.enterprise.config.modularity.tests;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.types.PropertyBag;

import javax.validation.constraints.NotNull;
import java.beans.PropertyVetoException;

/**
 * @author Masoud Kalali
 */

@Configured
public interface SimpleExtensionTypeTwo extends SimpleConfigExtensionExtensionPoint, PropertyBag {

    @Attribute(defaultValue = "attribute.two")
    String getAttributeTwo();

    void setAttributeTwo(String value) throws PropertyVetoException;

    @Attribute(key = true, required = true, defaultValue = "SimpleExtensionTypeTwo")
    @NotNull
    String getName();

    void setName(String value) throws PropertyVetoException;

}
