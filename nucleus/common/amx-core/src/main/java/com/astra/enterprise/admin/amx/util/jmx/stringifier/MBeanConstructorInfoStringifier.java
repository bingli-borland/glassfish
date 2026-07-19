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

import javax.management.MBeanConstructorInfo;

public class MBeanConstructorInfoStringifier extends MBeanFeatureInfoStringifier implements Stringifier
{
    public static final MBeanConstructorInfoStringifier DEFAULT =
            new MBeanConstructorInfoStringifier();

    public MBeanConstructorInfoStringifier()
    {
        super();
    }

    public MBeanConstructorInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        super(options);
    }

    public String stringify(Object o)
    {
        final MBeanConstructorInfo constructor = (MBeanConstructorInfo) o;

        final String name = constructor.getName();
        final int lastDot = name.lastIndexOf(".");
        final String abbreviatedName = name.substring(lastDot + 1, name.length());

        final String params = "(" +
                              paramsToString(constructor.getSignature(), mOptions) + ")";

        return (abbreviatedName + params);
    }

}
