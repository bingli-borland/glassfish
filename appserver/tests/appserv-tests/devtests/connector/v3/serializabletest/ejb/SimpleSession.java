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


package com.sun.s1asdev.connector.serializabletest.ejb;

import javax.ejb.EJBLocalObject;
import java.rmi.RemoteException;

public interface SimpleSession extends EJBLocalObject {
    public boolean test1() ;
}
