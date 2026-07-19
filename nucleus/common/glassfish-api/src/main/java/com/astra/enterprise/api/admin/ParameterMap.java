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


package com.astra.enterprise.api.admin;

import org.jvnet.hk2.component.MultiMap;

/**
 * A map from parameter name to a list of parameter values.
 * (Really just a more convenient name for MultiMap.)
 */
public class ParameterMap extends MultiMap<String, String> {
    /**
     * Creates an empty ParameterMap.
     */
    public ParameterMap() {
        super();
    }

    /**
     * Copy constructor.
     */
    public ParameterMap(ParameterMap base) {
        super(base);
    }

    /**
     * Fluent API for adding parameters to the map.
     * @param k
     * @param v
     * @return ParameterMap
     */
    public ParameterMap insert(String k, String v) {
        add(k, v);
        return this;
    }
}
