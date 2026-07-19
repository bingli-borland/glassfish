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
 * SqlTableIndex.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.generator;

/**
 */
public class TableIndex extends Object {
    private int index;

    public TableIndex(int index) {
        this.index = index;
    }

    public int intValue() {
        return index;
    }

    public String toString() {
        return Integer.toString(index);
    }

    public void setValue(int index) {
        this.index = index;
    }
}
