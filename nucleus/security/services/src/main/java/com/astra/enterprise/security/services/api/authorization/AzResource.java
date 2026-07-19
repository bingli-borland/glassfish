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


import java.net.URI;

/**
 * Extends the AzAttributes interface to provide a type-safe interface for Resource attributes.
 */
public interface AzResource extends AzAttributes {

    /**
     * The name of this collection. For example, this name may be used to
     * qualify attributes by collection type in XACML.
     */
    String NAME = "RESOURCE";


    /**
     * Determines the URI representing this resource.
     * @return The URI representing this resource, never null.
     */
    public URI getUri();
}
