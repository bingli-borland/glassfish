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

import com.astra.enterprise.config.support.AnLingXinDocument;
import com.astra.enterprise.config.support.DomainXml;
import com.astra.enterprise.internal.api.*;
import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.config.DomDocument;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/**
 * Subclass of domain.xml loader service to ensure that hk2 threads have access
 * to the common class loader classes.
 *
 * @author Jerome Dochez
 */
@Service
public class ALXDomainXml extends DomainXml {

    /**
     * Returns the DomDocument implementation used to create config beans and persist
     * the DOM tree.
     *
     * @return an instance of a DomDocument (or subclass)
     */
    protected DomDocument getDomDocument() {
        return new AnLingXinDocument(habitat,
                    Executors.newCachedThreadPool(new ThreadFactory() {

                        public Thread newThread(Runnable r) {
                            Thread t = Executors.defaultThreadFactory().newThread(r);
                            t.setDaemon(true);
                            t.setContextClassLoader(habitat.<ServerContext>getService(ServerContext.class).getCommonClassLoader());
                            return t;
                        }

                    }));
    }    
}
