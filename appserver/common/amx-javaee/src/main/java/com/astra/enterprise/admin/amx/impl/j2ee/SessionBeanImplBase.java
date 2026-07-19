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

import com.astra.enterprise.admin.amx.j2ee.SessionBean;

import javax.management.ObjectName;

public final class SessionBeanImplBase
        extends EJBImplBase {

    public SessionBeanImplBase(
            final ObjectName parentObjectName,
            final Metadata meta,
            final Class<? extends SessionBean> intf) {
        super(parentObjectName, meta, intf);
    }
}
