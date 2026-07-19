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


package com.sun.enterprise.deployment;

    
/**
 * I am an object representing a dependency on a resource environment.
 * @author Kenneth Saks
 */

import com.sun.enterprise.deployment.web.ContextParameter;

public interface ResourceEnvReference extends ContextParameter {

    /* Gets the logical name of the destination reference */
    public String getName();
    public void setName(String refName);

    /* Gets the type(javax.jms.Queue, javax.jms.Topic) of the destination */
    public String getType();
    public void setType(String refType);

}
