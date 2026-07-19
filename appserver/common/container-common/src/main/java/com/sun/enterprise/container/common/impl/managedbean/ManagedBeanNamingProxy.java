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


package com.sun.enterprise.container.common.impl.managedbean;

import org.glassfish.hk2.api.ServiceLocator;

import com.sun.enterprise.deployment.ManagedBeanDescriptor;
import com.sun.enterprise.container.common.spi.ManagedBeanManager;

/**
 */

public class ManagedBeanNamingProxy implements com.astra.enterprise.api.naming.NamingObjectProxy {

    private ServiceLocator habitat;

    private ManagedBeanDescriptor managedBeanDesc;

    public ManagedBeanNamingProxy(ManagedBeanDescriptor desc, ServiceLocator h) {
        managedBeanDesc = desc;
        habitat = h;
    }

    public Object create(javax.naming.Context ic) throws javax.naming.NamingException {
        Object managedBean = null;
        try {
            ManagedBeanManager managedBeanMgr = habitat.getService(ManagedBeanManager.class);
            ClassLoader loader = Thread.currentThread().getContextClassLoader();

            // Create managed bean instance
            Class managedBeanClass = loader.loadClass(managedBeanDesc.getBeanClassName());
            managedBean = managedBeanMgr.createManagedBean(managedBeanDesc, managedBeanClass);
        } catch(Exception e) {
            javax.naming.NamingException ne = new javax.naming.NamingException(e.getMessage());
            ne.initCause(e);
            throw ne;
        }

        return managedBean;
    }
}
