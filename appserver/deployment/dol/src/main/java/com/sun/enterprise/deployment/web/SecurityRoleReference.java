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


package com.sun.enterprise.deployment.web;

    /** Objects exhibiting this interface represent an indirecction between
    * a hard coded role name in the servlet or jsp and an ebstact security role
    * in the wen application. */

public interface SecurityRoleReference {
    
    /** The one in the dd. */
    public SecurityRole getSecurityRoleLink();
    public void setSecurityRoleLink(SecurityRole securityRole);
    public String getDescription();
    public void setDescription(String description);
    /** the one in the code. */
    public String getRoleName();
    public void setRoleName(String rolename);
}

