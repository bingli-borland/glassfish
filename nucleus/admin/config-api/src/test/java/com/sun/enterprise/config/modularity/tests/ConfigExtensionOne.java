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
import org.jvnet.hk2.config.types.PropertyBag;

import java.beans.PropertyVetoException;

/**
 * @author Masoud Kalali
 */
@Configured()
public interface ConfigExtensionOne extends ConfigExtension, PropertyBag {

    @Attribute(defaultValue = "some.value")
    String getCustomToken();
    void setCustomToken(String value) throws PropertyVetoException;

}
