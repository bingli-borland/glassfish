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

import com.astra.enterprise.admin.amx.util.stringifier.StringifierRegistry;

import javax.management.*;
import javax.management.modelmbean.ModelMBeanAttributeInfo;
import javax.management.modelmbean.ModelMBeanConstructorInfo;
import javax.management.modelmbean.ModelMBeanInfo;
import javax.management.modelmbean.ModelMBeanNotificationInfo;
import javax.management.modelmbean.ModelMBeanOperationInfo;
import javax.management.openmbean.CompositeData;
import javax.management.openmbean.CompositeDataSupport;
import javax.management.openmbean.TabularData;
import javax.management.openmbean.TabularDataSupport;

/**
Registers all included stringifiers with the default registry.
 */
public class StringifierRegistryIniter extends com.astra.enterprise.admin.amx.util.stringifier.StringifierRegistryIniterImpl
{
    public StringifierRegistryIniter(StringifierRegistry registry)
    {
        super(registry);

        add(ObjectName.class, ObjectNameStringifier.DEFAULT);
        add(MBeanInfo.class, MBeanInfoStringifier.DEFAULT);
        add(ModelMBeanInfo.class, ModelMBeanInfoStringifier.DEFAULT);

        add(MBeanOperationInfo.class, MBeanOperationInfoStringifier.DEFAULT);
        add(ModelMBeanOperationInfo.class, ModelMBeanOperationInfoStringifier.DEFAULT);

        add(MBeanAttributeInfo.class, MBeanAttributeInfoStringifier.DEFAULT);
        add(ModelMBeanAttributeInfo.class, ModelMBeanAttributeInfoStringifier.DEFAULT);

        add(MBeanParameterInfo.class, MBeanParameterInfoStringifier.DEFAULT);

        add(MBeanNotificationInfo.class, MBeanNotificationInfoStringifier.DEFAULT);
        add(ModelMBeanNotificationInfo.class, ModelMBeanNotificationInfoStringifier.DEFAULT);

        add(MBeanConstructorInfo.class, MBeanConstructorInfoStringifier.DEFAULT);
        add(ModelMBeanConstructorInfo.class, ModelMBeanConstructorInfoStringifier.DEFAULT);

        add(Attribute.class, AttributeStringifier.DEFAULT);
        add(AttributeList.class, AttributeListStringifier.DEFAULT);

        add(Notification.class, NotificationStringifier.DEFAULT);
        add(AttributeChangeNotification.class, AttributeChangeNotificationStringifier.DEFAULT);
        add(MBeanServerNotification.class, MBeanServerNotificationStringifier.DEFAULT);


        add(CompositeData.class, CompositeDataStringifier.DEFAULT);
        add(CompositeDataSupport.class, CompositeDataStringifier.DEFAULT);
        add(TabularData.class, TabularDataStringifier.DEFAULT);
        add(TabularDataSupport.class, TabularDataStringifier.DEFAULT);
    }

}



