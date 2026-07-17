/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.admin.amx.util.jmx.stringifier;

public final class MBeanFeatureInfoStringifierOptions
{
    public boolean mIncludeDescription;

    public String mArrayDelimiter;

    public static final MBeanFeatureInfoStringifierOptions DEFAULT = new MBeanFeatureInfoStringifierOptions();

    public MBeanFeatureInfoStringifierOptions()
    {
        this(true, ",");
    }

    public MBeanFeatureInfoStringifierOptions(boolean includeDescription, String arrayDelimiter)
    {
        mIncludeDescription = includeDescription;
        mArrayDelimiter = arrayDelimiter;
    }

}
