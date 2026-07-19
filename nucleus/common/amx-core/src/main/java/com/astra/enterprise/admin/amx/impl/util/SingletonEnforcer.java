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


package com.astra.enterprise.admin.amx.impl.util;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
Enforce singleton semantics: if an item already exists, an Error is thrown.
Otherwise it is recorded for future checks.  This facility exists because of 
ugly framework requirements for singletons to offer public constructors, which can allow
more than one instance of a class to be instantiated.
 */
public final class SingletonEnforcer {

    private static final ConcurrentMap<Class<?>, Object> mItems = new ConcurrentHashMap<Class<?>, Object>();

    private SingletonEnforcer() {
    }

    public static <T> T get(final Class<T> theClass) {
        return theClass.cast(mItems.get(theClass));
    }

    public static void register(final Class<?> theClass, final Object theInstance) {
        if (mItems.putIfAbsent(theClass, theInstance) != null) {
            throw new IllegalArgumentException("Illegal to register more than one instance of " + theClass.getName());
        }
    }

    public static void deregister(final Class<?> theClass, final Object theInstance) {
        if (!mItems.remove(theClass, theInstance)) {
            throw new IllegalArgumentException("Cannot deregister the instance of " + theClass.getName());
        }
    }
}

