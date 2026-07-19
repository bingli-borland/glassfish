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

import com.astra.enterprise.admin.amx.j2ee.JCAManagedConnectionFactory;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.j2ee.J2EEManagedObject;

public final class JCAManagedConnectionFactoryImpl
        extends J2EEManagedObjectImplBase {
    public static final Class<? extends J2EEManagedObject> INTF = JCAManagedConnectionFactory.class;

    public JCAManagedConnectionFactoryImpl(final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }
}
