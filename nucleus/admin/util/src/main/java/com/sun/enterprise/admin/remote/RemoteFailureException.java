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


package com.sun.enterprise.admin.remote;

/**
 *
 * @author bnevins
 */
public class RemoteFailureException extends RemoteException {
    RemoteFailureException(String msg) {
            super(msg);
    }
    RemoteFailureException(String msg, String cause) {
        super(msg, cause);
    }

    RemoteFailureException(Exception e) {
        super(e);
    }
}
