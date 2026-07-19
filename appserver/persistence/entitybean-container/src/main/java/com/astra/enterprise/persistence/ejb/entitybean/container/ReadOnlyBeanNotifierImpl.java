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


import javax.rmi.PortableRemoteObject;

import java.util.logging.*;
import com.sun.logging.*;

import org.jvnet.hk2.annotations.Service;
import com.astra.enterprise.persistence.ejb.entitybean.container.spi.ReadOnlyEJBHome;

/**
 * An instance of ReadOnlyBeanNotifier is used to refresh ReadOnlyBeans
 *
 * @author Mahesh Kannan
 */

@Service
public final class ReadOnlyBeanNotifierImpl 
    implements java.io.Serializable,
        com.sun.appserv.ejb.ReadOnlyBeanNotifier
{
    transient private ReadOnlyEJBHome readOnlyBeanHome = null;

    public ReadOnlyBeanNotifierImpl()
        throws java.rmi.RemoteException
    {
        super();
    }

    public void setHome(ReadOnlyEJBHome home) throws java.rmi.RemoteException {
        this.readOnlyBeanHome = home;
    }

    public void refresh (Object primaryKey) 
        throws java.rmi.RemoteException
    {
        readOnlyBeanHome._refresh_com_sun_ejb_containers_read_only_bean_(primaryKey);
    }

    public void refreshAll() throws java.rmi.RemoteException
    {
        readOnlyBeanHome._refresh_All();
    }

}

