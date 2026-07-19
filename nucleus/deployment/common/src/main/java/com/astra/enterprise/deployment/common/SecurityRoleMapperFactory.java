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


package com.astra.enterprise.deployment.common;

import com.astra.enterprise.deployment.common.SecurityRoleMapper;
import org.jvnet.hk2.annotations.Contract;

/**
 *
 * @author  dochez
 */
@Contract
public interface SecurityRoleMapperFactory {
    
     /**
     * Returns a RoleMapper corresponding to the AppName.
     * @param The Application Name of this RoleMapper.
     */
    public SecurityRoleMapper getRoleMapper(String appName);
    
    /**
     * remove the RoleMapping associated with this application
     * @param the application name for this RoleMapper
     */
    public void removeRoleMapper(String appName);
    
    /**
     * Sets a new RoleMapper for a particular Application
     * @param the application name
     * @param the new role mapper
     */
    public void setRoleMapper(String appName, SecurityRoleMapper rmap);
    
    /**
     * Returns the appname for this particular context id. Used in 
     * context of a web application
     */
    public String getAppNameForContext(String contextId);
    /**
     * stores the appname for this particular context id. Used in the
     * context of a web application
     */
    public void setAppNameForContext(String appName, String contextId);
    
    /**
     * removes the link between contextId and the appname
     */
    public void removeAppNameForContext(String contextId);
}
