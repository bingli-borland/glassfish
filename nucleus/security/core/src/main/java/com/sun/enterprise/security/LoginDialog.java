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


package com.sun.enterprise.security;

/**
 * LoginManager needs implementations of this class for accessing the
 * username and passwords.
 * Implementations of LoginDialog can use either character based terminal,
 * GUI, or any other form of querying to get hold of the username & password
 * from the user.
 *
 * @author Harish Prabandham
 */
public interface LoginDialog {
    /**
     * @return The username of the user.
     */
    public String getUserName();
    /**
     *@return The password of the user in plain text...
     */
    public char[] getPassword();
}
