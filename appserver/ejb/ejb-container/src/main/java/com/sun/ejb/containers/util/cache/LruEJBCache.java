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

import com.sun.appserv.util.cache.Cache;
import com.sun.appserv.util.cache.CacheListener;
import com.sun.appserv.util.cache.Constants;
import com.sun.appserv.util.cache.LruCache;
import com.sun.logging.*;

import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.logging.*;
import com.astra.enterprise.ejb.LogFacade;
import org.glassfish.logging.annotation.LogMessageInfo;

/**
 * LRUCache
 * in-memory bounded cache with an LRU list
 */
public class LruEJBCache extends LruCache {

    protected static final Logger _logger  = LogFacade.getLogger();

    @LogMessageInfo(
        message = "[{0}]: trimLru(), resetting head and tail",
        level = "WARNING")
    private static final String TRIM_LRU_RESETTING_HEAD_AND_TAIL = "AS-EJB-00001";

    protected String cacheName;

    /**
     * default constructor
     */
    public LruEJBCache() { }

    @Override
    protected CacheItem trimLru(long currentTime) {

        LruCacheItem trimItem = tail;

        if (tail != head) {
            tail = trimItem.getLPrev();
            if (tail == null) {
                _logger.log(Level.WARNING, TRIM_LRU_RESETTING_HEAD_AND_TAIL, cacheName);
                // do not let the tail go past the head
                tail = head = null;
            } else {
                tail.setLNext(null);
            }
        } else {
            tail = head = null;
        }
        
        if (trimItem != null) {
            trimItem.setTrimmed(true);
            trimItem.setLPrev(null);
            trimCount++;
            listSize--;
        }

        return trimItem;
    }

    @Override
    protected CacheItem itemAdded(CacheItem item) {
        boolean wasUnbounded = isUnbounded;
        CacheItem overflow = null;

        // force not to check
        isUnbounded = false;
        try {
            overflow = super.itemAdded(item);
        } finally {
            //restore
            isUnbounded = wasUnbounded;
        }

        return overflow;
    }

    public void setCacheName(String name) {
        this.cacheName = name;
    }
}
