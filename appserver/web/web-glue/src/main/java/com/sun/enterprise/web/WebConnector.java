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


package com.sun.enterprise.web;

import com.sun.enterprise.web.connector.coyote.PECoyoteConnector;
import org.apache.catalina.LifecycleException;
import com.astra.enterprise.internal.grizzly.V3Mapper;

/**
 * A CoyoteConnector subclass which "wraps around" an existing Grizzly
 * SelectorThread that is being started and stopped outside of the lifecycle
 * of this CoyoteConnector subclass (the SelectorThread is started and
 * stopped as part of the GrizzlyAdapter lifecycle).
 *
 * The only purpose of this WebConnector is to start and stop its associated
 * MapperListener, which populates the Catalina Mapper that is used by the
 * CoyoteAdapter which gets registered with the GrizzlyAdapter for web
 * context endpoints.
 *
 * @author jluehe
 */ 
public class WebConnector extends PECoyoteConnector {

    /**
     * Constructor
     */
    public WebConnector(WebContainer webContainer) {
        super(webContainer);
    }

    @Override
    public void initialize() throws LifecycleException {

        V3Mapper v3Mapper = null;
        if (mapper == null) {
            v3Mapper = new V3Mapper();
            mapper = v3Mapper;
        }
        
        super.initialize();

        if (v3Mapper != null) {
            v3Mapper.setHttpHandler(getHandler());
        } else if (mapper instanceof V3Mapper) {
            ((V3Mapper) mapper).setHttpHandler(getHandler());
        }
    }
    
}
