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
import com.astra.enterprise.webservices.AdapterInvocationInfo;
import com.astra.enterprise.webservices.EjbRuntimeEndpointInfo;

/**
 * EJB SOAP/TCP WebService Adapter for GFv3
 *
 * @author Alexey Stashok
 */
public final class Ejb109Adapter extends TCP109Adapter {
    private final EjbRuntimeEndpointInfo ejbRuntimeEndpointInfo;
    private final AdapterInvocationInfo adapterInfo;

    public Ejb109Adapter(String name, String urlPattern, WSEndpoint endpoint,
            ServletFakeArtifactSet servletFakeArtifactSet,
            EjbRuntimeEndpointInfo ejbRuntimeEndpointInfo,
            AdapterInvocationInfo adapterInfo) {
        super(name, urlPattern, endpoint, servletFakeArtifactSet, true);
        this.ejbRuntimeEndpointInfo = ejbRuntimeEndpointInfo;
        this.adapterInfo = adapterInfo;
    }

    @Override
    protected void beforeHandle() {
    }

    @Override
    protected void postHandle() {
        ejbRuntimeEndpointInfo.releaseImplementor(adapterInfo.getInv());
    }


}
