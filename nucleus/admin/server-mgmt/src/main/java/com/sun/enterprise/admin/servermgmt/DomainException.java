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

/**
 * Superclass for all domain management exceptions.
 */
public class DomainException extends RepositoryException
{
    /** Constructs a new DomainException object.
     * @param message
     */
    public DomainException(String message)
    {
        super(message);
    }

    /** Constructs a new DomainException object.
     * @param cause
     */
    public DomainException(Throwable cause)
    {
        super(cause);
    }

    /** Constructs a new DomainException object.
     * @param message
     * @param cause
     */
    public DomainException(String message, Throwable cause)
    {
        super(message, cause);
    }
}
