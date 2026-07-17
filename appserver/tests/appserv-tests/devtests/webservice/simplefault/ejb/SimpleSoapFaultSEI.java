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


package soapfault.ejb;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SimpleSoapFaultSEI extends Remote {
    
    public String simpleMethod() throws SimpleSoapException, RemoteException;
            
}
