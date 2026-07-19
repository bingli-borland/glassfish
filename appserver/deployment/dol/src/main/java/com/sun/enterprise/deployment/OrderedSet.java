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


package com.sun.enterprise.deployment;

import java.util.Collection;
import java.util.Set;
import java.util.Vector;

/**
 * I am an ordered collection that does not allow duplicates.
 *
 * @author Danny Coward
 */

public class OrderedSet<T> extends Vector<T> implements Set<T> { // FIXME by srini - can we instead change the usage to be TreeSet based?

    /**
     * Construct an empty collection.
     */
    public OrderedSet() {
    }

    /**
     * Construct an ordered set from the given collection.
     */
    public OrderedSet(Collection<T> c) {
        this();
        this.addAll(c);
    }

    /**
     * Add the given object to the Set if it is not equal (equals()) to
     * an element already in the set.
     */
    public boolean add(T o) {
        if (o != null && !this.contains(o)) {
            return super.add(o);
        }
        return false;
    }

    /**
     * Add all the elements in the given set that are not already
     * in this ordered set.
     */
    public boolean addAll(Collection<? extends T> c) {
        boolean setChanged = false;
        if (c != null) {
            for (T o : c) {
                if (add(o)) {
                    setChanged = true;
                }
            }
	    }
	    return setChanged;
	}	
}
