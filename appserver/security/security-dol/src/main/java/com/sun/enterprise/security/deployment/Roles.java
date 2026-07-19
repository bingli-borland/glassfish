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


package com.sun.enterprise.security.deployment;

import com.astra.enterprise.security.common.Role;

import java.util.Set;

/**
 * @author Danny Coward
 */
public interface Roles {
    /**
     * Get the current set of roles defined.
     * @return the set of roles.
     */
    public Set getRoles();

    /**
     * Add the specified  role to the set of roles.
     * @param the role to be added.
     */
    public void addRole(Role role);

    /**
     * Remove the specified role from the set of roles.
     * @param the role to be removed.
     */
    public void removeRole(Role role);
}
