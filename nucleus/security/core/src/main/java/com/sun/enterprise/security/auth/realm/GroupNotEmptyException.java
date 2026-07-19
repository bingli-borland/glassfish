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
 * Exception thrown when an operation is requested to remove a group that has 
 * a list of users.
 *
 * @author Harpreet Singh
 */
public class GroupNotEmptyException extends Exception
{
    /**
     * Constructs the exception, with descriptive information.
     *
     * @param info describes the user which does not exist
     */
    public GroupNotEmptyException (String info) { super (info); }
}






