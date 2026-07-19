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


package com.astra.enterprise.api;

import java.util.logging.Logger;

/**
 * Any execution type invocation should be passed with an instance of this 
 * context. Sub-classes should add specialized information required by the 
 * operation type.
 *
 * @author Jerome Dochez
 */
public interface ExecutionContext {
    
    /**
     * Returns the logger services implementation should use to log useful 
     * information about their execution.
     * @retun the services logger
     */
    public Logger getLogger();

}
