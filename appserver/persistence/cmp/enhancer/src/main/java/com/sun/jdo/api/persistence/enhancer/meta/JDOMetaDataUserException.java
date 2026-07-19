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


package com.sun.jdo.api.persistence.enhancer.meta;


/**
 * Thrown to indicate that an access to JDO meta-data failed; the
 * meta-data component is assured to remain in consistent state.
 */
public class JDOMetaDataUserException
    //^olsen: provisional, convert to a checked exception
    extends RuntimeException
{
    /**
     * An optional nested exception.
     */
    public final Throwable nested;

    /**
     * Constructs an <code>JDOMetaDataUserException</code> with no detail
     * message.
     */
    public JDOMetaDataUserException()
    {
        this.nested = null;
    }

    /**
     * Constructs an <code>JDOMetaDataUserException</code> with the specified
     * detail message.
     */
    public JDOMetaDataUserException(String msg)
    {
        super(msg);
        this.nested = null;
    }

    /**
     * Constructs an <code>JDOMetaDataUserException</code> with an optional
     * nested exception.
     */
    public JDOMetaDataUserException(Throwable nested)
    {
        super("nested exception: " + nested);//NOI18N
        this.nested = nested;
    }

    /**
     * Constructs an <code>JDOMetaDataUserException</code> with the specified
     * detail message and an optional nested exception.
     */
    public JDOMetaDataUserException(String msg, Throwable nested)
    {
        super(msg);
        this.nested = nested;
    }
}
