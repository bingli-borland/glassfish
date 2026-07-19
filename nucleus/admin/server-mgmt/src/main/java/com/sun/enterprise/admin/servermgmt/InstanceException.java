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


package com.sun.enterprise.admin.servermgmt;

public class InstanceException extends RepositoryException
{
    /** Constructs a new InstanceException object.
     * @param message
     */
    public InstanceException(String message)
    {
        super(message);
    }

    /** Constructs a new InstanceException object.
     * @param cause
     */
    public InstanceException(Throwable cause)
    {
        super(cause);
    }

    /** Constructs a new InstanceException object.
     * @param message
     * @param cause
     */
    public InstanceException(String message, Throwable cause)
    {
        super(message, cause);
    }
}
