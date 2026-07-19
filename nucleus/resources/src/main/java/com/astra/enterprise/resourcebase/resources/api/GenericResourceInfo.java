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


package com.astra.enterprise.resourcebase.resources.api;

import java.io.Serializable;

/**
 * Represents resource information
 * A resource may be defined in "java:app" scope or "java:module" scope
 * @author Jagadish Ramu
 */
public interface GenericResourceInfo extends Serializable {

    /**
     * name of the resource
     * @return String name
     */
    public String getName() ;

    /**
     * application in which the resource is defined
     * @return String application-name
     */
    public String getApplicationName() ;

    /**
     * module in which the resource is defined
     * @return String module-name
     */
    public String getModuleName() ;
}
