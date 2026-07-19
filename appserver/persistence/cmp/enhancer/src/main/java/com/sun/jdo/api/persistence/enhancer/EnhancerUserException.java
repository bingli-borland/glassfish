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


package com.sun.jdo.api.persistence.enhancer;


/**
 * Thrown to indicate that the class-file enhancer failed to perform an
 * operation due to an error.  The enhancer is guaranteed to remain in a
 * consistent state.
 */
public class EnhancerUserException
    extends Exception
{
    /**
     * An optional nested exception.
     */
    public final Throwable nested;

    /**
     * Constructs an <code>EnhancerUserException</code> with no detail message.
     */
    public EnhancerUserException()
    {
        this.nested = null;
    }

    /**
     * Constructs an <code>EnhancerUserException</code> with the specified
     * detail message.
     */
    public EnhancerUserException(String msg)
    {
        super(msg);
        this.nested = null;
    }

    /**
     * Constructs an <code>EnhancerUserException</code> with an optional
     * nested exception.
     */
    public EnhancerUserException(Throwable nested)
    {
        super(nested.toString());
        this.nested = nested;
    }

    /**
     * Constructs an <code>EnhancerUserException</code> with the specified
     * detail message and an optional nested exception.
     */
    public EnhancerUserException(String msg, Throwable nested)
    {
        super(msg);
        this.nested = nested;
    }
}
