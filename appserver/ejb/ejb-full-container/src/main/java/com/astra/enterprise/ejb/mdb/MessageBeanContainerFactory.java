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


package com.astra.enterprise.ejb.mdb;

import com.sun.ejb.containers.BaseContainerFactory;
import javax.inject.Singleton;
import com.astra.enterprise.api.deployment.DeploymentContext;
import com.sun.enterprise.security.SecurityManager;
import org.jvnet.hk2.annotations.Service;
import com.sun.ejb.Container;
import com.sun.ejb.ContainerFactory;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;
import com.astra.enterprise.ejb.deployment.descriptor.EjbMessageBeanDescriptor;

@Service(name = "MessageBeanContainerFactory")
@Singleton
public final class MessageBeanContainerFactory extends
        BaseContainerFactory implements ContainerFactory {
  @Override
  public Container createContainer(EjbDescriptor ejbDescriptor,
                                   ClassLoader loader,
                                   DeploymentContext deployContext)
          throws Exception {
      SecurityManager sm = getSecurityManager(ejbDescriptor);
    MessageBeanContainer mdbContainer = new MessageBeanContainer
            (ejbDescriptor, loader, sm);
    return mdbContainer;
  }
}
