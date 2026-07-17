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


package com.sun.enterprise.admin.remote;

/**
 *
 * @author bnevins
 */
public abstract class RemoteException extends Exception {
    // save the cause string from server 
    private String remoteCause = "";

    RemoteException(String msg) {
        super(msg);
    }

    RemoteException(String msg, String cause) {
        super(msg);
        if (cause != null) {
            remoteCause = cause;
        }
    }

    RemoteException(Throwable t) {
            super(t.getMessage(), t);
    }

    public String getRemoteCause() {
        return remoteCause;
    }
}
