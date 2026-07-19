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


package com.sun.enterprise.management.support;


import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

/**
    See also com.sun.enterprise.management.support.SystemInfoImpl
    
    @see com.sun.appserv.management.base.SystemInfo
    @see com.sun.enterprise.management.support.SystemInfoImpl
 */
public final class SystemInfoData {
    private static final SystemInfoData INSTANCE = new SystemInfoData();
    
    private final Map<String,Long>      mPerformanceMillis;
    private final Map<String,Long>      mUnmodifiablePerformanceMillis;
    
    private SystemInfoData() {
        mPerformanceMillis  = Collections.synchronizedMap( new HashMap<String,Long>() );
        mUnmodifiablePerformanceMillis  = Collections.unmodifiableMap( mPerformanceMillis );
    }
    
        public static SystemInfoData
    getInstance() {
        return INSTANCE;
    }
    
    /**
        Add a performance metric.
     */
        public synchronized void
    addPerformanceMillis( final String name, final long millis ) {
        if ( mPerformanceMillis.containsKey( name ) ) {
            throw new IllegalStateException();
        }
        mPerformanceMillis.put( name, millis );
    }
    
    /**
       @return unmodifiable Map of performance data
     */
        public Map<String,Long>
    getPerformanceMillis() {
        return mUnmodifiablePerformanceMillis;
    }
}

