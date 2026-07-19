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


package com.astra.enterprise.iiop.api;

import com.astra.enterprise.api.naming.NamespacePrefixes;
import com.astra.enterprise.api.naming.NamedNamingObjectProxy;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Inject;

import javax.ejb.spi.HandleDelegate;

import javax.inject.Provider;
import javax.naming.NamingException;

/**
 * Proxy for java:comp/ORB lookups
 *
 *
 * @author Ken Saks
 */
@Service
@NamespacePrefixes(HandleDelegateNamingProxy.HANDLE_DELEGATE)
public class HandleDelegateNamingProxy implements NamedNamingObjectProxy {

    static final String HANDLE_DELEGATE
            = "java:comp/HandleDelegate";

    @Inject
    private Provider<HandleDelegateFacade> handleDelegateFacadeProvider;

    private volatile HandleDelegateFacade facade;

    public Object handle(String name) throws NamingException {

        HandleDelegate delegate = null;

        if (HANDLE_DELEGATE.equals(name)) {
            try {
                if (facade == null) {
                    HandleDelegateFacade hd = handleDelegateFacadeProvider.get();
                    facade = hd;
                }
                delegate = facade.getHandleDelegate();

            } catch(Throwable t) {
                NamingException ne = new NamingException
                        ("Error resolving java:comp/HandleDelegate lookup");
                ne.initCause(t);
                throw ne;
            }
        }

        return delegate;
    }


}
