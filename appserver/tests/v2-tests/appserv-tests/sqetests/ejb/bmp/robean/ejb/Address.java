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


package samples.ejb.bmp.robean.ejb;

import java.rmi.RemoteException;

public interface Address extends javax.ejb.EJBObject {
    public String getName() throws RemoteException;

    public String getAddress() throws RemoteException;

    public String getSSN() throws RemoteException;
}
