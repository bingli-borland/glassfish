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


package com.astra.enterprise.concurrent.runtime.deployer;

import com.astra.enterprise.concurrent.config.ManagedThreadFactory;

/**
 * Contains configuration information for a ManagedThreadFactory object
 */
public class ManagedThreadFactoryConfig extends BaseConfig {

    private int threadPriority;

    public ManagedThreadFactoryConfig(ManagedThreadFactory config) {
        super(config.getJndiName(), config.getContextInfo(), config.getContextInfoEnabled());
        threadPriority = parseInt(config.getThreadPriority(), Thread.NORM_PRIORITY);
    }

    public int getThreadPriority() {
        return threadPriority;
    }

    public TYPE getType() {
        return TYPE.MANAGED_THREAD_FACTORY;
    }
}
