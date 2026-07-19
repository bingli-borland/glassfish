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

import com.astra.enterprise.admin.amx.util.stringifier.Stringifier;

import javax.management.MBeanAttributeInfo;

public class MBeanAttributeInfoStringifier extends MBeanFeatureInfoStringifier implements Stringifier
{
    public final static MBeanAttributeInfoStringifier DEFAULT =
            new MBeanAttributeInfoStringifier();

    public MBeanAttributeInfoStringifier()
    {
        super();
    }

    public MBeanAttributeInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        super(options);
    }

    public String stringify(Object o)
    {
        MBeanAttributeInfo attr = (MBeanAttributeInfo) o;
        String result = attr.getName() + ":";
        if (attr.isReadable())
        {
            result = result + "r";
        }
        if (attr.isWritable())
        {
            result = result + "w";
        }
        result = result + mOptions.mArrayDelimiter + getPresentationTypeString(attr.getType());

        if (mOptions.mIncludeDescription)
        {
            result = result + ",\"" + attr.getDescription() + "\"";
        }

        return (result);
    }

}
