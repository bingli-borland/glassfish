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


package com.sun.s1peqe.transaction.txhung.ejb.test;

import javax.ejb.*;
import java.rmi.*;

public interface TestRemote extends EJBObject {
 
    public boolean testA1(boolean xa) throws CreateException, RemoteException;
        
}
