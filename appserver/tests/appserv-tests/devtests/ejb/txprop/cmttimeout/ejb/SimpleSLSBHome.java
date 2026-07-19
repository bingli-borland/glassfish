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


package com.sun.s1asdev.ejb.slsb;

import javax.ejb.*;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SimpleSLSBHome
    extends EJBHome
{
    SimpleSLSB create()
        throws RemoteException, CreateException;
}
