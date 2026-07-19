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


package com.astra.enterprise.api.invocation;

/**
 * Provides information about the currently running environment in
 * scenarios that are not defined by the Java enterprise specifications
 * 
 * @author jwells
 *
 */
public interface ApplicationEnvironment {
    /**
     * Returns the name of the currently running
     * application
     * 
     * @return The name of the currently running application
     */
    public String getName();

}
