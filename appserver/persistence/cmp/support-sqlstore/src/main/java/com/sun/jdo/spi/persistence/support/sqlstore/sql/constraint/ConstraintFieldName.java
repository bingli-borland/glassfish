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
 * ConstraintFieldName.java
 *
 * Created on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.constraint;

import com.sun.jdo.spi.persistence.support.sqlstore.ActionDesc;

/**
 */
public class ConstraintFieldName extends ConstraintField {

    public ActionDesc desc;

    public String name;

    private boolean projection;

    private final boolean prefetched;

    public ConstraintFieldName(String name,
                               ActionDesc desc) {
        super();
        this.name = name;
        this.desc = desc;
        this.prefetched = false;
    }

    public ConstraintFieldName(String name, ActionDesc desc, boolean prefetched) {
        super();
        this.name = name;
        this.desc = desc;
        // Resolve: This constructor should always be called with parameter prefetched
        // set to true. Ideally, we should have an inheritance hierachy as follows
        //              ConstraintFieldName
        //                    |
        //   ----------------------------------
        //   |                                 |
        // ProjectionFieldName         PrefetchedFieldName
        // then isPrefetched and isProjection can be turned into abstract methods
        // Till we do the cleanup, parameter prefetched will just serve as a
        // marker and its value will always be ignored.
        assert prefetched == true;
        this.prefetched = prefetched;
    }

    public boolean isProjection() {
        return projection;
    }

    public void setProjection() {
        this.projection = true;
    }

    public boolean isPrefetched() {
        return prefetched;
    }
}
