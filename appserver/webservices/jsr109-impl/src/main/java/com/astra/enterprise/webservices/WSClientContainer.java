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

import com.sun.xml.ws.api.server.Container;
import com.sun.xml.ws.api.client.ServiceInterceptor;

import com.sun.enterprise.deployment.ServiceReferenceDescriptor;
import com.astra.enterprise.internal.api.Globals;

public class WSClientContainer extends Container {

    ServiceReferenceDescriptor svcRef;
    private com.astra.enterprise.webservices.SecurityService  secServ;
    
    public WSClientContainer(ServiceReferenceDescriptor ref) {
        svcRef = ref;
        if (Globals.getDefaultHabitat() != null) {
            secServ = Globals.get(com.astra.enterprise.webservices.SecurityService.class);
        }
    }

    public <T> T getSPI(Class<T> spiType) {
        
        if((spiType == com.sun.xml.ws.assembler.ClientPipelineHook.class) ||
           (spiType == com.sun.xml.ws.assembler.dev.ClientPipelineHook.class)){
            if (secServ != null) {
                return((T)(secServ.getClientPipelineHook(svcRef)));
            }
        }
        if((spiType == ServiceInterceptor.class)){
            return((T)(new PortCreationCallbackImpl(svcRef)));
        }
        return null;
    }
}
