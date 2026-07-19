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

import com.sun.enterprise.deployment.MessageDestinationReferenceDescriptor;
import org.apache.catalina.deploy.MessageDestinationRef;


/**
 * Decorator of class <code>org.apache.catalina.deploy.MessageDestinationRef</code>
 *
 * @author Jean-Francois Arcand
 */

public final class MessageDestinationRefDecorator extends MessageDestinationRef {

    private MessageDestinationReferenceDescriptor decoree;
    
    public MessageDestinationRefDecorator(
                                MessageDestinationReferenceDescriptor decoree){
        this.decoree = decoree;
    }

    // ------------------------------------------------------------- Properties

    public String getDescription() {
        return decoree.getDescription();
    }

 
    public String getLink() {
        return decoree.getMessageDestinationLinkName();
    }

 
    public String getName() {
        return decoree.getName();
    }

    public String getType() {
        return decoree.getDestinationType();
    }

 
    public String getUsage() {
        return decoree.getUsage();
    }


}
