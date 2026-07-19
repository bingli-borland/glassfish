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


package com.sun.enterprise.admin.servermgmt.pe;

public class ProfileTransformationException extends Exception {
    
    public ProfileTransformationException() {
    }
    
    
    /**
     * Constructs an instance of <code>ProfleTransformationException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ProfileTransformationException(String msg) {
        super(msg);
    }
    
    public ProfileTransformationException(final Exception e) {
        super(e);
    }
}
