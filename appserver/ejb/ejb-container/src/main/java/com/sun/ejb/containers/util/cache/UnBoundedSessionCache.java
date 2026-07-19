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


package com.sun.ejb.containers.util.cache;

import com.sun.ejb.containers.StatefulSessionContainer;

import java.util.*;
import java.util.logging.*;
import com.sun.logging.*;

import java.util.TimerTask;
import com.sun.logging.*;

public class UnBoundedSessionCache
	extends LruSessionCache
{

    public UnBoundedSessionCache(String cacheName, 
                                 StatefulSessionContainer container, 
                                 int cacheIdleTime, int removalTime) {
        super(cacheName, container, cacheIdleTime, removalTime);
        threshold = Integer.MAX_VALUE;
    }
    
    
    protected boolean isThresholdReached() {
        return false;
    }
    
    protected CacheItem trimLru() {
        threshold *= 2;
        return null;
    }

}
