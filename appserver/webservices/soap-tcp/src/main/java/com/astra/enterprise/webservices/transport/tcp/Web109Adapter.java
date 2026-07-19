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


package com.astra.enterprise.webservices.transport.tcp;

import com.sun.xml.ws.api.server.WSEndpoint;
import com.astra.enterprise.api.invocation.ComponentInvocation;
import com.astra.enterprise.api.invocation.InvocationManager;

/**
 * Non EJB SOAP/TCP WebService Adapter for GFv3
 *
 * @author Alexey Stashok
 */
public class Web109Adapter extends TCP109Adapter {
    private final ComponentInvocation invocation;
    
    public Web109Adapter(String name, String urlPattern, WSEndpoint endpoint,
            ServletFakeArtifactSet servletFakeArtifactSet,
            ComponentInvocation invocation) {
        super(name, urlPattern, endpoint, servletFakeArtifactSet, false);
        this.invocation = invocation;
    }

    @Override
    protected void beforeHandle() {
        final InvocationManager invocationMgr = V3Module.getInvocationManager();
        invocationMgr.preInvoke(invocation);
    }

    @Override
    protected void postHandle() {
        final InvocationManager invocationMgr = V3Module.getInvocationManager();
        invocationMgr.postInvoke(invocation);
    }

}
