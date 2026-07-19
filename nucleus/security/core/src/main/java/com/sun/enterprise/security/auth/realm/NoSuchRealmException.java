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
 * Exception thrown when an operation is requested on a realm which
 * does not exist.
 *
 * @author Harish Prabandham
 */
public class NoSuchRealmException extends Exception
{
    /**
     * Constructs the exception, with descriptive information.
     *
     * @param info describes the realm which does not exist
     */
    public NoSuchRealmException (String info) { super (info); }
}
