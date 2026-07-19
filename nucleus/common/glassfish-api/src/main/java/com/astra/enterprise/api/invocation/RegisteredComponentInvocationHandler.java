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


package com.astra.enterprise.api.invocation;

import org.jvnet.hk2.annotations.Contract;

/**
 * This class is an alternative to ComponentInvocationHandler.
 * This could be implemented by classes that are to be loaded independently of the
 * web container. 
 *
 */

@Contract
public interface RegisteredComponentInvocationHandler{

    public ComponentInvocationHandler getComponentInvocationHandler();
    
    public void register();
}
