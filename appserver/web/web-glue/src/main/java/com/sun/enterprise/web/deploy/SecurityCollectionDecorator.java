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

import com.sun.enterprise.deployment.web.WebResourceCollection;
import org.apache.catalina.deploy.SecurityCollection;

/**
 * Decorator of class <code>org.apache.catalina.deploy.SecurityCollection</code>
 *
 * @author Jean-Francois Arcand
 */

public class SecurityCollectionDecorator extends SecurityCollection {

   private WebResourceCollection decoree;
   
   public SecurityCollectionDecorator(WebResourceCollection decoree){
        this.decoree = decoree;
        
        for (String urlPattern: decoree.getUrlPatterns()) {
            addPattern(urlPattern);
        }
        
        for (String httpMethod: decoree.getHttpMethods()) {
            addMethod(httpMethod);
        }                

        for (String httpMethodOmission: decoree.getHttpMethodOmissions()) {
            addMethodOmission(httpMethodOmission);
        }                
   }


    /**
     * Return the description of this web resource collection.
     */
    public String getDescription() {
        return decoree.getDescription();
    }



    /**
     * Return the name of this web resource collection.
     */
    public String getName() {
        return decoree.getName();
    }


    // --------------------------------------------------------- Public Methods

}
