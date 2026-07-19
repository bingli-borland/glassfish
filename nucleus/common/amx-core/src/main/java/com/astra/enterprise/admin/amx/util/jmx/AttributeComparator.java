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


package com.astra.enterprise.admin.amx.util.jmx;

import java.io.Serializable;
import javax.management.Attribute;

public final class AttributeComparator implements java.util.Comparator<Attribute>, Serializable
{
    public static final AttributeComparator INSTANCE = new AttributeComparator();

    private AttributeComparator()
    {
    }

    @Override
    public int compare(Attribute attr1, Attribute attr2)
    {
        int result = attr1.getName().compareTo(attr2.getName());
        if (result == 0)
        {
            result = attr1.getValue().toString().compareTo(attr2.getValue().toString());
        }

        return (result);
    }

    @Override
    public boolean equals(Object other)
    {
        return (other instanceof AttributeComparator);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }
}
