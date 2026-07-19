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


package com.sun.enterprise.container.common.spi.util;

import com.sun.enterprise.deployment.JndiNameEnvironment;
import com.sun.enterprise.deployment.EnvironmentProperty;
import com.sun.enterprise.deployment.ResourceReferenceDescriptor;

import com.astra.enterprise.api.invocation.ApplicationEnvironment;
import com.astra.enterprise.api.naming.JNDIBinding;
import org.jvnet.hk2.annotations.Contract;

import javax.naming.NamingException;
import java.util.Collection;

@Contract
public interface ComponentEnvManager {

    //Remove once WebContainer sets JndiNameEnvironment on every "new ComponentInvocation()"
    public JndiNameEnvironment getJndiNameEnvironment(String componentId);

    //Remove once WebContainer sets JndiNameEnvironment on every "new ComponentInvocation()"
    public JndiNameEnvironment getCurrentJndiNameEnvironment();

    public String getComponentEnvId(JndiNameEnvironment env);

    public String bindToComponentNamespace(JndiNameEnvironment env)
        throws NamingException;

    public void addToComponentNamespace(JndiNameEnvironment origEnv,
                                        Collection<EnvironmentProperty> envProps,
                                        Collection<ResourceReferenceDescriptor> resRefs)
        throws NamingException;

    public void unbindFromComponentNamespace(JndiNameEnvironment env)
        throws NamingException;
    
    /**
     * Returns the current application environment if not running in a specified
     * container
     * 
     * @return The current application environment or null if we are not currently
     * running as a specific application
     */
    public ApplicationEnvironment getCurrentApplicationEnvironment();
    
}
