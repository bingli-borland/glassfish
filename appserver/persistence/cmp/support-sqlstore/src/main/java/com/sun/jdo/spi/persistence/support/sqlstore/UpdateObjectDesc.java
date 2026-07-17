/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


/*
 * UpdateObjectDesc.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore;

import com.sun.jdo.spi.persistence.support.sqlstore.StateManager;

/**
 */
public interface UpdateObjectDesc extends ActionDesc {

    public void setObjectInfo(StateManager biStateManager,
                              StateManager aiStateManager,
                              int action);

}
