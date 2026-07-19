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


package com.astra.enterprise.loadbalancer.admin.cli.reader.impl;

import com.sun.enterprise.config.serverbeans.Application;
import com.sun.enterprise.config.serverbeans.ApplicationRef;
import com.sun.enterprise.deployment.WebServiceEndpoint;
import com.astra.enterprise.loadbalancer.admin.cli.reader.api.WebModuleReader;
import com.astra.enterprise.loadbalancer.admin.cli.reader.api.IdempotentUrlPatternReader;
import com.astra.enterprise.loadbalancer.admin.cli.transform.Visitor;
import com.astra.enterprise.loadbalancer.admin.cli.transform.WebModuleVisitor;


import com.astra.enterprise.loadbalancer.admin.cli.reader.api.LbReaderException;

/**
 * Provides web module information relavant to Load balancer tier.
 *
 * @author Kshitiz Saxena
 */
public class WebServiceEndpointReaderImpl implements WebModuleReader {

    public WebServiceEndpointReaderImpl(String name, ApplicationRef ref, Application application,
            WebServiceEndpoint bean) {
        _name = name;
        _application = application;
        _applicationRef = ref;
        _wsEndpoint = bean;
    }

    @Override
    public String getContextRoot() throws LbReaderException {
        String context = null;
        context = _wsEndpoint.getEndpointAddressUri();
        return context;
    }

    @Override
    public String getErrorUrl() throws LbReaderException {
        return null;
    }

    @Override
    public boolean getLbEnabled() throws LbReaderException {
        return Boolean.valueOf(_applicationRef.getLbEnabled()).booleanValue();
    }

    @Override
    public String getDisableTimeoutInMinutes() throws LbReaderException {
        return _applicationRef.getDisableTimeoutInMinutes();
    }

    @Override
    public IdempotentUrlPatternReader[] getIdempotentUrlPattern()
            throws LbReaderException {
        return null;
    }

    @Override
    public void accept(Visitor v) throws Exception {
		if (v instanceof WebModuleVisitor) {
			WebModuleVisitor wv = (WebModuleVisitor) v;
			wv.visit(this);
		}
    }
    // ---- VARIABLE(S) - PRIVATE -----------------------------
    private String _name = null;
    private ApplicationRef _applicationRef = null;
    private Application _application = null;
    private WebServiceEndpoint _wsEndpoint = null;
}
