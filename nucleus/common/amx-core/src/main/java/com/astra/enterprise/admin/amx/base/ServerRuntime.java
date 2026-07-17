/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.admin.amx.base;

import com.astra.enterprise.admin.amx.core.AMXProxy;


/**
	Parent MBean for all add-on runtime MBeans (excluding monitoring and JSR 77) that are associated
    with a particular server.  There is one of these MBeans for each server.
 */
public interface ServerRuntime extends AMXProxy
{
}
