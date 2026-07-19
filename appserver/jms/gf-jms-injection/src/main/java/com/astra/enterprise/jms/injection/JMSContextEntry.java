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


package com.astra.enterprise.jms.injection;

import java.io.Serializable;
import javax.jms.JMSContext;
import com.astra.enterprise.api.invocation.ComponentInvocation;

public class JMSContextEntry implements Serializable {
    private final String injectionPointId;
    private final JMSContext ctx;
    private final transient ComponentInvocation inv;

    public JMSContextEntry(String ipId, JMSContext context, ComponentInvocation inv) {
        injectionPointId = ipId;
        ctx = context;
        this.inv = inv;
    }

    public String getInjectionPointId() {
        return injectionPointId;
    }

    public JMSContext getCtx() {
        return ctx;
    }

    public ComponentInvocation getComponentInvocation() {
        return inv;
    }
}
