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


package com.sun.enterprise.admin.util;

import java.util.Iterator;

/**
 *
 * @author tjquinn
 */
/**
 * Iterates through the initially specified class and its ancestors.
 */
public class ClassLineageIterator implements Iterator<Class> {
    private Class c;

    ClassLineageIterator(final Class c) {
        this.c = c;
    }

    @Override
    public boolean hasNext() {
        return c != null;
    }

    @Override
    public Class<?> next() {
        final Class result = c;
        c = c.getSuperclass();
        return result;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
    
}
