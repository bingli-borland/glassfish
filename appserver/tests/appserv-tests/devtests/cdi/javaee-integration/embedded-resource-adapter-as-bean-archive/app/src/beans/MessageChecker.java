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


package beans;

import java.rmi.RemoteException;

import javax.ejb.EJBObject;

public interface MessageChecker extends EJBObject {
    int getMessageCount() throws RemoteException;
    boolean done() throws RemoteException;
    int expectedResults() throws RemoteException;
    void notifyAndWait() throws RemoteException;
}
