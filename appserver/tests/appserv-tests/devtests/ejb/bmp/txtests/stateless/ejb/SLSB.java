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


package com.sun.s1asdev.ejb.bmp.txtests.stateless.ejb;

import javax.ejb.*;

public interface SLSB
    extends EJBObject
{

	public boolean doRollbackTest(int id)
        throws java.rmi.RemoteException;

    public boolean doReturnParamTest(int id)
        throws java.rmi.RemoteException;
}

