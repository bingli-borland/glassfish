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

import com.astra.enterprise.admin.amx.j2ee.StatefulSessionBean;

import javax.management.ObjectName;

public final class StatefulSessionBeanImpl
        extends EJBImplBase {
    public static final Class<StatefulSessionBean> INTF = StatefulSessionBean.class;

    public StatefulSessionBeanImpl(
            final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }
}
