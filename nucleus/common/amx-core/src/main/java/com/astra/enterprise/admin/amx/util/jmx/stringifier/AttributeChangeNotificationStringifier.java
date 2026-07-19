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

import javax.management.AttributeChangeNotification;
import com.astra.enterprise.admin.amx.util.stringifier.SmartStringifier;

public class AttributeChangeNotificationStringifier
        extends NotificationStringifier 
{
    public static final AttributeChangeNotificationStringifier DEFAULT =
            new AttributeChangeNotificationStringifier();

    public AttributeChangeNotificationStringifier()
    {
        super();
    }

    public AttributeChangeNotificationStringifier(Options options)
    {
        super(options);
    }

    public String stringify(Object o)
    {
        final AttributeChangeNotification notif = (AttributeChangeNotification) o;

        final StringBuffer b = super._stringify(notif);
        append(b, "");

        final String attrName = notif.getAttributeName();
        final String oldValue = SmartStringifier.toString(notif.getOldValue());
        final String newValue = SmartStringifier.toString(notif.getNewValue());

        final String msg = attrName + ": " + oldValue + " => " + newValue;
        b.append(msg);

        return (b.toString());
    }

}



















