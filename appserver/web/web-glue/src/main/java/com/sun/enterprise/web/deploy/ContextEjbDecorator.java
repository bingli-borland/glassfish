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

import com.sun.enterprise.deployment.EjbReferenceDescriptor;
import org.apache.catalina.deploy.ContextEjb;

/**
 * Decorator of class <code>org.apache.catalina.deploy.ContextEjb</code>
 *
 * @author Jean-Francois Arcand
 */
public class ContextEjbDecorator extends ContextEjb{

    private EjbReferenceDescriptor decoree;
    
    public ContextEjbDecorator(EjbReferenceDescriptor decoree){
        this.decoree = decoree;
    }

    // ------------------------------------------------------------- Properties


    public String getDescription() {
        return decoree.getDescription();
    }


    public String getHome() {
        return decoree.getEjbHomeInterface();
    }

  
    public String getLink() {
        return decoree.getLinkName();
    }

 
    public String getLocal() {
        return decoree.getEjbInterface();
    }

 
    public String getName() {
        return decoree.getName();
    }


    public String getType() {
        return decoree.getType();
    }

 

}
