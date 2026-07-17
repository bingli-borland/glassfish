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
@AMXMBeanMetadata(type=J2EETypes.JCA_RESOURCE, singleton=true)
public interface JCAResource extends J2EEResource
{
    /** ObjectName   */
    @ManagedAttribute
    public String getjcaConnectionFactory();
   
}
