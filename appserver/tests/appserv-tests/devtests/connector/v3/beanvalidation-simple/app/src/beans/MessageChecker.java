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

import javax.ejb.EJBObject;
import java.rmi.RemoteException;
import java.sql.SQLException;

public interface MessageChecker extends EJBObject {
    int getMessageCount() throws RemoteException;
    boolean done() throws RemoteException;
    int expectedResults() throws RemoteException;
    void notifyAndWait() throws RemoteException;
    boolean testAdminObject(String jndiName, boolean expectLookupSuccess) throws RemoteException;
    boolean testRA(int intValue) throws RemoteException;
}
