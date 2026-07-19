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
 *  PersistentNewFlushed.java    March 10, 2000    Steffi Rauschenbach
 */

package com.sun.jdo.spi.persistence.support.sqlstore.state;

import com.sun.jdo.spi.persistence.support.sqlstore.ActionDesc;

public class PersistentNewFlushed extends PersistentNew {

    public PersistentNewFlushed() {
        super();
        isPersistentInDataStore = true;
        updateAction = ActionDesc.LOG_UPDATE;
        stateType = P_NEW_FLUSHED;
    }

    public LifeCycleState transitionDeletePersistent() {
        return changeState(P_NEW_FLUSHED_DELETED);
    }
}










