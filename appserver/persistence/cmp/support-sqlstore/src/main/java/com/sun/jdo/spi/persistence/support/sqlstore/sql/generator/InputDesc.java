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
 * SqlQuerySelectStatement.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.generator;

import java.util.ArrayList;

/**
 */
public class InputDesc extends Object {
    //
    // array of InputValue
    //
    public ArrayList values;

    public InputDesc() {
        super();
        values = new ArrayList();
    }
}
