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

public class MessageSecurityBindingDescriptor extends RuntimeDescriptor {
    public static final String AUTH_LAYER = "AuthLayer";
    public static final String PROVIDER_ID = "ProviderID";

    private ArrayList messageSecDescs = new ArrayList();

    public MessageSecurityBindingDescriptor() {}

    public void addMessageSecurityDescriptor(
        MessageSecurityDescriptor messageSecDesc) {
        messageSecDescs.add(messageSecDesc);
    }
    
    public ArrayList getMessageSecurityDescriptors() {
        return messageSecDescs;
    }
}
