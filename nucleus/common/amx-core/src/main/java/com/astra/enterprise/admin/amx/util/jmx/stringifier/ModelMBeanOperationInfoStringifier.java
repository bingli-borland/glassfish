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

public class ModelMBeanOperationInfoStringifier
        extends MBeanOperationInfoStringifier
{
    public static final ModelMBeanOperationInfoStringifier DEFAULT = new ModelMBeanOperationInfoStringifier();

    public ModelMBeanOperationInfoStringifier()
    {
        super();
    }

    public ModelMBeanOperationInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        super(options);
    }
}
