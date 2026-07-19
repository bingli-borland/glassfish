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

import com.sun.enterprise.container.common.spi.util.ComponentEnvManager;
import com.astra.enterprise.deployment.common.ModuleDescriptor;
import org.glassfish.hk2.api.ServiceLocator;

import com.sun.enterprise.deployment.*;
import com.astra.enterprise.api.invocation.ComponentInvocation;
import java.util.Collection;

import com.astra.enterprise.api.invocation.InvocationManager;
import com.sun.enterprise.container.common.spi.ManagedBeanManager;

public class InternalInterceptorBindingImpl  {

    private ServiceLocator services;

    public InternalInterceptorBindingImpl(ServiceLocator services) {
        this.services = services;
    }

    public void registerInterceptor(Object systemInterceptor) {

        InvocationManager invManager = services.getService(InvocationManager.class);

        ComponentInvocation currentInv = invManager.getCurrentInvocation();

        if(currentInv == null) {
            throw new IllegalStateException("no current invocation");
        } else if (currentInv.getInvocationType() !=
                       ComponentInvocation.ComponentInvocationType.SERVLET_INVOCATION) {
            throw new IllegalStateException
                        ("Illegal invocation type : " +  currentInv.getInvocationType() +
                         ".  This operation is only available from a web app context");
        }

        ComponentEnvManager compEnvManager = services.getService(ComponentEnvManager.class);

        JndiNameEnvironment env = compEnvManager.getCurrentJndiNameEnvironment();

        BundleDescriptor webBundle = (BundleDescriptor) env;

        ModuleDescriptor moduleDesc = webBundle.getModuleDescriptor();

        // Register interceptor for EJB components
        if( EjbContainerUtilImpl.isInitialized() ) {

            Collection<EjbBundleDescriptor> ejbBundles =
                    moduleDesc.getDescriptor().getExtensionsDescriptors(EjbBundleDescriptor.class);

            if( ejbBundles.size() == 1) {

                EjbBundleDescriptor ejbBundle = ejbBundles.iterator().next();
                for(EjbDescriptor ejb : ejbBundle.getEjbs()) {
                    BaseContainer container =
                        EjbContainerUtilImpl.getInstance().getContainer(ejb.getUniqueId());
                    container.registerSystemInterceptor(systemInterceptor);

                }
            }

        }

        // Register interceptor for any managed beans
        // TODO Handle 299-enabled case
        ManagedBeanManager managedBeanManager = services.getService(ManagedBeanManager.class,
                "ManagedBeanManagerImpl");
        managedBeanManager.registerRuntimeInterceptor(systemInterceptor, webBundle);
    }
}
