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


package com.astra.enterprise.admin.rest.testing;

public interface Environment {
    String getProtocol();
    String getHost();
    String getPort();
    String getUserName();
    String getPassword();
    void debug(String message);
    void debug(String message, Throwable t);
}
