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


package com.astra.enterprise.web.deployment.descriptor;

import java.util.Set;
import java.util.TreeSet;

import com.sun.enterprise.util.LocalStringManagerImpl;
import com.astra.enterprise.deployment.common.Descriptor;

/**
 * This represents the ordering-ordering in web-fragment.xml.
 *
 * @author Shing Wai Chan
 */
public class OrderingOrderingDescriptor extends Descriptor {
    private static LocalStringManagerImpl localStrings =
            new LocalStringManagerImpl(OrderingOrderingDescriptor.class);

    private Set<String> names = new TreeSet<String>();
    private boolean others = false;

    public void addName(String name) {
        if (name == null || name.length() == 0) {
            throw new IllegalStateException(localStrings.getLocalString(
                    "web.deployment.exceptioninvalidnameinrelativeordering",
                    "The empty name is invalid for relative ordering element."));
        }
        names.add(name);
    }

    public void addOthers() {
        others = true;
    }

    public Set<String> getNames() {
        return names;
    }

    public boolean containsOthers() {
        return others;
    }

    public boolean containsName(String name) {
        return names.contains(name);
    }

    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        boolean first = true;
        for (String n : names) {
            if (!first) {
                builder.append(", ");
            }
            builder.append(n);
            first = false;
        }

        if (others) {
            if (!first) {
                builder.append(", ");
            }
            builder.append("<others/>");
        }
        builder.append("]");
        return builder.toString();
    }
}
