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


/*
 * AutoDeployListner.java
 *
 *
 * Created on February 19, 2003, 10:23 AM
 */

package com.astra.enterprise.deployment.autodeploy;

import com.astra.enterprise.deployment.common.DeploymentException;

/**
 * AutoDeploymentException
 *
 * @author vikas
 */


public class AutoDeploymentException extends DeploymentException {
    /**
     *constructor with no argument
     */
    public AutoDeploymentException(){
        super();
    }
    /**
     *constructor with  argument String
     */
    public AutoDeploymentException(String mes){
        super(mes);
    }
    /**
     *constructor with  argument Throwable
     */
    public AutoDeploymentException(Throwable t) {
        super(t.toString());
    }
    /**
     *constructor with  argument String, Throwable
     */
    public AutoDeploymentException(String s, Throwable t) {
        super(s + " -- " + t.getMessage(), t);
        
    }
    
    
}
