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
 * ConstraintSubquery.java
 *
 * Create on Feb 22, 2001
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.constraint;

import com.sun.jdo.spi.persistence.support.sqlstore.sql.generator.QueryPlan;

/**
 */
public class ConstraintSubquery extends ConstraintOperation {
    /**
     * SqlQueryPlan for the subquery.
     */
    public QueryPlan plan;
}
