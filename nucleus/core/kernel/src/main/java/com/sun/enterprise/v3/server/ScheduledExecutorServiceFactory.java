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


package com.sun.enterprise.v3.server;

import org.glassfish.hk2.api.Factory;
import org.jvnet.hk2.annotations.Service;
import java.util.concurrent.ThreadFactory;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Executors;

/**
 * Factory to create the scheduled executor service
 * 
 * @author Jerome Dochez
 */
@Service
public class ScheduledExecutorServiceFactory implements Factory<ScheduledExecutorService> {

    /* (non-Javadoc)
     * @see org.glassfish.hk2.api.Factory#provide()
     */
    @Override
    public ScheduledExecutorService provide() {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
            public Thread newThread(Runnable r) {
                    Thread t = Executors.defaultThreadFactory().newThread(r);
                    t.setDaemon(true);
                    return t;
                }
            }
            );
    }

    /* (non-Javadoc)
     * @see org.glassfish.hk2.api.Factory#dispose(java.lang.Object)
     */
    @Override
    public void dispose(ScheduledExecutorService instance) {
        // TODO Auto-generated method stub
        
    }
}
