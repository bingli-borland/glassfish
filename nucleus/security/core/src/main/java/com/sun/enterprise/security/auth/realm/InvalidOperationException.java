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


package com.sun.enterprise.security.auth.realm;


/**
 * Exception thrown when an operation is invoked on a realm that does not
 * support it. 
 * e.g. Invoking getGroups (username) is not supported by a certificate realm.
 * @author Harpreet Singh
 */
public class InvalidOperationException extends Exception
{
    /**
     * Constructs the exception, with descriptive information.
     *
     * @param info describes the problem with the realm
     */
    public InvalidOperationException (String info) { super (info); }
}
