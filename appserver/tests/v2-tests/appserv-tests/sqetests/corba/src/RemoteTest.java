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


package corba;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RemoteTest extends Remote {

    public void ping() throws RemoteException;

}
