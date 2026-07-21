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


package com.sun.enterprise.universal.glassfish;

import com.sun.enterprise.universal.collections.CollectionUtils;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * A replacement for System Properties
 * This is designed so that each instance in a shared JVM can have its own
 * System Properties.
 * @author bnevins
 */
public final class AstraSystemImpl {
    /**
     * Get the AstraSystemImpl Properties
     * @return a snapshot copy of the current Properties
     */
    public final Map<String,String> getProperties()
    {
        return Collections.unmodifiableMap(props);
    }
    
    /**
     * Get a GF System Property
     * @param key the name of the property
     * @return the value of the property
     */
    public final String getProperty(String key)
    {
        return props.get(key);
    }

    /**
     * Set a GF System Property, null is acceptable for the name and/or value.
     * @param key the name of the property
     * @param value the value of the property
     */
    public final void setProperty(String key, String value)
    {
        props.put(key, value);
    }
    
    public AstraSystemImpl() {
    }
    
    // initial props copy java.lang.System Properties
    private final ConcurrentMap<String,String> props = new ConcurrentHashMap<String, String>(
            CollectionUtils.propertiesToStringMap(System.getProperties()));
}
