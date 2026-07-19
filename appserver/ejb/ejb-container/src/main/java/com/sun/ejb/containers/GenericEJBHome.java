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


package com.sun.ejb.containers;

import javax.ejb.EJBHome;
import java.rmi.RemoteException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;

public interface GenericEJBHome extends EJBHome {

    public RemoteAsyncResult get(long asyncTaskID) throws RemoteException;

    // Need to pass TimeUnit as string due to RMI-IIOP enum marshalling problem
    public RemoteAsyncResult getWithTimeout(long asyncTaskID, long timeoutValue, String timeoutUnit)
            throws RemoteException, TimeoutException;

    /**
     * Remote Future.cancel() behavior.  If the task is already cancelled, the AsyncResult
     * is returned.  Otherwise, returns null.
     * @param asyncTaskID
     * @return
     * @throws RemoteException
     */
    public RemoteAsyncResult cancel(long asyncTaskID) throws RemoteException;

    /**
     *
     * @param asyncTaskID
     * @return if done, RemoteAsyncResult.  Else, returns null.
     * @throws RemoteException
     */
    public RemoteAsyncResult isDone(long asyncTaskID) throws RemoteException;

}
