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


package com.astra.enterprise.admin.amx.util.jmx.stringifier;

import com.astra.enterprise.admin.amx.util.stringifier.IteratorStringifier;
import com.astra.enterprise.admin.amx.util.stringifier.Stringifier;

import javax.management.AttributeList;
import java.util.Iterator;

public final class AttributeListStringifier implements Stringifier
{
    final String mDelim;

    public final static AttributeListStringifier DEFAULT = new AttributeListStringifier();

    public AttributeListStringifier()
    {
        this("\n");
    }

    public AttributeListStringifier(String delim)
    {
        mDelim = delim;

    }

    public String stringify(Object o)
    {
        final AttributeList attrList = (AttributeList) o;
        final Iterator iter = attrList.iterator();

        return (IteratorStringifier.stringify(iter, mDelim));
    }

}
