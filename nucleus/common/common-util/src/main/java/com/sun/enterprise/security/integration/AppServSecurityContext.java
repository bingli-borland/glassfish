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


package com.sun.enterprise.security.integration;

import java.security.Principal;
import javax.security.auth.Subject;
import org.jvnet.hk2.annotations.Contract;

import org.glassfish.hk2.api.PerLookup;

/**
 * The SecurityContext Interface, also provide factory methods
 * 
 */
@Contract
@PerLookup
public interface AppServSecurityContext {

    /**
     * This method should  be implemented by the subclasses to
     * return the caller principal. This information may be redundant
     * since the same information can be inferred by inspecting the
     * Credentials of the caller. 
     * @return The caller Principal. 
     */
    public Principal getCallerPrincipal();
    
    /**
     * This method should be implemented by the subclasses to return 
     * the Credentials of the caller principal.
     * @return A credentials object associated with the current client 
     * invocation.
     */
    public Subject getSubject();
    
    /**
     * @return a new instance
     */
    public AppServSecurityContext newInstance(String userName, Subject subject, String realm);
    
    /**
     * @return a new instance
     */
    public AppServSecurityContext newInstance(String userName, Subject subject);
    
    /**
     * set the current security context
     */
    public void setCurrentSecurityContext(AppServSecurityContext context);
     
     /**
      * @return the current security context
      */
     public AppServSecurityContext getCurrentSecurityContext(); 
     /**
      * set the unauthenticated context
      */
     public void setUnauthenticatedSecurityContext();
     
     /**
      * set the SecurityContext with given Principal
      */
     public void setSecurityContextWithPrincipal(Principal principal);
}
