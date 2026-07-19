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

import com.astra.enterprise.deployment.common.Descriptor;
import com.astra.enterprise.deployment.common.JavaEEResourceType;
import java.util.Set;

/**
 * This class is used to defined common descriptor elements which is shared by classes which implements BundleDescriptor.
 * User: naman mehta
 * Date: 22/5/12
 * Time: 3:58 PM
 * To change this template use File | Settings | File Templates.
 */
public abstract class CommonResourceDescriptor extends Descriptor {

    ResourceDescriptorRegistry resourceDescriptorRegistry = new ResourceDescriptorRegistry();

    protected CommonResourceDescriptor() {
    }

    protected CommonResourceDescriptor(Descriptor other) {
        super(other);
    }

    public void addResourceDescriptor(ResourceDescriptor descriptor) {
        resourceDescriptorRegistry.addResourceDescriptor(descriptor);
    }

    public void removeResourceDescriptor(ResourceDescriptor descriptor) {
        resourceDescriptorRegistry.removeResourceDescriptor(descriptor.getResourceType(),descriptor);
    }

    public Set<ResourceDescriptor> getResourceDescriptors(JavaEEResourceType type) {
        return resourceDescriptorRegistry.getResourceDescriptors(type);
    }

    protected ResourceDescriptor getResourceDescriptor(JavaEEResourceType type, String name) {
        return resourceDescriptorRegistry.getResourceDescriptor(type,name);
    }

    public Set<ResourceDescriptor> getAllResourcesDescriptors() {
        return resourceDescriptorRegistry.getAllResourcesDescriptors();
    }

    public Set<ResourceDescriptor> getAllResourcesDescriptors(Class givenClazz) {
        return resourceDescriptorRegistry.getAllResourcesDescriptors(givenClazz);
    }

}
