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
 * Exception thrown when a User is found to be corrupted for some reason.
 * This is a special case of a realm data structure being corrupted.
 *
 * @author Harish Prabandham
 */
public class BadUserException extends BadRealmException
{
    /**
     * Constructs the exception, with descriptive information.
     *
     * @param info describes the problem with the user
     */
    public BadUserException (String info) { super (info); }
}
