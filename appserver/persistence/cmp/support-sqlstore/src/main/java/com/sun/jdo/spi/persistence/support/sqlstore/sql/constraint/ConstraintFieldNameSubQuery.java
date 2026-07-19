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
 * ConstraintFieldNameSubQuery.java
 *
 * Create on May 23, 2002
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.constraint;

import com.sun.jdo.spi.persistence.support.sqlstore.ActionDesc;

/**
 * <P>This class represents a constrint on field that is represented by 
 * a subquery
 */
public class ConstraintFieldNameSubQuery extends ConstraintField {

    public ActionDesc desc;
    public String fieldName;


    public ConstraintFieldNameSubQuery(String name,
                               ActionDesc desc) {
        super();
        this.fieldName = name;
        this.desc = desc;
    }

}
