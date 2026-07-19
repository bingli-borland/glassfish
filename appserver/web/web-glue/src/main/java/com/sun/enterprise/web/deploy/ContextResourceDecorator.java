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


import com.sun.enterprise.deployment.ResourceReferenceDescriptor;
import org.apache.catalina.deploy.ContextResource;


/**
 * Decorator of class <code>org.apache.catalina.deploy.ContextResource</code>
 *
 * @author Jean-Francois Arcand
 */

public class ContextResourceDecorator extends ContextResource {

    private ResourceReferenceDescriptor decoree;
    
    public ContextResourceDecorator(ResourceReferenceDescriptor decoree){
        this.decoree = decoree;
    }

    // ------------------------------------------------------------- Properties


    public String getAuth() {
        return decoree.getAuthorization();
    }

    public String getDescription() {
        return decoree.getDescription();
    }

 
    public String getName() {
        return decoree.getName();
    }

    public String getScope() {
        return decoree.getSharingScope();
    }

 
    public String getType() {
        return decoree.getType();
    }

 
}
