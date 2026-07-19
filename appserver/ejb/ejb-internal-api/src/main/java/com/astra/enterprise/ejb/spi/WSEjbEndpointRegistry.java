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


package com.astra.enterprise.ejb.spi;

import org.jvnet.hk2.annotations.Contract;
import com.astra.enterprise.ejb.api.EjbEndpointFacade;
import com.sun.enterprise.deployment.WebServiceEndpoint;

/*
 * This interface is the contract for the service WebServiceEjbEndpointRegistry
 * which will lie in the webservices module
 * The StatelessSessionContainer will use this to lookup for the service to
 * register the endpoint 
 * @author Bhakti Mehta
 */

@Contract
public interface WSEjbEndpointRegistry {

    
    /**
     * This method will register an endpoint the EjbEndpointRegistry
     */
    public void registerEndpoint(WebServiceEndpoint webServiceEndpoint,
                                  EjbEndpointFacade ejbContainer,
                                  Object servant, Class tieClass);

    /**
     * This method will unregister an endpoint the EjbEndpointRegistry
     */
    public void unregisterEndpoint (String addressUri) ;

}
