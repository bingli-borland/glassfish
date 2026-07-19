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
import javax.management.MBeanOperationInfo;
import com.astra.enterprise.admin.amx.util.jmx.stringifier.MBeanFeatureInfoStringifierOptions;
import com.astra.enterprise.admin.amx.util.jmx.stringifier.MBeanOperationInfoStringifier;

/**
Caution: this Comparator may be inconsistent with equals() because it ignores the description.
 */
public final class MBeanOperationInfoComparator
        implements java.util.Comparator<MBeanOperationInfo>, Serializable
{
    private static final MBeanOperationInfoStringifier OPERATION_INFO_STRINGIFIER =
            new MBeanOperationInfoStringifier(new MBeanFeatureInfoStringifierOptions(false, ","));

    public static final MBeanOperationInfoComparator INSTANCE = new MBeanOperationInfoComparator();

    private MBeanOperationInfoComparator()
    {
    }

    @Override
    public int compare(final MBeanOperationInfo info1, final MBeanOperationInfo info2)
    {
        // we just want to sort based on name and signature; there can't be two operations with the
        // same name and same signature, so as long as we include the name and signature the
        // sorting will always be consistent.
        int c = info1.getName().compareTo(info2.getName());
        if (c == 0)
        {
            // names the same, subsort on signature, first by number of params
            c = info1.getSignature().length - info2.getSignature().length;
            if (c == 0)
            {
                // names the same, subsort on signature, first by number of params
                c = MBeanOperationInfoStringifier.getSignature(info1).compareTo(
                        MBeanOperationInfoStringifier.getSignature(info2));
            }

        }

        return (c);
    }

    @Override
    public boolean equals(Object other)
    {
        return (other instanceof MBeanOperationInfoComparator);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

}
