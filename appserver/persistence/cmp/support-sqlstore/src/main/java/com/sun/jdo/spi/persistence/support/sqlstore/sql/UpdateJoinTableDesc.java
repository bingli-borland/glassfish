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
 * UpdateJoinTableDesc.java
 *
 * Created on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql;

import com.sun.jdo.spi.persistence.support.sqlstore.SQLStateManager;

/**
 *
 */
public class UpdateJoinTableDesc extends Object {

    private SQLStateManager parentSM;

    private SQLStateManager foreignSM;

    private int action;

    public UpdateJoinTableDesc(SQLStateManager parentSM, SQLStateManager foreignSM, int action) {
        super();

        this.parentSM = parentSM;
        this.foreignSM = foreignSM;
        this.action = action;
    }

    public SQLStateManager getForeignStateManager() {
        return foreignSM;
    }

    public SQLStateManager getParentStateManager() {
        return parentSM;
    }

    public int getAction() {
        return action;
    }

}

