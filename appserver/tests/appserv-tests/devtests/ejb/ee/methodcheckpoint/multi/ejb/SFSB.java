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


package com.sun.s1asdev.ejb.ee.ejb;

import javax.ejb.*;
import java.rmi.RemoteException;

public interface SFSB
    extends EJBObject
{

    public String getAccountHolderName()
	throws RemoteException;

    public int getBalance()
	throws RemoteException;

    public void incrementBalance(int val)
	throws RemoteException;

    public int getCheckpointedBalance()
	throws RemoteException;	     




    public void nonTxNonCheckpointedMethod()
	throws RemoteException;

    public void nonTxCheckpointedMethod()
	throws RemoteException;

    public void txNonCheckpointedMethod()
	throws RemoteException;

    public void txCheckpointedMethod()
	throws RemoteException;

}
