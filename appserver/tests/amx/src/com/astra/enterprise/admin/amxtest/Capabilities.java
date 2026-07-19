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


package com.astra.enterprise.admin.amxtest;


import java.util.Collections;
import java.util.HashMap;
import java.util.Map;


/**
 */
public final class Capabilities {
    private final HashMap<String, Object> mItems;

    public static final String OFFLINE_KEY = "Offline";

    public Capabilities() {
        mItems = new HashMap<String, Object>();
    }

    public Capabilities(final Object[] pairs) {
        this();
        for (int i = 0; i < pairs.length; i += 2) {
            add((String) pairs[i], pairs[i + 1]);
        }
    }

    public Map<String, Object>
    getAll() {
        return Collections.unmodifiableMap(mItems);
    }


    public boolean getOfflineCapable() {
        return "true".equals("" + mItems.get(OFFLINE_KEY));
    }

    public void setOfflineCapable(boolean value) {
        add(OFFLINE_KEY, "" + value);
    }

    public void
    add(
            final String key,
            final Object value) {
        assert (!mItems.containsKey(key));
        mItems.put(key, value);
    }
};
















