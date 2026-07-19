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


package com.astra.enterprise.admin.amxtest.support;

import com.sun.appserv.management.base.AMX;
import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.util.jmx.ObjectNameComparator;

import javax.management.ObjectName;


public final class AMXComparator<T extends AMX>
        implements java.util.Comparator<T> {
    public AMXComparator() {}

    public int
    compare(
            final T lhs,
            final T rhs) {
        final ObjectName lhsName = Util.getObjectName(lhs);
        final ObjectName rhsName = Util.getObjectName(rhs);

        return ObjectNameComparator.INSTANCE.compare(lhsName, rhsName);
    }

    public boolean
    equals(final Object other) {
        return (other instanceof AMXComparator);
    }
}





