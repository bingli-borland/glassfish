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


package com.sun.s1asdev.ejb.ejbc.equals;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface FooHomeSuperOther extends java.rmi.Remote {
    Foo create() throws RemoteException, javax.ejb.CreateException;
}
