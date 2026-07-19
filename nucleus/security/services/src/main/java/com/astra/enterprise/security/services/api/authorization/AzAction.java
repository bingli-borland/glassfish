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


package com.astra.enterprise.security.services.api.authorization;


/**
 * Extends the AzAttributes interface to provide a type-safe interface for Action attributes.
 */
public interface AzAction extends AzAttributes {

    /**
     * The name of this collection. For example, this name may be used to
     * qualify attributes by collection type in XACML.
     */
    String NAME = "ACTION";

    /**
     * Determines the action represented as a string.
     * @return The represented action, null represents all actions
     */
    String getAction();
}
