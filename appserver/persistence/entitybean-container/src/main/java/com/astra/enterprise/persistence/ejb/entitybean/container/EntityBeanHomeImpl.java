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


package com.astra.enterprise.persistence.ejb.entitybean.container;

import com.sun.ejb.Container;
import com.sun.ejb.EjbInvocation;
import com.sun.ejb.InvocationInfo;
import com.sun.ejb.containers.BaseContainer;
import com.sun.ejb.containers.EJBHomeInvocationHandler;
import com.sun.ejb.containers.EJBObjectImpl;
import com.sun.enterprise.deployment.EjbDescriptor;

/**
 * Implementation of the EJBHome interface for Entity Beans.
 *
 * @author mvatkina
 */

public class EntityBeanHomeImpl extends EJBHomeInvocationHandler {

    EntityBeanHomeImpl(EjbDescriptor ejbDescriptor,
                             Class homeIntfClass)
            throws Exception {
        super(ejbDescriptor, homeIntfClass);
    }

    /**
     * EJBObjectImpl is created directly by the container, not by this call
     */
    @Override
    public EJBObjectImpl createEJBObjectImpl() {
        return null;
    }

    @Override
    protected void postCreate(Container container, EjbInvocation inv, 
            InvocationInfo invInfo, Object primaryKey, Object[] args) 
            throws Throwable {
        container.postCreate(inv, primaryKey);
        invokeTargetBeanMethod((BaseContainer)container, invInfo.targetMethod2,
                 inv, inv.ejb, args);

    }
}

