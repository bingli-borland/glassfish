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

public class ModelMBeanInfoStringifier extends MBeanInfoStringifier
{
    public static final ModelMBeanInfoStringifier DEFAULT = new ModelMBeanInfoStringifier();

    public ModelMBeanInfoStringifier()
    {
        super();
    }

    public ModelMBeanInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        super(options);
    }

    // subclass may override
    @Override
    MBeanAttributeInfoStringifier getMBeanAttributeInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        return (new ModelMBeanAttributeInfoStringifier(options));
    }

    // subclass may override
    @Override
    MBeanOperationInfoStringifier getMBeanOperationInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        return (new ModelMBeanOperationInfoStringifier(options));
    }

    // subclass may override
    @Override
    MBeanConstructorInfoStringifier getMBeanConstructorInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        return (new ModelMBeanConstructorInfoStringifier(options));
    }

    // subclass may override
    @Override
    MBeanNotificationInfoStringifier getMBeanNotificationInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        return (new ModelMBeanNotificationInfoStringifier(options));
    }

}





