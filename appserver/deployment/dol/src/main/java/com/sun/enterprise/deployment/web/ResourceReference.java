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

    /** Objects exhibiting this interface represent a specialization of a container property
    * that is used for obtaining a database connection. */

public interface ResourceReference extends ContextParameter {
    public static String CONTAINER_AUTHORIZATION = "Container";
    public static String APPLICATION_AUTHORIZATION = "Application";
    
	/** return the fully qualified classname of the datasource factory 
	* - e.g. javax.sql.DataSource. */
    public String getType();
    public void setType(String type);
    public void setDescription(String description);
    
    public String getAuthorization();
    public void setAuthorization(String authorization);
}
