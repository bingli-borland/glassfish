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


package com.sun.ejb.containers;

import com.sun.ejb.Container;
import com.sun.ejb.ContainerFactory;
import com.sun.enterprise.security.SecurityManager;
import javax.inject.Singleton;
import com.astra.enterprise.api.deployment.DeploymentContext;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;
import org.jvnet.hk2.annotations.Service;

@Service(name = "StatelessContainerFactory")
@Singleton
public class StatelessContainerFactory extends BaseContainerFactory implements
        ContainerFactory {
    @Override
    public Container createContainer(EjbDescriptor ejbDescriptor,
                                     ClassLoader loader,
                                     DeploymentContext deployContext)
            throws Exception {
        SecurityManager sm = getSecurityManager(ejbDescriptor);
        StatelessSessionContainer slsbContainer = new StatelessSessionContainer(ejbDescriptor,
                loader, sm);
        slsbContainer.initializeHome();
        return slsbContainer;
    }
}
