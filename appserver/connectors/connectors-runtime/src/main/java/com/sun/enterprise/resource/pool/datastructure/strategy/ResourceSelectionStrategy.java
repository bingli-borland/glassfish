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


package com.sun.enterprise.resource.pool.datastructure.strategy;

import com.sun.enterprise.resource.ResourceHandle;

/**
 * Datastructure can call this to select a resource
 *
 * @author Jagadish Ramu
 */
public interface ResourceSelectionStrategy {
    /**
     * To retrieve resource from datastructure.
     */
    public ResourceHandle retrieveResource();
}
