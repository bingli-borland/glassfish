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


package com.astra.enterprise.admin.amx.util.jmx;

import javax.management.AttributeChangeNotification;
import javax.management.Notification;
import javax.management.ObjectName;

/**
Base class for building AMX Notifications.
 */
public class AttributeChangeNotificationBuilder extends NotificationBuilder
{
    public AttributeChangeNotificationBuilder(
            final ObjectName source)
    {
        super(AttributeChangeNotification.ATTRIBUTE_CHANGE, source);
    }

    public final Notification buildNew()
    {
        throw new IllegalArgumentException();
    }

    public final Notification buildNew(
            final String key,
            final Object value)
    {
        throw new IllegalArgumentException();
    }

    public final AttributeChangeNotification buildAttributeChange(
            final String msg,
            final String attributeName,
            final String attributeType,
            final Object oldValue,
            final Object newValue)
    {
        return buildAttributeChange(msg, attributeName, attributeType, now(), oldValue, newValue);
    }

    public final AttributeChangeNotification buildAttributeChange(
            final String msg,
            final String attributeName,
            final String attributeType,
            final long when,
            final Object oldValue,
            final Object newValue)
    {
        final AttributeChangeNotification notif = new AttributeChangeNotification(
                getSource(),
                nextSequenceNumber(),
                when,
                msg,
                attributeName,
                attributeType,
                oldValue,
                newValue);

        return (notif);
    }

}





