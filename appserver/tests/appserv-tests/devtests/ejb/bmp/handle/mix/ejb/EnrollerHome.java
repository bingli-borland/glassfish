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


package com.sun.s1asdev.ejb.bmp.handle.mix.ejb;

import java.rmi.RemoteException;
import javax.ejb.CreateException;
import javax.ejb.EJBHome;

public interface EnrollerHome extends EJBHome {

    /**
     * Gets a reference to the remote interface to the EnrollerBean bean.
     * @exception throws CreateException and RemoteException.
     *
     */
    Enroller create() throws RemoteException, CreateException;
}
