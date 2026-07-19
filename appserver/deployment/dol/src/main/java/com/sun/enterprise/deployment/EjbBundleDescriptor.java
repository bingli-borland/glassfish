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


package com.sun.enterprise.deployment;

import java.util.Set;

import com.sun.enterprise.deployment.types.EjbReferenceContainer;
import com.sun.enterprise.deployment.types.MessageDestinationReferenceContainer;
import com.sun.enterprise.deployment.types.ResourceEnvReferenceContainer;
import com.sun.enterprise.deployment.types.ResourceReferenceContainer;
import com.sun.enterprise.deployment.types.ServiceReferenceContainer;

/**
 * I represent all the configurable deployment information contained in
 * an EJB JAR.
 *
 * @author Danny Coward
 */

public abstract class EjbBundleDescriptor extends CommonResourceBundleDescriptor
    implements WritableJndiNameEnvironment, EjbReferenceContainer,
               ResourceEnvReferenceContainer, ResourceReferenceContainer,
               ServiceReferenceContainer, MessageDestinationReferenceContainer {
 
    public abstract Set<EjbInterceptor> getInterceptors();
    public abstract EjbInterceptor getInterceptorByClassName(String className);
    public abstract EjbDescriptor getEjbByName(String name);
    public abstract boolean hasEjbByName(String name);
    public abstract Set<? extends EjbDescriptor> getEjbs();
    public abstract EjbDescriptor[] getEjbByClassName(String className);
    public abstract Set<ServiceReferenceDescriptor> getEjbServiceReferenceDescriptors();
    public abstract EjbDescriptor[] getEjbBySEIName(String className);
    public abstract Boolean getDisableNonportableJndiNames();

}
