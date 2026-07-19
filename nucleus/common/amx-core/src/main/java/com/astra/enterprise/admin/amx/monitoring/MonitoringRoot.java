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


package com.astra.enterprise.admin.amx.monitoring;

import java.util.Map;
import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;
import com.astra.enterprise.admin.amx.base.Singleton;
import com.astra.enterprise.admin.amx.core.AMXProxy;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;


/**
	Top-level interface for accessing all MonitoringRoot information.
    <p>
    Call {@link AMXProxy#childrenMap} to get the ServerMon children.
 */
@AMXMBeanMetadata(type="mon", singleton=true, globalSingleton=true)
public interface MonitoringRoot extends AMXProxy, Singleton
{
    @ManagedAttribute
    public Map<String,ServerMon> getServerMon();
}
