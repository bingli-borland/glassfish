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


package com.sun.gjc.spi.base.datastructure;

import com.sun.gjc.spi.base.CacheObjectKey;

/**
 *
 * @author Shalini M
 */
public class SynchronizedCache implements Cache {
    private Cache cacheImpl;

    public synchronized Object checkAndUpdateCache(CacheObjectKey key) {
        return cacheImpl.checkAndUpdateCache(key);
    }

    public synchronized void addToCache(CacheObjectKey key, Object entry, boolean force) {
        cacheImpl.addToCache(key, entry, force);
    }

    public synchronized void clearCache() {
        cacheImpl.clearCache();
    }

    public synchronized void purge() {
        cacheImpl.purge();
    }

    public synchronized int getSize() {
        return cacheImpl.getSize();
    }

    public boolean isSynchronized() {
        return true;
    }

    public SynchronizedCache(Cache cacheImpl) {
        this.cacheImpl = cacheImpl;
    }

    public void flushCache() {
        cacheImpl.flushCache();
    }

    public void purge(Object entry) {
        cacheImpl.purge(entry);
    }
}
