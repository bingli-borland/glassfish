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


package com.astra.enterprise.api.admin.config;

import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;

/**
 * ConfigExtension is an configuration extension that hooks itself under the
 * config configuration. This interface is just a tag interface that external
 * tools and third party software parts can subclass to be automatically stored
 * in the application server configuration file under the config element.
 *
 * @author Jerome Dochez
 */
@Configured
public interface ConfigExtension extends Container {
}
