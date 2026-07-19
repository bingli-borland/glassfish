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


package com.astra.enterprise.admin.amx.base;

import org.glassfish.external.arc.Stability;
import org.glassfish.external.arc.Taxonomy;

/**
Provide information about who's listening.
 */
@Taxonomy(stability = Stability.UNCOMMITTED)
public interface ListenerInfo
{
    /**
    Get the number of listeners which are listening for the
    specified type of Notification.  If there are anonymous listeners (those
    that have no filter or a non-standard filter) then this routine will
    return the value 1.

    @param notificationType  any Notification type, should usually be one advertised via MBeanInfo
    @return count of listeners
     */
    public int getNotificationTypeListenerCount(final String notificationType);

    /**
    Get the total number of listeners listening for anything.

    @return count of listeners
     */
    public int getListenerCount();

}
