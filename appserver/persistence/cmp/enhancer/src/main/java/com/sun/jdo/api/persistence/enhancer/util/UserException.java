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


package com.sun.jdo.api.persistence.enhancer.util;


/**
 * Thrown to indicate that the class-file enhancer failed to perform an
 * operation due to a serious error.
 */
public class UserException
    extends RuntimeException
{
    /**
     * An optional nested exception.
     */
    public final Throwable nested;

    /**
     * Constructs an <code>UserException</code> with no detail message.
     */
    public UserException()
    {
        this.nested = null;
    }

    /**
     * Constructs an <code>UserException</code> with the specified
     * detail message.
     */
    public UserException(String msg)
    {
        super(msg);
        this.nested = null;
    }

    /**
     * Constructs an <code>UserException</code> with an optional
     * nested exception.
     */
    public UserException(Throwable nested)
    {
        super(nested.toString());
        this.nested = nested;
    }

    /**
     * Constructs an <code>UserException</code> with the specified
     * detail message and an optional nested exception.
     */
    public UserException(String msg, Throwable nested)
    {
        super(msg);
        this.nested = nested;
    }
}
