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

import javax.xml.namespace.QName;

import com.sun.enterprise.deployment.WebServiceEndpoint;

/**
 * @author Alexey Stashok
 */
public class WSEndpointDescriptor {

    final private QName wsServiceName;
    final private String uri;
    final private String contextRoot;
    final private String urlPattern;
    final private boolean isEJB;
    final private WebServiceEndpoint wsServiceEndpoint;

    // Full address to endpoint
    final private String requestURL;

    public WSEndpointDescriptor(final WebServiceEndpoint wsServiceDescriptor, final String contextRoot,
            final String urlPattern, final String requestURL) {
        this.wsServiceName = wsServiceDescriptor.getServiceName();
        this.uri = wsServiceDescriptor.getEndpointAddressUri();
        this.isEJB = wsServiceDescriptor.implementedByEjbComponent();
        this.wsServiceEndpoint = wsServiceDescriptor;
        this.contextRoot = contextRoot;
        this.urlPattern = urlPattern;
        this.requestURL = requestURL;
    }

    public QName getWSServiceName() {
        return wsServiceName;
    }

    public String getURI() {
        return uri;
    }

    public String getContextRoot() {
        return contextRoot;
    }

    public String getRequestURL() {
        return requestURL;
    }

    public String getUrlPattern() {
        return urlPattern;
    }

    public WebServiceEndpoint getWSServiceEndpoint() {
        return wsServiceEndpoint;
    }

    public boolean isEJB() {
        return isEJB;
    }
}
