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


package com.sun.s1asdev.ejb.sfsb.passivateactivate.ejb;

import javax.ejb.*;
import java.rmi.*;

public interface SimpleEntityRemote
    extends EJBObject
{
    public String getName()
        throws RemoteException;

    public void setName(String val)
        throws RemoteException;
}
