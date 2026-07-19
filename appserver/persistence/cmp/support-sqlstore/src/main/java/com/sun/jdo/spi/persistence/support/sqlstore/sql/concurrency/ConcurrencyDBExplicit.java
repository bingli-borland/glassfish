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
 * ConcurrencyDBExplicit.java
 *
 * Created on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.concurrency;

import com.sun.jdo.spi.persistence.support.sqlstore.sql.RetrieveDescImpl;
import com.sun.jdo.spi.persistence.support.sqlstore.sql.generator.SelectQueryPlan;

/**
 */
public class ConcurrencyDBExplicit extends ConcurrencyDBNative {

    public void select(SelectQueryPlan plan) {
        // Save the info that update lock is required in the queryplan.
        // This info would be used by SQLStoreManger::retrieve()
        // to process distinct manually if required.
        plan.options = plan.options | RetrieveDescImpl.OPT_FOR_UPDATE;
    }

}
