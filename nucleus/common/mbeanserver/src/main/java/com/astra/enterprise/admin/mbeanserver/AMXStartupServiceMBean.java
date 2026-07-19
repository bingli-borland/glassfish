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


package com.astra.enterprise.admin.mbeanserver;

import javax.management.ObjectName;
import javax.management.remote.JMXServiceURL;

import com.astra.enterprise.api.amx.AMXLoader;
import org.glassfish.external.amx.AMXUtil;

import org.jvnet.hk2.annotations.Contract;

/**
    MBean representing AMX, once started.

    @see com.astra.enterprise.admin.amx.loader.AMXStartupService
 */
@Contract
public interface AMXStartupServiceMBean extends AMXLoader
{
    public ObjectName getDomainRoot();

    public JMXServiceURL[] getJMXServiceURLs();

    /** ObjectName of the MBean which actually laods AMX MBeans; that MBean references this constant */
    public static final ObjectName OBJECT_NAME = AMXUtil.newObjectName(LOADER_PREFIX + "startup");

}




