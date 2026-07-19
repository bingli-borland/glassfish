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
import com.astra.enterprise.admin.amx.base.ServerRuntime;
import com.astra.enterprise.admin.amx.impl.mbean.AMXImplBase;

/**
 * Parent for all runtime-related MBeans for a particular server
 * @author llc
 */
public class ServerRuntimeImpl extends AMXImplBase // implements ServerRuntime
{
    public ServerRuntimeImpl(final ObjectName parent) {
        super(parent, ServerRuntime.class);
    }
}







































