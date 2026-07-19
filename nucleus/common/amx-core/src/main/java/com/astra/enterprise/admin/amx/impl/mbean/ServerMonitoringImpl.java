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


package com.astra.enterprise.admin.amx.impl.mbean;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.monitoring.ServerMon;

public class ServerMonitoringImpl extends AMXImplBase // implements ServerMonitoringImpl
{

    public ServerMonitoringImpl(final ObjectName parent) {
        super(parent, ServerMon.class);
    }
}







































