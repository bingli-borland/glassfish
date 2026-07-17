/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.persistence.ejb.entitybean.container.spi;

/**
 * Home interface for all Remote ReadOnly Beans
 *
 * @author Mahesh Kannan
 */
public interface ReadOnlyEJBHome
	extends javax.ejb.EJBHome
{

    public void _refresh_com_sun_ejb_containers_read_only_bean_(Object primaryKey)
        throws java.rmi.RemoteException;

    public void _refresh_All() throws java.rmi.RemoteException;
}
