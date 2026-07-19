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


import com.astra.enterprise.security.services.api.common.Attributes;

/**
 * Extends the Attributes interface to provide an abstract layer
 * specifically for Authorization attributes.
 */
public interface AzAttributes extends Attributes {

    /**
     * Determines a name to denote this collection of attributes.
     * <p>
     * For example, this name may be used to qualify attributes by collection
     * type in XACML.
     *
     * @return The collection name
     */
    String getName();
}
