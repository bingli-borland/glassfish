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


package com.sun.enterprise.security.jauth.callback;

import javax.security.auth.callback.Callback;
import java.util.Arrays;

/**
 * Callback for PasswordValidation.
 *
 * @version %I%, %G%
 */
public class PasswordValidationCallback extends
        javax.security.auth.message.callback.PasswordValidationCallback {

    /**
     * Create a PasswordValidationCallback.
     *
     * @param username the username to authenticate
     *
     * @param password the user's password, which may be null.
     */
    public PasswordValidationCallback(String username, char[] password) {
        super(null, username, password);
    }
}
