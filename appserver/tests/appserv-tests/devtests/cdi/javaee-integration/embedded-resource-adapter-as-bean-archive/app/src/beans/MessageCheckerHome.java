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


package beans;

import java.rmi.RemoteException;

import javax.ejb.CreateException;
import javax.ejb.EJBHome;

public interface MessageCheckerHome extends EJBHome {
    MessageChecker create() throws RemoteException, CreateException;
    boolean done() throws RemoteException, CreateException;
    int expectedResults() throws RemoteException, CreateException;
    void notifyAndWait() throws RemoteException, CreateException;
}
