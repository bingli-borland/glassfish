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

import com.astra.enterprise.admin.amx.util.stringifier.ArrayStringifier;
import com.astra.enterprise.admin.amx.util.stringifier.Stringifier;

import javax.management.MBeanAttributeInfo;
import javax.management.MBeanConstructorInfo;
import javax.management.MBeanInfo;
import javax.management.MBeanNotificationInfo;
import javax.management.MBeanOperationInfo;

public class MBeanInfoStringifier extends MBeanFeatureInfoStringifier implements Stringifier
{
    public static final MBeanInfoStringifier DEFAULT = new MBeanInfoStringifier();

    public MBeanInfoStringifier()
    {
        super();
    }

    public MBeanInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        super(options);
    }

    private String stringifyArray(Object[] a, Stringifier stringifier)
    {
        String temp = "";

        if (a.length != 0)
        {
            temp = "\n" + ArrayStringifier.stringify(a, "\n", stringifier);
        }
        return (temp);
    }

    // subclass may override
    MBeanAttributeInfoStringifier getMBeanAttributeInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        return (new MBeanAttributeInfoStringifier(options));
    }

    // subclass may override
    MBeanOperationInfoStringifier getMBeanOperationInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        return (new MBeanOperationInfoStringifier(options));
    }

    // subclass may override
    MBeanConstructorInfoStringifier getMBeanConstructorInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        return (new MBeanConstructorInfoStringifier(options));
    }

    // subclass may override
    MBeanNotificationInfoStringifier getMBeanNotificationInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        return (new MBeanNotificationInfoStringifier(options));
    }

    public String stringify(Object o)
    {
        String result = "";
        final MBeanInfo info = (MBeanInfo) o;

        final MBeanOperationInfo[] operations = info.getOperations();
        final MBeanAttributeInfo[] attributes = info.getAttributes();
        final MBeanConstructorInfo[] constructors = info.getConstructors();
        final MBeanNotificationInfo[] notifications = info.getNotifications();
        final String description = info.getDescription();

        result = "Summary: " +
                 operations.length + " operations, " +
                 attributes.length + " attributes, " +
                 constructors.length + " constructors, " +
                 notifications.length + " notifications" +
                 (description == null ? "" : ", \"" + description + "\"");

        final MBeanFeatureInfoStringifierOptions options =
                new MBeanFeatureInfoStringifierOptions(true, ",");

        // Do formal terms like "Attributes" need to be I18n?
        // Probabably not as they are part of a specification.
        result = result + "\n\n- Attributes -" +
                 stringifyArray(attributes, getMBeanAttributeInfoStringifier(options));

        result = result + "\n\n- Operations -" +
                 stringifyArray(operations, getMBeanOperationInfoStringifier(options));

        result = result + "\n\n- Constructors -" +
                 stringifyArray(constructors, getMBeanConstructorInfoStringifier(options));

        result = result + "\n\n- Notifications -" +
                 stringifyArray(notifications, getMBeanNotificationInfoStringifier(options));

        return (result);

    }

}





