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


package com.sun.jaspic.config.delegate;

import java.util.Map;
import javax.security.auth.message.MessageInfo;
import javax.security.auth.message.MessagePolicy;

/**
 *
 * @author ronmonzillo
 */
public interface MessagePolicyDelegate {

    public MessagePolicy getRequestPolicy(String authContextID, Map properties);

    public MessagePolicy getResponsePolicy(String authContextID, Map properties);

    public Class[] getMessageTypes();
    
    public String getAuthContextID(MessageInfo messageInfo);

    public boolean isProtected();
}
