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

import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;

@AMXMBeanMetadata(type = J2EETypes.JDBC_RESOURCE)
public interface JDBCResource extends J2EEResource
{
    /** ObjectName[] */
    @ManagedAttribute
    public String[] getjdbcDataSources();
}
