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

public interface TestHome extends EJBHome {
 
    TestRemote create() throws RemoteException, CreateException;
}
