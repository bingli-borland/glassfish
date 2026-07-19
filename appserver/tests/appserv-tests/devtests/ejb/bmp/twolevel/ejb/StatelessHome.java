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


package com.sun.s1asdev.ejb.bmp.twolevel.ejb;

import javax.ejb.*;
import java.rmi.*;

public interface StatelessHome
    extends EJBHome
{
    public Stateless create()
        throws RemoteException, CreateException;

}
