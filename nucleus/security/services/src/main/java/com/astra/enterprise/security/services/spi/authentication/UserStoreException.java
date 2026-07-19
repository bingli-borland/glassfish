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


package com.astra.enterprise.security.services.spi.authentication;

import java.security.GeneralSecurityException;

public class UserStoreException extends GeneralSecurityException {

    private static final long serialVersionUID = 2747414489750791081L;
    

    public UserStoreException(String msg) {
        super(msg);
    }

    public UserStoreException(String msg, Throwable cause) {
        super(msg, cause);
    }

}
