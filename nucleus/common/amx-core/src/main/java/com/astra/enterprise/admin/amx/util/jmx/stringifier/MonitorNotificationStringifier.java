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

import javax.management.monitor.MonitorNotification;

public class MonitorNotificationStringifier extends NotificationStringifier 
{
    public static final MonitorNotificationStringifier DEFAULT =
            new MonitorNotificationStringifier();

    public MonitorNotificationStringifier()
    {
        super();
    }

    public MonitorNotificationStringifier(Options options)
    {
        super(options);
    }

    @Override
    public String stringify(Object o)
    {
        final MonitorNotification notif = (MonitorNotification) o;

        final StringBuffer b = super._stringify(notif);
        append(b, "");

        append(b, "Observed object: " + notif.getObservedObject());
        append(b, "Observed attribute: " + notif.getObservedAttribute());
        append(b, "Trigger: " + notif.getTrigger());
        append(b, "Gauge: " + notif.getDerivedGauge());

        return (b.toString());
    }

}



















