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


package servlet;

import java.rmi.*;

public interface SimpleServer extends Remote {
    
    public String sayHello(String source) throws RemoteException;
    
}
