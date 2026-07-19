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


package com.astra.enterprise.webservices.monitoring;

import com.sun.enterprise.deployment.WebServiceEndpoint;


/**
 * This interface defines all information and behaviour 
 * accessible from a particular endpoint. 
 *
 * @author Jerome Dochez
 */
public interface Endpoint {    
    
    /** 
     * @return the endpoint selector as a string. For Http transport endpoing, 
     * this is the URL web service clients use to invoke the endpoint.
     */
    public String getEndpointSelector();
    
    /**
     * @return the endpoint type
     */
    public EndpointType getEndpointType();
    
    /**
     * Returns the transport
     */
    public TransportType getTransport();
    
    /**
     * Returns the Deployment Descriptors associated with this endpoint
     */
    public WebServiceEndpoint getDescriptor();
    
    /**
     * registers a new SOAPMessageListener for this endpoint
     * @param newListener the listener instance to register.
     */
    public void addListener(MessageListener newListener);
    
    /**
     * unregiters a SOAPMessageListener for this endpoint
     * @param listener the listener instance to unregister.
     */
    public void removeListener(MessageListener listener);
}

