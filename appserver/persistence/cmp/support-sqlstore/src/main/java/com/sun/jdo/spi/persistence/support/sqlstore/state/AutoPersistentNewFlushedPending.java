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
 *  AutoPersistentNewFlushedPending.java    March 10, 2000    Steffi Rauschenbach
 */

package com.sun.jdo.spi.persistence.support.sqlstore.state;

import com.sun.jdo.api.persistence.support.JDOUserException;
import com.sun.jdo.spi.persistence.support.sqlstore.ActionDesc;
import com.astra.enterprise.persistence.common.I18NHelper;

import java.util.ResourceBundle;

public class AutoPersistentNewFlushedPending extends AutoPersistentNewFlushed {
    /**
     * I18N message handler
     */
    private final static ResourceBundle messages = I18NHelper.loadBundle(
            "com.sun.jdo.spi.persistence.support.sqlstore.Bundle",   // NOI18N
            AutoPersistentNewFlushedPending.class.getClassLoader());

    public AutoPersistentNewFlushedPending() {
        super();
        updateAction = ActionDesc.LOG_DESTROY;
        stateType = AP_NEW_FLUSHED_PENDING;
    }

    public LifeCycleState transitionDeletePersistent() {
        throw new JDOUserException(I18NHelper.getMessage(messages,
                "jdo.lifecycle.deleted.accessField")); // NOI18N
    }
}










