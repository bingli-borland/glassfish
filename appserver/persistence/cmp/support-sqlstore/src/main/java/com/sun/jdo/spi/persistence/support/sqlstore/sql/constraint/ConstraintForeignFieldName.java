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
 * ConstraintForeignFieldDesc.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.constraint;

import com.sun.jdo.spi.persistence.support.sqlstore.ActionDesc;

/**
 * This constraint is used to represent a foreign constraint.
 */
public class ConstraintForeignFieldName extends ConstraintField {
    public ActionDesc desc;

    public String name;

    public ConstraintForeignFieldName(String name,
                                      ActionDesc desc) {
        super();
        this.name = name;
        this.desc = desc;
    }
}
