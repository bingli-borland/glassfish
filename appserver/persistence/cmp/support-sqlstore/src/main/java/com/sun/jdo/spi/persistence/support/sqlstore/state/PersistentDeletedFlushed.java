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
 *  PersistentDeletedFlushed.java    March 10, 2000    Steffi Rauschenbach
 */

package com.sun.jdo.spi.persistence.support.sqlstore.state;

import com.sun.jdo.spi.persistence.support.sqlstore.ActionDesc;

public class PersistentDeletedFlushed extends PersistentDeleted {
    public PersistentDeletedFlushed() {
        super();
        isPersistentInDataStore = false;
        updateAction = ActionDesc.LOG_NOOP;
        stateType = P_DELETED_FLUSHED;
    }
}









