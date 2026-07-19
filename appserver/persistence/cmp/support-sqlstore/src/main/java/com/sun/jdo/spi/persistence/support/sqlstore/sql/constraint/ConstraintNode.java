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
 * ConstraintNode.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.constraint;


/**
 */
public class ConstraintNode extends Object {
    public static final int PROP_FALSE = 0;

    public static final int PROP_TRUE = 1;

    public static final int PROP_UNKNOWN = -1;

    public int hasProperty(int propertyKey) {
        return PROP_UNKNOWN;
    }
}
