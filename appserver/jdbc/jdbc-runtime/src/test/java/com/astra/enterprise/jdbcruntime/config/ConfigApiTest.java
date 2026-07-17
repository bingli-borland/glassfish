/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.jdbcruntime.config;

import com.astra.enterprise.config.support.GlassFishDocument;
import org.glassfish.hk2.api.ServiceLocator;
import org.jvnet.hk2.config.DomDocument;
import org.junit.Ignore;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/**
 * User: Jerome Dochez
 * Date: Mar 25, 2008
 * Time: 12:38:30 PM
 */
public abstract class ConfigApiTest extends com.astra.enterprise.tests.utils.ConfigApiTest {

    @Override
    public DomDocument getDocument(ServiceLocator habitat) {
        DomDocument doc = habitat.getService(GlassFishDocument.class);
        if (doc==null) {
            return new GlassFishDocument(habitat, Executors.newCachedThreadPool(new ThreadFactory() {

                        public Thread newThread(Runnable r) {
                            Thread t = Executors.defaultThreadFactory().newThread(r);
                            t.setDaemon(true);
                            return t;
                        }

                    }));
        }
        return doc;
    }
}
