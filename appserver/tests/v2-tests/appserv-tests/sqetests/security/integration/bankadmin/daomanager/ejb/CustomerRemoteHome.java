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


package com.sun.s1peqe.security.integration.bankadmin.daomanager;

import javax.ejb.EJBHome;
import javax.ejb.FinderException;
import java.util.Collection;
import java.rmi.RemoteException;

public interface CustomerRemoteHome extends javax.ejb.EJBHome
{
    public CustomerRemote createCustomer (String id,String name)
    throws javax.ejb.CreateException,RemoteException;
    public CustomerRemote findByPrimaryKey(String id)
    throws javax.ejb.FinderException,RemoteException;
}
