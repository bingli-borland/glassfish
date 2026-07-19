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


import com.sun.enterprise.deployment.MessageDestinationDescriptor;
import org.apache.catalina.deploy.MessageDestination;


/**
 * Decorator of class <code>org.apache.catalina.deploy.MessageDestination</code>
 *
 * @author Jean-Francois Arcand
 */

public class MessageDestinationDecorator extends MessageDestination {

    private MessageDestinationDescriptor decoree;
    
    public MessageDestinationDecorator(MessageDestinationDescriptor decoree){
        this.decoree = decoree;
    }
    // ------------------------------------------------------------- Properties

    public String getDescription() {
        return decoree.getDescription();
    }

 
    public String getDisplayName() {
        return decoree.getDisplayName();
    }

  
    public String getLargeIcon() {
        return decoree.getLargeIconUri();
    }

  
    public String getName() {
        return decoree.getName();
    }

    public String getSmallIcon() {
        return decoree.getSmallIconUri();
    }


}
