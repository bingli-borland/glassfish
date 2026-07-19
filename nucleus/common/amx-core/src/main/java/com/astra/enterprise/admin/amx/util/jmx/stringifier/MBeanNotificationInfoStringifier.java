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

import javax.management.MBeanNotificationInfo;

public class MBeanNotificationInfoStringifier
        extends MBeanFeatureInfoStringifier implements Stringifier
{
    public final static MBeanNotificationInfoStringifier DEFAULT = new MBeanNotificationInfoStringifier();

    public MBeanNotificationInfoStringifier()
    {
        super();
    }

    public MBeanNotificationInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        super(options);
    }

    public static String toString( final MBeanNotificationInfo info )
    {
        return DEFAULT.stringify(info);
    }
    
    public String stringify(Object o)
    {
        final MBeanNotificationInfo notif = (MBeanNotificationInfo) o;

        String result = notif.getName() + ":";

        final String[] notifTypes = notif.getNotifTypes();
        result = result + ArrayStringifier.stringify(notifTypes, mOptions.mArrayDelimiter);

        if (mOptions.mIncludeDescription)
        {
            result = result + ",\"" + notif.getDescription() + "\"";
        }


        return (result);
    }

}
