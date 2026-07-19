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


package com.sun.enterprise.admin.util;

import com.sun.enterprise.util.StringUtils;

/**
 * A class that holds the user and password for the connection to the server.
 * Used by the HttpConnectorAddress class.
 * Instances of this class are immutable.
 */
public final class AuthenticationInfo {
    private final String user;
    private final char[] password;

    /**
     * The only way to construct the instances of this class.
     * @param user      the user name for the connection
     * @param password  the clear text password for the connection
     */
    public AuthenticationInfo(String user, char[] password) {
        this.user = user;
        this.password = password;
    }

    /**
     * Returns the user name.
     * @return String
     */
    public String getUser() {
        return user;
    }

    /**
     * Returns the password in clear text.
     * @return String
     */
    public char[] getPassword() {
        return password;
    }
    
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("User: ").append(user);
        result.append(", Password: ").append((password != null && password.length > 0) ? "<non-null>" : "<null>");
        return result.toString();
    }
}
