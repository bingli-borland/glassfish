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


package com.sun.enterprise.config.serverbeans;

import com.astra.enterprise.api.admin.config.Named;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;

/**
 * Super interface for any extension element to the {@link Cluster} configuration
 * @author Jerome Dochez
 */
@Configured
public interface ClusterExtension extends Named, ConfigBeanProxy {
}
