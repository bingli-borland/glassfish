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

import javax.ejb.*;


public interface SfulRemoteHome extends EJBHome
{
    SfulRemote create() throws CreateException, java.rmi.RemoteException;

    SfulRemote create(int ignore) throws CreateException, java.rmi.RemoteException;

    SfulRemote createFoo(int state) throws CreateException, java.rmi.RemoteException;

}
