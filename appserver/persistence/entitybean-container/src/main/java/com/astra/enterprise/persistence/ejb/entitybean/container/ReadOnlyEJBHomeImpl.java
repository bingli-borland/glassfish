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

import com.astra.enterprise.persistence.ejb.entitybean.container.spi.ReadOnlyEJBHome;
import com.sun.ejb.containers.util.MethodMap;
import com.sun.enterprise.deployment.EjbDescriptor;

/**
 * Implementation of the EJBHome interface for ReadOnly Entity Beans.
 * This class is also the base class for all generated concrete ReadOnly
 * EJBHome implementations.
 * At deployment time, one instance of ReadOnlyEJBHomeImpl is created 
 * for each EJB class in a JAR that has a remote home. 
 *
 * @author Mahesh Kannan
 */

public final class ReadOnlyEJBHomeImpl
    extends EntityBeanHomeImpl
    implements ReadOnlyEJBHome
{
    // robContainer initialized in ReadOnlyBeanContainer.initializeHome()
    private ReadOnlyBeanContainer robContainer;

    ReadOnlyEJBHomeImpl(EjbDescriptor ejbDescriptor,
                             Class homeIntfClass)
            throws Exception {
        super(ejbDescriptor, homeIntfClass);
    }

    /** 
     * Called from ReadOnlyBeanContainer only.
     */
    final void setReadOnlyBeanContainer(ReadOnlyBeanContainer container) {
        this.robContainer = container;
    }


    /***********************************************/
    /** Implementation of ReadOnlyEJBHome methods **/
    /***********************************************/

    public void _refresh_com_sun_ejb_containers_read_only_bean_(Object primaryKey)
        throws java.rmi.RemoteException
    {
        if (robContainer != null) {
            robContainer.setRefreshFlag(primaryKey);
        }
    }

    public void _refresh_All() throws java.rmi.RemoteException
    {
        if (robContainer != null) {
            robContainer.refreshAll();
        }
    }

    protected boolean invokeSpecialEJBHomeMethod(Method method, Class methodClass, 
            Object[] args) throws Exception {
        if( methodClass == ReadOnlyEJBHome.class ) {
            if( method.getName().equals("_refresh_All") ) {
                _refresh_All();
            } else {
                _refresh_com_sun_ejb_containers_read_only_bean_
                    (args[0]);
            }

            return true;
        }
        return false;
    }
}

