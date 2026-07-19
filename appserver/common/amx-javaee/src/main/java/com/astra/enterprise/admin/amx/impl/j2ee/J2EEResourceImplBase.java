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


package com.astra.enterprise.admin.amx.impl.j2ee;

import com.astra.enterprise.admin.amx.j2ee.J2EEResource;

import javax.management.ObjectName;

public class J2EEResourceImplBase
        extends J2EEManagedObjectImplBase {

    public J2EEResourceImplBase(
            final ObjectName parentObjectName,
            final Metadata meta,
            final Class<? extends J2EEResource> intf) {
        super(parentObjectName, meta, intf);
    }

    public ObjectName getCorrespondingRef()
    {
        return metadata().getCorrespondingRef();
    }
}
