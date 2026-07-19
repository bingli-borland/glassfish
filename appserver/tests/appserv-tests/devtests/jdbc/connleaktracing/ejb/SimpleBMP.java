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


package com.sun.s1asdev.jdbc.connectionleaktracing.ejb;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;

public interface SimpleBMP extends EJBObject {
    public boolean test1() throws RemoteException;
}
