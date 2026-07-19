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


package org.jvnet.hk2.config;

import org.jvnet.hk2.config.provider.internal.Creator;

import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/**
 * {@link org.jvnet.hk2.component.Creator} that returns a typed proxy to {@link Dom}.
 *
 * @author Kohsuke Kawaguchi
 */
@SuppressWarnings("unchecked")
final class DomProxyCreator<T extends ConfigBeanProxy> implements Creator<T> {
    private final Class<? extends T> type;
    
    private final Dom dom;

    private volatile T proxyInstance;

    public DomProxyCreator(Class<T> type, Dom dom) {
        this.type = type;
        this.dom = dom;
    }

    public T create() {
        if (proxyInstance == null) {
            synchronized (this) {
                if (proxyInstance == null) {
                    proxyInstance = (T) dom.createProxy((Class<ConfigBeanProxy>) type);
                }
            }
        }

        return proxyInstance;
    }
}

