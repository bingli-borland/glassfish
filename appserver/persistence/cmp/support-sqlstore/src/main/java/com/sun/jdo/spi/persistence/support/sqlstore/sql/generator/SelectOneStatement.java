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


package com.sun.jdo.spi.persistence.support.sqlstore.sql.generator;

import com.sun.jdo.spi.persistence.support.sqlstore.database.DBVendorType;

/**
 * This statement checks the existance of a certain row in the
 * database, as no columns are selected.
 *
 * @author Mitesh Meswani
 */
public class SelectOneStatement extends SelectStatement {

    private static final StringBuffer ONE = new StringBuffer("1"); // NOI18N

    public SelectOneStatement(DBVendorType vendorType,
            SelectQueryPlan selectPlan) {
        super(vendorType, selectPlan);
    }

    protected StringBuffer generateColumnText() {
        // No columns selected.
        return ONE;
    }

}
