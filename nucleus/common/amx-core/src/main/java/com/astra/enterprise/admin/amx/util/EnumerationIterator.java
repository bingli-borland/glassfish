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


package com.astra.enterprise.admin.amx.util;

import java.util.Enumeration;
import java.util.Iterator;

/**
Implements the Iterator interface over an Enumeration
 */
public final class EnumerationIterator implements Iterator
{
    private final Enumeration mEnum;

    public EnumerationIterator(Enumeration enumIn)
    {
        mEnum = enumIn;
    }

    public boolean hasNext()
    {
        return (mEnum.hasMoreElements());
    }

    public Object next()
    {
        return (mEnum.nextElement());
    }

    public void remove()
    {
        throw new UnsupportedOperationException("");
    }

}
