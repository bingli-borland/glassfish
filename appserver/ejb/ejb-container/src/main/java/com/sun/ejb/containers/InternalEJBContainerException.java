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


package com.sun.ejb.containers;

import java.rmi.RemoteException;

public class InternalEJBContainerException extends Exception {

    private static final long serialVersionUID = 0x7890;
    
    public InternalEJBContainerException() {
        super();
    }

    public InternalEJBContainerException(String msg) {
        super(msg);
    }

    public InternalEJBContainerException(String msg, Throwable th) {
        super(msg, th);
    }

}
