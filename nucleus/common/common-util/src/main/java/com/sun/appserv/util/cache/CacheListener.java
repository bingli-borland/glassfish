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


package com.sun.appserv.util.cache;

/**
 * CacheListener
 * Generic cache listener interface
 */
public interface CacheListener {

    /**
     * an cached value is trimmed (to prevent cache overflow)
     * @param key lookup key
     * @param value value of the cached entity
     */
    public void trimEvent(Object key, Object value);
}   
