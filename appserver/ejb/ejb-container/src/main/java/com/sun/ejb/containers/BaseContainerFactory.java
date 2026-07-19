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

import com.sun.enterprise.util.LocalStringManagerImpl;
import com.sun.enterprise.security.SecurityManager;
import javax.inject.Inject;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;
import com.astra.enterprise.ejb.security.application.EJBSecurityManager;
import com.astra.enterprise.ejb.security.factory.EJBSecurityManagerFactory;

/**
 * the base class for all ContainerFactory impls.
 */
public abstract class BaseContainerFactory {
  @Inject
  private EJBSecurityManagerFactory securityManagerFactory;

    protected final SecurityManager getSecurityManager(EjbDescriptor ejbDescriptor)
            throws Exception {

        String ctxId = EJBSecurityManager.getContextID(ejbDescriptor);
        String ejbName = ejbDescriptor.getName();
        EJBSecurityManager sm = securityManagerFactory.getManager(ctxId, ejbName, false);
        if (sm == null) {
            sm = securityManagerFactory.createManager(ejbDescriptor, true);
        }
        return sm;
    }
}
