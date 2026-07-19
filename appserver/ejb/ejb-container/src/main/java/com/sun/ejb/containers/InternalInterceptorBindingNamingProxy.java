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


package com.sun.ejb.containers;

import com.astra.enterprise.api.naming.NamespacePrefixes;
import com.astra.enterprise.api.naming.NamedNamingObjectProxy;
import org.glassfish.hk2.api.ServiceLocator;

import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;

import javax.naming.NamingException;

/**
 * Provides access to internal product-specific spi object for binding
 * system-level interceptors (e.g from JAX-RS)
 *
 * @author Ken Saks
 */
@Service
@NamespacePrefixes(InternalInterceptorBindingNamingProxy.INTERCEPTOR_BINDING)
public class InternalInterceptorBindingNamingProxy
        implements NamedNamingObjectProxy {

    @Inject
    private ServiceLocator services;

    static final String INTERCEPTOR_BINDING
            = "java:com.astra.enterprise.ejb.container.interceptor_binding_spi";

    public Object handle(String name) throws NamingException {

        Object returnValue = null;

        if (INTERCEPTOR_BINDING.equals(name)) {
            returnValue = new InternalInterceptorBindingImpl(services);
        }

        return returnValue;
    }

}
