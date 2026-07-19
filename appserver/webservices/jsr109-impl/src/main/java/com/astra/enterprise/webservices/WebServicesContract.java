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


package com.astra.enterprise.webservices;

import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.annotations.Contract;
import org.glassfish.hk2.api.PostConstruct;
import com.sun.enterprise.container.common.spi.util.ComponentEnvManager;
import java.util.logging.Logger;


/**
 * This is the interface which will define the contract
 * to obtain ComponentInvocationManger etc 
 */
@Contract
public interface WebServicesContract {

    public ComponentEnvManager getComponentEnvManager();

    public Logger getLogger();
    
}
