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


package com.astra.enterprise.webservices;

import com.sun.xml.ws.api.server.Container;
import com.sun.xml.ws.api.server.ContainerResolver;

import com.sun.enterprise.deployment.ServiceReferenceDescriptor;

/**
 * App Server container resolver for registering client side
 * security pipe
 * @author Bhakti Mehta
 */
public class WSContainerResolver extends ContainerResolver {
   
     
    private static final ThreadLocal<ServiceReferenceDescriptor> refs;

    static {
        refs = new ThreadLocal<ServiceReferenceDescriptor>();
        WSContainerResolver resolver = new WSContainerResolver();
        ContainerResolver.setInstance(resolver);
    }
    
    private  WSContainerResolver() {
    }

    
    public static void set(ServiceReferenceDescriptor ref) {
        refs.set(ref);
    }
    
    public static void unset() {
        refs.set(null);
    }
      
    
    @Override
    public Container getContainer() {
        ServiceReferenceDescriptor svcRef = refs.get();
        
        if (svcRef != null) {
            return new WSClientContainer(svcRef);
        } else {
            return Container.NONE;
        }
    }
}
