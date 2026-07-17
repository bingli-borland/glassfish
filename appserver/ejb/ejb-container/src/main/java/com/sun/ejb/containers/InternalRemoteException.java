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


package com.sun.ejb.containers;

public class InternalRemoteException extends java.rmi.RemoteException {

    public InternalRemoteException(InternalEJBContainerException iece) {
        super(iece.getMessage(), iece);
    }

}
