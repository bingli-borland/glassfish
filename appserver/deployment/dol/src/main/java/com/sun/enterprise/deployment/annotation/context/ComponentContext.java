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


package com.sun.enterprise.deployment.annotation.context;

/**
 * This interface provides an abstraction for component.
 *
 * @Author Shing Wai Chan
 */
public interface ComponentContext {
    /**
     * @return the component java class name
     */
    public String getComponentClassName();
}
