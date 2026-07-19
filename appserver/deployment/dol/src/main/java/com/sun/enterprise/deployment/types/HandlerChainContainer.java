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


package com.sun.enterprise.deployment.types;

import com.sun.enterprise.deployment.WebServiceHandlerChain;

import java.util.List;

/**
 * This interface defines API related to handler chain containers
 *
 * @author Jerome Dochez
 */
public interface HandlerChainContainer {
    
    public void addHandlerChain(WebServiceHandlerChain chain);
    
    public List<WebServiceHandlerChain> getHandlerChain();
    
    public boolean hasHandlerChain();
}
