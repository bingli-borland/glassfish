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


package com.sun.enterprise.web.connector.grizzly;

/**
 * Dummy Connector Launcher that doesn't start any listener like Grizzly
 * or Coyote.
 * 
 * @author Jean-Francois Arcand
 */
public class DummyConnectorLauncher extends CoyoteConnectorLauncher {    

    // ------------------------------------------------------- Constructor --//
    
    public DummyConnectorLauncher(boolean secure, boolean blocking, 
                               String selectorThreadImpl) {
        super(secure,blocking,selectorThreadImpl);     
    }   

    /** 
     * Start the protocol
     */
    @Override
    public void init() throws Exception {
    }
    
    
    @Override
    public void start() throws Exception {
    }


    @Override
    public void destroy() throws Exception {
    }
    
    
  
}

