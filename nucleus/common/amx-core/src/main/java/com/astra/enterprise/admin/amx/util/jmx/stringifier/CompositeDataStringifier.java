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

import com.astra.enterprise.admin.amx.util.stringifier.SmartStringifier;
import com.astra.enterprise.admin.amx.util.stringifier.Stringifier;

import javax.management.openmbean.CompositeData;
import javax.management.openmbean.CompositeType;
import java.util.Iterator;
import java.util.Set;

public class CompositeDataStringifier implements Stringifier
{
    public static final CompositeDataStringifier DEFAULT = new CompositeDataStringifier();

    public CompositeDataStringifier()
    {
    }

    public String stringify(Object o)
    {
        final StringBuffer buf = new StringBuffer();
        buf.append("Composite data:\n");

        final CompositeData data = (CompositeData) o;
        final CompositeType type = data.getCompositeType();

        final Set keySet = type.keySet();
        final Iterator iter = keySet.iterator();
        while (iter.hasNext())
        {
            final String key = (String) iter.next();
            final Object item = data.get(key);

            final String s = SmartStringifier.toString(item);
            buf.append(key + "=" + s + "\n");
        }

        return (buf.toString());
    }

}



















