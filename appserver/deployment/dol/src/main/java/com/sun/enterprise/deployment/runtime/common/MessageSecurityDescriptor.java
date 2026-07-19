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


package com.sun.enterprise.deployment.runtime.common;

import com.sun.enterprise.deployment.runtime.RuntimeDescriptor;

import java.util.ArrayList;

public class MessageSecurityDescriptor extends RuntimeDescriptor {
    public static final String MESSAGE = "Message";
    public static final String REQUEST_PROTECTION = "RequestProtection";
    public static final String RESPONSE_PROTECTION = "ResponseProtection";

    private ArrayList messageDescs = new ArrayList();
    private ProtectionDescriptor requestProtectionDesc = null;
    private ProtectionDescriptor responseProtectionDesc = null;

    public MessageSecurityDescriptor() {}

    public void addMessageDescriptor(MessageDescriptor messageDesc) {
       messageDescs.add(messageDesc);
    }
    
    public ArrayList getMessageDescriptors() {
        return messageDescs;
    }

    public ProtectionDescriptor getRequestProtectionDescriptor() {
        return requestProtectionDesc;
    }

    public void setRequestProtectionDescriptor(ProtectionDescriptor proDesc) {
        requestProtectionDesc = proDesc;
    }

    public ProtectionDescriptor getResponseProtectionDescriptor() {
        return responseProtectionDesc;
    }

    public void setResponseProtectionDescriptor(ProtectionDescriptor proDesc) {
        responseProtectionDesc = proDesc;
    }

    // return all the methods defined in the message elements inside this 
    // message-security element
    public ArrayList getAllMessageMethods() {
        //FIXME
        // need to convert operation to message
        // need to union all the methods
        return new ArrayList();
    }

}
