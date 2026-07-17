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


package request;

import java.rmi.RemoteException;
import javax.ejb.*;


public interface RequestHome extends EJBHome {

    public request.Request create() throws CreateException, RemoteException;

}
