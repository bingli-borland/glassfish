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


package com.sun.s1asdev.ejb.slsb;

import javax.ejb.*;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SimpleSLSB
    extends EJBObject
{

    public boolean doSomething(int timeout)
        throws RemoteException;

    public boolean doSomethingAndRollback()
        throws RemoteException;

}
