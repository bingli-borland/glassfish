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


import javax.xml.ws.http.HTTPBinding;

import com.sun.xml.ws.api.pipe.Pipe;
import com.sun.xml.ws.assembler.ServerPipelineHook;
import com.sun.xml.ws.api.pipe.ServerPipeAssemblerContext;

import com.sun.enterprise.deployment.WebServiceEndpoint;
import com.sun.xml.ws.api.model.SEIModel;
import com.sun.xml.ws.api.model.wsdl.WSDLPort;
import com.sun.xml.ws.api.server.WSEndpoint;
import com.sun.xml.ws.policy.PolicyMap;
import org.jvnet.hk2.annotations.Contract;

/**
 * This is used by JAXWSContainer to return proper 196 security and
 *  app server monitoing pipes to the StandAlonePipeAssembler and 
 *  TangoPipeAssembler
 */
@Contract
public abstract class ServerPipeCreator extends ServerPipelineHook {
    
    protected WebServiceEndpoint endpoint;
    protected boolean isHttpBinding;

    protected ServerPipeCreator(){
    }
    
    public void init(WebServiceEndpoint ep){
        endpoint = ep;
	isHttpBinding = 
	    ((HTTPBinding.HTTP_BINDING.equals
	      (endpoint.getProtocolBinding())) ? true : false); 
    }

    public Pipe createMonitoringPipe(ServerPipeAssemblerContext ctxt, Pipe tail) {
        return new MonitoringPipe(ctxt, tail, endpoint);
    }    
    
    public abstract Pipe createSecurityPipe(PolicyMap map, SEIModel sei,
            WSDLPort port, WSEndpoint owner, Pipe tail);
    
}
