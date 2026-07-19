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


package com.sun.enterprise.container.common.spi;

import org.jvnet.hk2.annotations.Contract;

import com.sun.enterprise.deployment.BundleDescriptor;
import com.sun.enterprise.deployment.Application;
import com.sun.enterprise.deployment.ManagedBeanDescriptor;

/**
 * ManagedBeanManager provides an interface to various Java EE Managed Bean
 * component operations.
 */

@Contract
public interface ManagedBeanManager {

    public void loadManagedBeans(Application app);

    public void unloadManagedBeans(Application app);

    public Object getManagedBean(String globalJndiName) throws Exception;

    public <T> T createManagedBean(Class<T> managedBean) throws Exception;

    public <T> T createManagedBean(Class<T> managedBean, boolean invokePostConstruct) throws Exception;

    public <T> T createManagedBean(ManagedBeanDescriptor managedBeanDesc, Class<T> managedBeanClass) throws Exception;

    public <T> T createManagedBean(ManagedBeanDescriptor managedBeanDesc, Class<T> managedBeanClass,
        boolean invokePostConstruct) throws Exception;

    public boolean isManagedBean(Object object);

    public void destroyManagedBean(Object managedBean);

    public void destroyManagedBean(Object managedBean, boolean validate);

    /**
     * Register an interceptor instance for all managed beans in the given module
     *
     * @param interceptorInstance
     * @param bundle BundleDescriptor (passed as object because we can't
     *        add a dependency on the DOL
     */
    public void registerRuntimeInterceptor(Object interceptorInstance, BundleDescriptor bundle);


}
