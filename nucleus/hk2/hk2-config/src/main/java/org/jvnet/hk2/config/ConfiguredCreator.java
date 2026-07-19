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

/**
 * {@link Creator} decorator that uses {@link ConfigInjector} to set values to objects
 * that are created.
 *
 * @author Kohsuke Kawaguchi
 */
class ConfiguredCreator<T> implements Creator<T> {
    private final Creator<T> core;
    private final Dom dom;

    public ConfiguredCreator(Creator<T> core, Dom dom) {
        this.core = core;
        this.dom = dom;
    }

    public T create() {
        T retVal = core.create();
        initialize(retVal);
        return retVal;
    }

    private void initialize(T t) {
        injectConfig(t);
    }

    private void injectConfig(T t) {
        dom.inject(t);
    }
}
