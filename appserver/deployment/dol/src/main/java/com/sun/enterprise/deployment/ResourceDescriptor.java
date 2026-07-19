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

/**
 * Created with IntelliJ IDEA.
 * User: naman
 * Date: 19/11/12
 * Time: 2:42 PM
 * To change this template use File | Settings | File Templates.
 */
public class ResourceDescriptor extends Descriptor {

    private MetadataSource metadataSource = MetadataSource.XML;

    private String resourceId;

    private JavaEEResourceType resourceType;

    public ResourceDescriptor() {

    }

    public ResourceDescriptor(ResourceDescriptor resourceDescriptor) {
        super(resourceDescriptor);
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public JavaEEResourceType getResourceType() {
        return resourceType;
    }

    public void setResourceType(JavaEEResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public MetadataSource getMetadataSource() {
        return metadataSource;
    }

    public void setMetadataSource(MetadataSource metadataSource) {
        this.metadataSource = metadataSource;
    }

}
