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


package com.sun.s1asdev.ejb.ejb30.clientview.adapted;

import java.rmi.RemoteException;

public interface CommonRemote extends java.rmi.Remote
{
    public static final int STATELESS = 0;
    public static final int STATEFUL = 1;

    void notSupported() throws RemoteException;
    void required() throws RemoteException;
    void requiresNew() throws RemoteException;
    void mandatory() throws RemoteException;
    void never() throws RemoteException;
    void supports() throws RemoteException;

}
