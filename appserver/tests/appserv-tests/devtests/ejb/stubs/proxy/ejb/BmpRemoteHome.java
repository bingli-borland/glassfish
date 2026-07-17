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


package com.sun.s1asdev.ejb.stubs.proxy;

import javax.ejb.*;
import java.rmi.RemoteException;

public interface BmpRemoteHome extends EJBHome
{
    BmpRemote create(String s) throws RemoteException, CreateException;
    BmpRemote findByPrimaryKey(String s) throws RemoteException, CreateException;    
}
