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


package com.sun.s1asdev.ejb.webservice.ksink.googleserver;

import javax.ejb.EJBHome;
import java.rmi.RemoteException;

public interface FooHome extends EJBHome {

    FooRemote create() throws RemoteException;

}
