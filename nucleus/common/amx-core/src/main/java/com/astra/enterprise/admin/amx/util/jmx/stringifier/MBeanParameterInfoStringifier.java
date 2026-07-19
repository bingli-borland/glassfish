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

import javax.management.MBeanParameterInfo;

public final class MBeanParameterInfoStringifier
        extends MBeanFeatureInfoStringifier implements Stringifier
{
    public static final MBeanParameterInfoStringifier DEFAULT =
            new MBeanParameterInfoStringifier();

    public MBeanParameterInfoStringifier()
    {
        super();
    }

    public MBeanParameterInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        super(options);
    }

    public String stringify(Object o)
    {
        final MBeanParameterInfo info = (MBeanParameterInfo) o;

        return (getPresentationTypeString(info.getType()));
    }

}
