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


package com.sun.gjc.util;

import java.util.TimerTask;

/**
 * Sql Tracing Timer task used to preform a purgeEntries of the cache of objects
 * maintained by the sql tracing mechanism.
 *
 * @author Shalini M
 */
public class SQLTraceTimerTask extends TimerTask {

    private SQLTraceCache cache;

    SQLTraceTimerTask(SQLTraceCache cache) {
        this.cache = cache;
    }

    /**
     * Sql Tracing timer task to clean up the sql trace cache
     */
    @Override
    public void run() {
        //Redirecting the purge operation of the cache to the cache factory
        cache.purgeEntries();
    }

}
