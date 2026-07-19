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


package com.sun.appserv.connectors.internal.api;

/**
 * This is an Exception class. Connector module uses this class to
 * thow exceptions both for internal and external(outside connector module )
 * Contains an message which indicates the error message.
 *
 * @author Binod P.G
 */
public class ConnectorRuntimeException extends Exception {

    /**
     * Constructor
     *
     * @param msg Error message
     */
    public ConnectorRuntimeException(String msg) {
        super(msg);
    }

    public ConnectorRuntimeException (String msg, Throwable cause){
        super(msg, cause);
    }

    public ConnectorRuntimeException(Throwable t){
        super(t);
    }
}
