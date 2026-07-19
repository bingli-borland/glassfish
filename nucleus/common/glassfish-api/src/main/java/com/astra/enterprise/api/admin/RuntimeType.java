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


package com.astra.enterprise.api.admin;

/**
 * Defines a server process type.
 *
 * @author Jerome Dochez
 */
public enum RuntimeType {
    /**
     * the Domain Administration Server
     */
    DAS,

    /**
     * the node agent process
     */
    NODE_AGENT,

    /**
     * a single instance or a clustered instance ?need to dissambiguate?
     */
    INSTANCE,

    /**
     * Embedded
     */

    EMBEDDED,

    /**
     * The local single instance on which the command will run
     */
    SINGLE_INSTANCE,

    /**
     * All instances in the domain
     */
    ALL;

    public final boolean isInstance() {
        return this == INSTANCE;
    }

    public final boolean isDas() {
        return this == DAS;
    }

    public final boolean isNodeAgent() {
        return this == NODE_AGENT;
    }

    public final boolean isEmbedded() {
        return this == EMBEDDED;
    }

    public final boolean isBroadcast() {
        return this == ALL;
    }

    public final boolean isSingleInstance() {
        return this == SINGLE_INSTANCE;
    }
    
    public final static RuntimeType getDefault() {
        return DAS;
    }
}
