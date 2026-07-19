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

import com.sun.enterprise.deployment.ServiceReferenceDescriptor;
import com.sun.enterprise.deployment.WebServiceEndpoint;
import com.sun.enterprise.deployment.runtime.common.MessageSecurityBindingDescriptor;
import com.sun.enterprise.web.WebModule;
import com.sun.xml.rpc.spi.runtime.SystemHandlerDelegate;
import javax.servlet.http.HttpServletRequest;
import com.sun.xml.rpc.spi.runtime.SOAPMessageContext;
import com.sun.xml.rpc.spi.runtime.StreamingHandler;
import com.sun.xml.ws.assembler.ClientPipelineHook;
import java.security.Principal;
import javax.xml.namespace.QName;
import javax.xml.rpc.handler.HandlerInfo;
import org.jvnet.hk2.annotations.Contract;

/**
 *
 * @author Kumar
 */
@Contract
public interface SecurityService {
    
    public Object mergeSOAPMessageSecurityPolicies(MessageSecurityBindingDescriptor desc);
    public boolean doSecurity(HttpServletRequest hreq, EjbRuntimeEndpointInfo ejbEndpoint, String realmName, WebServiceContextImpl context);
    public void resetSecurityContext();
    public void resetPolicyContext();
    public SystemHandlerDelegate getSecurityHandler(WebServiceEndpoint endpoint);
    public boolean validateRequest(Object serverAuthConfig, StreamingHandler implementor, SOAPMessageContext context);
    public void secureResponse(Object serverAuthConfig, StreamingHandler implementor, SOAPMessageContext context);
    public HandlerInfo getMessageSecurityHandler(MessageSecurityBindingDescriptor binding, QName serviceName);
    public ClientPipelineHook getClientPipelineHook(ServiceReferenceDescriptor ref);
    public Principal getUserPrincipal(boolean isWeb);
    public boolean isUserInRole(WebModule webModule, Principal principal, String servletName, String role);
}

