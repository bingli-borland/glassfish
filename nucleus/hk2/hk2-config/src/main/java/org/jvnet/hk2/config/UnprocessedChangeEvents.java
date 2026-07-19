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

import java.lang.StringBuffer;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

/**
 * Collects change events that could not be processed.
 * Other fields might be added in the future.
 */
public final class UnprocessedChangeEvents {
    private final List<UnprocessedChangeEvent>   mUnprocessed;

    public UnprocessedChangeEvents( final List<UnprocessedChangeEvent> unprocessed ) {
        mUnprocessed = unprocessed;
    }
    
    public UnprocessedChangeEvents( final UnprocessedChangeEvent single ) {
        mUnprocessed = new ArrayList<UnprocessedChangeEvent>();
        mUnprocessed.add(single);
    }

    UnprocessedChangeEvents() {
        mUnprocessed = new ArrayList<UnprocessedChangeEvent>();
    }
    
    void addEvents(Collection<UnprocessedChangeEvent> events) {
        mUnprocessed.addAll(events);
    }

    public List<UnprocessedChangeEvent> getUnprocessed() { return mUnprocessed;}
    
    public int size() { return mUnprocessed == null ? 0 : mUnprocessed.size(); }
    
    public String toString() {
        StringBuffer result = new StringBuffer("UnprocessedChangeEvents: " + size());
        if ( size() != 0 ) {
            result.append(" {");
            for( final UnprocessedChangeEvent e : mUnprocessed )
            {
                result.append(e).append(", ");
            }
            result.append("}");
        }
        return result.toString();
    }
}
