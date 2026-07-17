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


package justbean;

import java.rmi.RemoteException;
import javax.ejb.EJBObject;

public interface JustBean extends EJBObject {

    public void 
    log(String message) 
        throws RemoteException;

    public String[]
    findAllMarbles() 
        throws RemoteException;
}
