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


package com.sun.ejb;

import com.astra.enterprise.api.deployment.DeploymentContext;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;
import org.jvnet.hk2.annotations.Contract;

/**
 * ContainerFactory creates the appropriate Container instance
 * (StatefulSessionContainer, StatelessSessionContainer, EntityContainer, 
 * MessageBeanContainer) and initializes it.
 *
 * It is also a factory for EJBObject/Home instances which are needed
 * by the Protocol Manager when a remote invocation arrives.
 *
 */
@Contract
public interface ContainerFactory {

    /**
     * Create the appropriate Container instance and initialize it.
     * @param ejbDescriptor the deployment descriptor of the EJB
			    for which a container is to be created.
     */
    Container createContainer(EjbDescriptor ejbDescriptor, 
			      ClassLoader loader, 
			      DeploymentContext deployContext)
  	throws Exception;


}
