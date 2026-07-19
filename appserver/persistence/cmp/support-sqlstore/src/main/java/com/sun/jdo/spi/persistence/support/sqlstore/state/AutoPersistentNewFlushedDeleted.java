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
 *  AutoPersistentNewFlushedDeleted.java    March 10, 2000    Steffi Rauschenbach
 */

package com.sun.jdo.spi.persistence.support.sqlstore.state;

import com.sun.jdo.spi.persistence.support.sqlstore.ActionDesc;

public class AutoPersistentNewFlushedDeleted extends AutoPersistentNewDeleted {
    public AutoPersistentNewFlushedDeleted() {
        super();
        isPersistentInDataStore = true;
        updateAction = ActionDesc.LOG_DESTROY;
        stateType = AP_NEW_FLUSHED_DELETED;
    }

    public LifeCycleState transitionMakePersistent() {
        return changeState(P_NEW_FLUSHED_DELETED);
    }

    public LifeCycleState transitionFlushed() {
        return changeState(AP_NEW_DELETED);
    }
}








