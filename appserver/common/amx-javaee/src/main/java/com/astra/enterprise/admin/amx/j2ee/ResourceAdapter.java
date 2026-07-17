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


package com.astra.enterprise.admin.amx.j2ee;

import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;
import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;


/**
 */
@AMXMBeanMetadata(type=J2EETypes.RESOURCE_ADAPTER)
public interface ResourceAdapter extends J2EEManagedObject
{
    /** ObjectName 
    @ManagedAttribute
    public String getjcaResource();
    */
}
