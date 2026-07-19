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


package com.sun.s1asdev.ejb.ejb30.hello.dcode;

public interface SfulHome extends javax.ejb.EJBHome
{
    public Sful create() throws javax.ejb.CreateException, java.rmi.RemoteException;
}
