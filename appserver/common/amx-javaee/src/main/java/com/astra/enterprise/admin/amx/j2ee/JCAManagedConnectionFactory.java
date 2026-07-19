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


@AMXMBeanMetadata(type=J2EETypes.JCA_MANAGED_CONNECTION_FACTORY, leaf=true, singleton=true)
public interface JCAManagedConnectionFactory extends J2EEManagedObject
{

}
