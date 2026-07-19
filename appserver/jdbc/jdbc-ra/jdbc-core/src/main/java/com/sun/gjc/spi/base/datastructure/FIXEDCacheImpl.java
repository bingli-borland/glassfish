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
import com.sun.gjc.spi.base.PreparedStatementWrapper;
import com.astra.enterprise.resourcebase.resources.api.PoolInfo;

/**
 * This ia a FIXED size cache implementation.
 * <p/>
 * If the cache is full the statement is not added to the cache.
 *
 * @author Shalini M
 */

public class FIXEDCacheImpl extends LRUCacheImpl {

    public FIXEDCacheImpl(PoolInfo poolInfo, int maxSize) {
        super(poolInfo, maxSize);
    }

    @Override
    public void addToCache(CacheObjectKey key, Object o, boolean force) {
        if (getSize() >= getMaxSize()) {
            if (o instanceof PreparedStatementWrapper) {
                ((PreparedStatementWrapper) o).setCached(false);
            }
        } else {
            super.addToCache(key, o, force);
        }
    }
}
