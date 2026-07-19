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
 *  AutoPersistentNewFlushed.java    March 10, 2000    Steffi Rauschenbach
 */

package com.sun.jdo.spi.persistence.support.sqlstore.state;

import com.sun.jdo.spi.persistence.support.sqlstore.ActionDesc;

public class AutoPersistentNewFlushed extends AutoPersistentNew {
    public AutoPersistentNewFlushed() {
        super();
        isPersistentInDataStore = true;
        updateAction = ActionDesc.LOG_UPDATE;
        stateType = AP_NEW_FLUSHED;
    }

    public LifeCycleState transitionMakePersistent() {
        return changeState(P_NEW_FLUSHED);
    }

    public LifeCycleState transitionMakePending() {
        return changeState(AP_NEW_FLUSHED_PENDING);
    }

    public LifeCycleState transitionDeletePersistent() {
        return changeState(AP_NEW_FLUSHED_DELETED);
    }
}










