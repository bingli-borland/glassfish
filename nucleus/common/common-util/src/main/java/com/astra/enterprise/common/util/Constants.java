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


package com.astra.enterprise.common.util;

/**
 * These are constants that can be used throughout the server
 * 
 * @author jwells
 */
public class Constants {
    /**
     * This constant should be used whenever there are multiple implementations
     * of an &#64;Contract and one of them should be the default implementation
     * that people should get if they have no other distinguising information
     * in their lookup or &#64;Inject point.
     */
    public final static int DEFAULT_IMPLEMENTATION_RANK = 50;
    
    /**
     * This constant should be used as the rank of an important
     * start level service (one that should be initialized generally
     * ahead of other services at the same run-level)
     */
    public final static int IMPORTANT_RUN_LEVEL_SERVICE = 50;

}
