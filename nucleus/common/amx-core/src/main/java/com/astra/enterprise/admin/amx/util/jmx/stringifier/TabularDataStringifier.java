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

import javax.management.openmbean.CompositeData;
import javax.management.openmbean.TabularData;
import com.astra.enterprise.admin.amx.util.stringifier.Stringifier;

public class TabularDataStringifier implements Stringifier
{
    public static final TabularDataStringifier DEFAULT = new TabularDataStringifier();

    public TabularDataStringifier()
    {
    }

    @Override
    public String stringify(Object o)
    {
        final StringBuffer buf = new StringBuffer();
        buf.append("Tabular data:\n");

        final TabularData data = (TabularData) o;

        int rowIndex = 0;
        for( final Object temp : data.values() )
        {
            final CompositeData item = (CompositeData)temp;
            final String s = CompositeDataStringifier.DEFAULT.stringify(item);

            // emit the row index followed by the row
            buf.append("[").append(rowIndex).append("] ");
            buf.append(s).append("\n");

            ++rowIndex;
        }

        return (buf.toString());
    }

}



















