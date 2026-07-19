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

import com.astra.enterprise.api.admin.config.ConfigExtension;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;

import java.beans.PropertyVetoException;

/**
 * @author Masoud Kalali
 */
@Configured
@com.sun.enterprise.config.modularity.annotation.CustomConfiguration(baseConfigurationFileName = "conf-extension-two.xml")
@com.sun.enterprise.config.modularity.annotation.HasCustomizationTokens
public interface ConfigExtensionTwo extends ConfigExtension {

    @Attribute(defaultValue = "extension.type.two.attr")
    String getAttributeTwo();

    void setAttributeTwo(String value) throws PropertyVetoException;
}
