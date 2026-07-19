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


package com.sun.s1asdev.ejb.ejb30.clientview.exceptions;

// Remote business interface

import javax.ejb.Remote;
import java.rmi.RemoteException;

@Remote
public interface SlessRemoteBusiness2 extends java.rmi.Remote
{
    void forceTransactionRequiredException() throws RemoteException;

    void forceTransactionRolledbackException() throws RemoteException;

    void throwRuntimeAppException() throws RemoteException, RuntimeAppException;
    void throwRollbackAppException() throws RemoteException, RollbackAppException;

    void denied() throws RemoteException;
}
