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
 * ConstraintFieldDesc.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.constraint;

import com.sun.jdo.spi.persistence.support.sqlstore.model.LocalFieldDesc;
import com.sun.jdo.spi.persistence.support.sqlstore.sql.generator.QueryPlan;


/**
 */
public class ConstraintFieldDesc extends ConstraintField {
    public LocalFieldDesc desc;

    public int ordering;

    public ConstraintFieldDesc(LocalFieldDesc desc) {
        super();

        this.desc = desc;
        this.ordering = 0;
    }

    public ConstraintFieldDesc(LocalFieldDesc desc,
                               int ordering) {
        super();

        this.desc = desc;
        this.ordering = ordering;
    }
    
    public ConstraintFieldDesc(LocalFieldDesc desc,
                               QueryPlan plan) {
        super();

        this.desc = desc;
        this.originalPlan = plan;
        this.ordering = 0;
    }
    

    public ConstraintFieldDesc(LocalFieldDesc desc,
                               QueryPlan plan,
                               int ordering) {
        super();

        this.desc = desc;
        this.originalPlan = plan;
        this.ordering = ordering;
    }
}
