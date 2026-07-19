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


/*
 * PersistenceWrapper.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore;


// This is a thin wrapper for Persistent class

public class PersistenceWrapper {
    public static final int IN_USE = 1;
    public static final int NOT_IN_USE = 2;
    public static final int DELETED = 3;

    // flags that indicate if all Persistent objects
    // in use for this primary key object, how many copies
    // of the instance exist (inUse > 0), and if any one of
    // them has been deleted (state == DELETED)
    private int state = 0;
    private int inUse = 0;

    // Persistent object itself
    private Object persistent = null;

    public void setState(int newstate) {
        this.state = newstate;
    }

    public int getState() {
        return state;
    }

    public void addInUse() {
        inUse++;
    }

    public int removeInUse() {
        if (inUse > 0) {
            inUse--;
        }
        return inUse;
    }

    public int getInUse() {
        return inUse;
    }

    public void setPersistent(Object newobject) {
        persistent = newobject;
    }

    public Object getPersistent() {
        return persistent;
    }

}
