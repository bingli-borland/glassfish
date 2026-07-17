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

public class ModelMBeanConstructorInfoStringifier
        extends MBeanConstructorInfoStringifier
{
    public static final MBeanConstructorInfoStringifier DEFAULT =
            new MBeanConstructorInfoStringifier();

    public ModelMBeanConstructorInfoStringifier()
    {
        super();
    }

    public ModelMBeanConstructorInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        super(options);
    }

}
