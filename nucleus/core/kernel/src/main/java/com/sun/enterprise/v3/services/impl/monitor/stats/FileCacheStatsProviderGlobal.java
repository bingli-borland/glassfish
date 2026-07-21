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


package com.sun.enterprise.v3.services.impl.monitor.stats;

import org.glassfish.external.probe.provider.annotations.ProbeListener;
import org.glassfish.external.probe.provider.annotations.ProbeParam;
import org.glassfish.gmbal.AMXMetadata;
import org.glassfish.gmbal.Description;
import org.glassfish.gmbal.ManagedObject;

/**
 * Server wide File cache statistics
 * 
 * @author Amy Roh
 */
@AMXMetadata(type="file-cache-mon", group="monitoring")
@ManagedObject
@Description("File Cache Statistics")
public class FileCacheStatsProviderGlobal extends FileCacheStatsProvider {
    
    public FileCacheStatsProviderGlobal(String name) {
        super(name);
    }

    @ProbeListener("astra:kernel:file-cache:countHitEvent")
    public void countHitEvent(@ProbeParam("fileCacheName") String fileCacheName) {
        hitsCount.increment();
    }

    @ProbeListener("astra:kernel:file-cache:countMissEvent")
    public void countMissEvent(@ProbeParam("fileCacheName") String fileCacheName) {
        missesCount.increment();
    }

    @ProbeListener("astra:kernel:file-cache:countInfoHitEvent")
    public void countInfoHitEvent(@ProbeParam("fileCacheName") String fileCacheName) {
        infoHitsCount.increment();
    }

    @ProbeListener("astra:kernel:file-cache:countInfoMissEvent")
    public void countInfoMissEvent(@ProbeParam("fileCacheName") String fileCacheName) {
        infoMissesCount.increment();
    }

    @ProbeListener("astra:kernel:file-cache:countContentHitEvent")
    public void countContentHitEvent(@ProbeParam("fileCacheName") String fileCacheName) {
        contentHitsCount.increment();
    }

    @ProbeListener("astra:kernel:file-cache:countContentMissEvent")
    public void countContentMissEvent(@ProbeParam("fileCacheName") String fileCacheName) {
        contentMissesCount.increment();
    }

    @ProbeListener("astra:kernel:file-cache:incOpenCacheEntriesEvent")
    public void incOpenCacheEntriesEvent(@ProbeParam("fileCacheName") String fileCacheName) {
        openCacheEntriesCount.increment();
    }

    @ProbeListener("astra:kernel:file-cache:decOpenCacheEntriesEvent")
    public void decOpenCacheEntriesEvent(@ProbeParam("fileCacheName") String fileCacheName) {
        openCacheEntriesCount.decrement();
    }

    @ProbeListener("astra:kernel:file-cache:addHeapSizeEvent")
    public void addHeapSizeEvent(@ProbeParam("fileCacheName") String fileCacheName,
            @ProbeParam("size") long size) {
        final long newSize = heapSize.addAndGet(size);
        for(;;) {
            final long maxSize = maxHeapSize.get();
            if (newSize > maxSize) {
                if (maxHeapSize.compareAndSet(maxSize, newSize)) {
                    break;
                }
            } else {
                break;
            }
        }
    }

    @ProbeListener("astra:kernel:file-cache:subHeapSizeEvent")
    public void subHeapSizeEvent(@ProbeParam("fileCacheName") String fileCacheName,
            @ProbeParam("size") long size) {
        heapSize.addAndGet(-size);
    }

    @ProbeListener("astra:kernel:file-cache:addMappedMemorySizeEvent")
    public void addMappedMemorySizeEvent(
            @ProbeParam("fileCacheName") String fileCacheName,
            @ProbeParam("size") long size) {
        final long newSize = mappedMemorySize.addAndGet(size);
        for(;;) {
            final long maxMemSize = maxMappedMemorySize.get();
            if (newSize > maxMemSize) {
                if (maxMappedMemorySize.compareAndSet(maxMemSize, newSize)) {
                    break;
                }
            } else {
                break;
            }
        }
    }

    @ProbeListener("astra:kernel:file-cache:subMappedMemorySizeEvent")
    public void subMappedMemorySizeEvent(
            @ProbeParam("fileCacheName") String fileCacheName,
            @ProbeParam("size") long size) {
        mappedMemorySize.addAndGet(-size);
    }    
}
