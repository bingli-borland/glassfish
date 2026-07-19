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
import com.astra.enterprise.api.admin.config.Named;
import org.jvnet.hk2.config.ConfigExtensionMethod;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.Element;

import java.util.List;

/**
 * @author Masoud Kalali
 */
@Configured
public interface SimpleConfigExtension extends ConfigExtension, Named {

    @Element("*")
    List<SimpleConfigExtensionExtensionPoint> getExtensions();

    @ConfigExtensionMethod
    <T extends  SimpleConfigExtensionExtensionPoint> T getExtensionByType(Class extensionType);
}
