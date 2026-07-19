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

import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;

@AMXMBeanMetadata(type=J2EETypes.RESOURCE_ADAPTER_MODULE)
public interface ResourceAdapterModule extends J2EEModule
{
	/**
		@return the ObjectNames of the resourceAdapters, as Strings
	 */
 	@ManagedAttribute
	public String[]	getresourceAdapters();

}
