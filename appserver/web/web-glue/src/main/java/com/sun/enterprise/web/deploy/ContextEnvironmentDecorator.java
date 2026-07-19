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


package com.sun.enterprise.web.deploy;

import com.sun.enterprise.deployment.EnvironmentProperty;
import org.apache.catalina.deploy.ContextEnvironment;


/**
 * Decorator of class <code>org.apache.catalina.deploy.ContextEnvironment</code>
 *
 * @author Jean-Francois Arcand
 */
public class ContextEnvironmentDecorator extends ContextEnvironment {

    private EnvironmentProperty decoree;
    
    public ContextEnvironmentDecorator(EnvironmentProperty decoree){
        this.decoree = decoree;
    }
      

    // ------------------------------------------------------------- Properties


    public String getDescription() {
        return decoree.getDescription();
    }


    public String getName() {
        return decoree.getName();
    }

  
    public String getType() {
        return decoree.getType();
    }

 
    public String getValue() {
        return decoree.getValue();
    }

 
}
