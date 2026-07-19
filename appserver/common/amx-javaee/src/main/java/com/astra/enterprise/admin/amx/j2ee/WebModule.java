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


package com.astra.enterprise.admin.amx.j2ee;

import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;
import com.astra.enterprise.admin.amx.annotation.ManagedOperation;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;

/**
A J2EE WebModule. Extends the J2EE management model with
additional product-specific Attributes and operations.
<br>
The monitoring peer as returned from getMonitoringPeer() is
{@link com.astra.enterprise.admin.amx.monitor.WebModuleVirtualServerMonitor}
 */

@AMXMBeanMetadata(type = J2EETypes.WEB_MODULE, leaf = true)
public interface WebModule extends J2EEModule
{
    /**
    Note that the Attribute name is case-sensitive
    "servlets" as defined by JSR 77.
     */
    @ManagedAttribute
    public String[] getservlets();

    @ManagedOperation
    public void reload();
}
