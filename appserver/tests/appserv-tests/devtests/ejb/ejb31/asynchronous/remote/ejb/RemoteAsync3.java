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


package com.acme;

import javax.ejb.*;
import java.util.concurrent.*;

@Remote
public interface RemoteAsync3 extends java.rmi.Remote {


    public Future<String> helloAsync() throws java.rmi.RemoteException;
    
    public Future<String> removeAfterCalling() throws java.rmi.RemoteException;
    
    public Future<String> throwException(String exception) throws java.rmi.RemoteException, CreateException;
    
}
