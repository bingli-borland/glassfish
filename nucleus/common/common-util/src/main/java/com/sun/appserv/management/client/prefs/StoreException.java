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


package com.sun.appserv.management.client.prefs;

/** An exception class to communicate the error in accessing or mutating the store.
 * @since Appserver 9.0
 */
public class StoreException extends Exception {
 static final long serialVersionUID = 8911126457304139178L;
    
    /**
     * Creates a new instance of <code>StoreException</code> without detail message.
     */
    public StoreException() {
    }
    
    
    /**
     * Constructs an instance of <code>StoreException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public StoreException(final String msg) {
        super(msg);
    }
    
    public StoreException(final Throwable t) {
        super(t);
    }
    
    public StoreException(final String msg, final Throwable t) {
        super (msg, t);
    }
}
