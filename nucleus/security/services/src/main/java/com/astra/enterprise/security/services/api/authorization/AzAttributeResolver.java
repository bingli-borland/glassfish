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


import com.astra.enterprise.security.services.api.common.Attribute;


/**
 * <code>AzAttributeResolver</code> provides runtime resolution of attributes.
 * <p>
 * This is used to obtain attribute values which are not available in the
 * corresponding AzAttributes collection. Implementations may obtain
 * the attribute values from arbitrary sources, including
 * calculation or from remote servers. Since
 * an <code>AzAttributeResolver</code> may be called frequently during time-
 * sensitive operations, caching and other performance-enhancing techniques
 * should be used by the implementation.
 */

public interface AzAttributeResolver {

    /**
     * Resolves the specified attribute.
     *
     * @param attributeName The attribute to resolve.
     * @param collection The read-only collection within which the attribute resides.
     * @param environment The read-only operational context
     * @return The resolved attribute, null if unresolvable.
     */
    public Attribute resolve(
        String attributeName,
        AzAttributes collection,
        AzEnvironment environment );
}
