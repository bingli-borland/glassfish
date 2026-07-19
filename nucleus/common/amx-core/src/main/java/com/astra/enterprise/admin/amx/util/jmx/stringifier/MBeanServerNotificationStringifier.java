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

import javax.management.MBeanServerNotification;

public class MBeanServerNotificationStringifier
        extends NotificationStringifier 
{
    public static final MBeanServerNotificationStringifier DEFAULT =
            new MBeanServerNotificationStringifier();

    public MBeanServerNotificationStringifier()
    {
        super();
    }

    public MBeanServerNotificationStringifier(Options options)
    {
        super(options);
    }

    @Override
    public String stringify(Object o)
    {
        final MBeanServerNotification notif = (MBeanServerNotification) o;

        final StringBuffer b = super._stringify(notif);
        append(b, "");

        append(b, "registered MBean: " + notif.getMBeanName());

        return (b.toString());
    }

}



















