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

import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;


/**
 */
@AMXMBeanMetadata(type=J2EETypes.URL_RESOURCE, leaf=true)
public interface URLResource extends J2EEResource
{
	public final static String	J2EE_TYPE	= J2EETypes.URL_RESOURCE;



}
