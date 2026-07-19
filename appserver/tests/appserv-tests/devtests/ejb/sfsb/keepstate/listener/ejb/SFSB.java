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


package com.sun.s1asdev.ejb.ejb30.sfsb.lifecycle.ejb;

import javax.ejb.*;
import java.rmi.RemoteException;

public interface SFSB
    extends EJBObject
{

    public String getName()
	throws RemoteException;

    public int getActivationCount()
	throws RemoteException;

    public int getPassivationCount()
	throws RemoteException;

    public void makeStateNonSerializable()
	throws RemoteException;

    public void sleepForSeconds(int sec)
	throws RemoteException;

    public boolean isOK(String name)
	throws RemoteException;

    public void unusedMethod()
	throws RemoteException;
}
