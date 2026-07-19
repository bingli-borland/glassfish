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

import java.lang.reflect.Method;

import com.sun.ejb.Container;
import com.sun.ejb.EjbInvocation;
import com.sun.ejb.InvocationInfo;
import com.sun.ejb.containers.BaseContainer;
import com.sun.ejb.containers.EJBLocalObjectImpl;
import com.sun.ejb.containers.EJBLocalHomeInvocationHandler;
import com.sun.enterprise.deployment.EjbDescriptor;

/**
 * Implementation of the EJBLocalHome interface for Entity Beans.
 * At deployment time, one instance of this class is created 
 * for each EntityBean class in a JAR that has a local home. 
 *
 * @author mvatkina
 */

public class EntityBeanLocalHomeImpl
    extends EJBLocalHomeInvocationHandler
{
    protected EntityBeanLocalHomeImpl(EjbDescriptor ejbDescriptor,
                                  Class localHomeIntf) throws Exception {
        super(ejbDescriptor, localHomeIntf);
    }

    /**
     * EJBLocalObjectImpl is created directly by the container, not by this call
     */
    @Override
    public EJBLocalObjectImpl createEJBLocalObjectImpl() {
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
