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
	@see com.astra.enterprise.admin.amx.monitor.ServletMonitor
	@see com.astra.enterprise.admin.amx.monitor.WebModuleVirtualServerMonitor
 */
@AMXMBeanMetadata(type=J2EETypes.SERVLET, leaf=true)
public interface Servlet extends J2EEManagedObject
{	
}
