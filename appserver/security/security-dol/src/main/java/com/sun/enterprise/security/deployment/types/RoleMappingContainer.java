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


package com.sun.enterprise.security.deployment.types;

import com.astra.enterprise.deployment.common.SecurityRoleMapper;

/**
 * This interface defines the behaviour of all Role Mapping container
 *
 * @author  Jerome Dochez
 * @version 
 */
public interface RoleMappingContainer {
    
    /** 
     * Return my mapping of rolename to users and groups on a particular 
     * server.
     */
    public SecurityRoleMapper getRoleMapper();

}

