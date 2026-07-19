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

import javax.management.NotificationFilter;
import javax.management.NotificationListener;

/**
A immutable 3-tuple for tracking this stuff
 */
public class NotificationListenerInfo
{
    private final NotificationListener mListener;

    private final NotificationFilter mFilter;

    private final Object mHandback;

    public NotificationListenerInfo(
            NotificationListener listener,
            NotificationFilter filter,
            Object handback)
    {
        mListener = listener;
        mFilter = filter;
        mHandback = handback;
    }

    public NotificationListener getListener()
    {
        return mListener;
    }

    public NotificationFilter getFilter()
    {
        return mFilter;
    }

    public Object getHandback()
    {
        return mHandback;
    }

}
