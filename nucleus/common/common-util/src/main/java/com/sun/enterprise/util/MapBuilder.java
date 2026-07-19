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


package com.sun.enterprise.util;

import java.util.Map;
import java.util.HashMap;

/**
 * Convenience class for building a literal map.
 *
 * <p>
 * The method follows the fluent API pattern.
 *
 * @author Kohsuke Kawaguchi
 */
public class MapBuilder<K,V> {
    private final Map<K,V> map;

    public MapBuilder(Map<K,V> map) {
        this.map = map;
    }

    public MapBuilder() {
        this.map = new HashMap<K,V>();
    }

    public MapBuilder<K,V> put(K k,V v) {
        map.put(k,v);
        return this;
    }

    /**
     * Returns the fully constructed map.
     */
    public Map<K,V> build() {
        return map;
    }
}
