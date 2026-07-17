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


package com.astra.enterprise.admin.amx.impl.j2ee;

import com.astra.enterprise.admin.amx.j2ee.RMI_IIOPResource;

import javax.management.ObjectName;

public final class RMI_IIOPResourceImpl
        extends J2EEResourceImplBase {
    public static final Class<RMI_IIOPResource> INTF = RMI_IIOPResource.class;

    public RMI_IIOPResourceImpl(
            final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }
}
