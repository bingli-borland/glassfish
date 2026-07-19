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
 * Concurrency.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.concurrency;

import com.sun.jdo.spi.persistence.support.sqlstore.Transaction;
import com.sun.jdo.spi.persistence.support.sqlstore.SQLStateManager;
import com.sun.jdo.spi.persistence.support.sqlstore.UpdateObjectDesc;
import com.sun.jdo.spi.persistence.support.sqlstore.model.ClassDesc;
import com.sun.jdo.spi.persistence.support.sqlstore.sql.generator.UpdateQueryPlan;
import com.sun.jdo.spi.persistence.support.sqlstore.sql.generator.SelectQueryPlan;

/**
 */
public interface Concurrency {
    public static final int CUSTOM = 16;

    public static final int DB_EXPLICIT = 2;

    public static final int DB_NATIVE = 1;

    public static final int NONE = 0;

    public static final int OPT_MASK = 1;

    public static final int OPT_UNIQUE_ID = 4;

    public static final int OPT_VERIFY = 3;

    public Transaction suspend();

    public void resume(Transaction t);

    public void commit(UpdateObjectDesc updateDesc,
                       SQLStateManager beforeImage,
                       SQLStateManager afterImage,
                       int logReason);

    public void configPersistence(ClassDesc config);

    public void select(SelectQueryPlan plan);

    public void update(UpdateQueryPlan plan);

    public Object clone();
}
