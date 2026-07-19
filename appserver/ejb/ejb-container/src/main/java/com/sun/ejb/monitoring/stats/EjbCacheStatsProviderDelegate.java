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


package com.sun.ejb.monitoring.stats;

public interface EjbCacheStatsProviderDelegate
    extends com.sun.ejb.spi.stats.StatsProvider
{

    public int getCacheHits();

    public int getCacheMisses();

    public int getNumBeansInCache();

    public int getNumExpiredSessionsRemoved();

    public int getNumPassivationErrors();

    public int getNumPassivations();

    public int getNumPassivationSuccess();

    public int getMaxCacheSize();
}
