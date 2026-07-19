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

import com.astra.enterprise.admin.amx.j2ee.Servlet;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.j2ee.J2EEManagedObject;

public final class ServletImpl
        extends J2EEManagedObjectImplBase //  implements Servlet
{
    public static final Class<Servlet> INTF = Servlet.class;

    public ServletImpl(final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }
}





