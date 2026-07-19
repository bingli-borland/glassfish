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

import com.sun.enterprise.config.modularity.annotation.HasNoDefaultConfiguration;
import com.astra.enterprise.api.admin.config.ConfigExtension;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.ConfiguredBy;

/**
 * @author Masoud Kalali
 */
@Configured
@HasNoDefaultConfiguration
public interface ConfigExtensionThree extends ConfigExtension{

    @Attribute(defaultValue = "config.extension.three.attribute.value")
    String getAttributeThree();
    void setAttributeThree(String value);
}
