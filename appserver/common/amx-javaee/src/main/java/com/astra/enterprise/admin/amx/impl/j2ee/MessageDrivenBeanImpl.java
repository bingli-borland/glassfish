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

import com.astra.enterprise.admin.amx.j2ee.MessageDrivenBean;

import javax.management.ObjectName;

public final class MessageDrivenBeanImpl extends EJBImplBase {
    public static final Class<MessageDrivenBean> INTF = MessageDrivenBean.class;

    public MessageDrivenBeanImpl(
            final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }
}
