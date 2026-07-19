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

public interface Customer extends javax.ejb.EJBObject {
    public double getBalance() throws RemoteException;

    public void doCredit(double amount) throws RemoteException;

    public void doDebit(double amount) throws RemoteException;
}
