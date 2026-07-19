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


package org.jvnet.hk2.config;

import java.beans.PropertyChangeEvent;

/**
    Carries the PropertyChangeEvent and the reason it could not be processed.
 */
public final class UnprocessedChangeEvent {
    final PropertyChangeEvent mEvent;
    final String              mReason;
    final long                mWhen;

    public UnprocessedChangeEvent(final PropertyChangeEvent event, final String reason ) {
        mEvent  = event;
        mReason = reason;
        mWhen = System.currentTimeMillis();
    }
    public String getReason()             { return mReason; }
    public PropertyChangeEvent getEvent() { return mEvent; }
    public long getWhen()                 { return mWhen; }
    
    
    private static String toString( final PropertyChangeEvent e ) {
        return "PropertyName=" + e.getPropertyName() + ", OldValue = " + e.getOldValue() +
            ", NewValue = " + e.getNewValue() + ", Source = " + e.getSource();
    }
    
    public String toString() {
        return "UnprocessedChangeEvent{" + toString(mEvent) +
                "}, reason = " + mReason +
                ", when = " + getWhen(); 
    }
}
