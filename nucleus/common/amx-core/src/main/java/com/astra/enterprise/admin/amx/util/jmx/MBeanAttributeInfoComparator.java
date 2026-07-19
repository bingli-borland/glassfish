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
import javax.management.MBeanAttributeInfo;
import com.astra.enterprise.admin.amx.util.jmx.stringifier.MBeanAttributeInfoStringifier;
import com.astra.enterprise.admin.amx.util.jmx.stringifier.MBeanFeatureInfoStringifierOptions;

/**
Caution: this Comparator may be inconsistent with equals() because it ignores the description.
 */
public final class MBeanAttributeInfoComparator implements java.util.Comparator<MBeanAttributeInfo>, Serializable
{
    private static final MBeanAttributeInfoStringifier ATTRIBUTE_INFO_STRINGIFIER =
            new MBeanAttributeInfoStringifier(new MBeanFeatureInfoStringifierOptions(false, ","));

    public static final MBeanAttributeInfoComparator INSTANCE = new MBeanAttributeInfoComparator();

    private MBeanAttributeInfoComparator()
    {
    }

    @Override
    public int compare(final MBeanAttributeInfo o1, final MBeanAttributeInfo o2)
    {
        final String s1 = ATTRIBUTE_INFO_STRINGIFIER.stringify(o1);
        final String s2 = ATTRIBUTE_INFO_STRINGIFIER.stringify(o2);

        return (s1.compareTo(s2));
    }

    @Override
    public boolean equals(Object other)
    {
        return (other instanceof MBeanAttributeInfoComparator);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

}
