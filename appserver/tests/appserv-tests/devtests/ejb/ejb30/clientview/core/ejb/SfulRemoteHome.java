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


package com.sun.s1asdev.ejb.ejb30.clientview.core;

import javax.ejb.*;
import java.rmi.RemoteException;

public interface SfulRemoteHome extends EJBHome
{
    SfulRemote createSful() throws CreateException, RemoteException;
}
