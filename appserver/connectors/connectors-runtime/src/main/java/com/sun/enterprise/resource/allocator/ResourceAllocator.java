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


package com.sun.enterprise.resource.allocator;

import com.sun.enterprise.resource.ResourceHandle;
import com.sun.appserv.connectors.internal.api.PoolingException;

import javax.resource.ResourceException;
import java.util.Set;

/**
 * @author Tony Ng
 */
public interface ResourceAllocator {

    public ResourceHandle createResource()
            throws PoolingException;

    public void fillInResourceObjects(ResourceHandle resource)
            throws PoolingException;

    public void closeUserConnection(ResourceHandle resource)
            throws PoolingException;

    public void destroyResource(ResourceHandle resource)
            throws PoolingException;

    public boolean matchConnection(ResourceHandle h);

    public boolean supportsReauthentication();

    public boolean isTransactional();

    public void cleanup(ResourceHandle resource) throws PoolingException;

    public boolean shareableWithinComponent();

    public Object getSharedConnection(ResourceHandle h)
            throws PoolingException;

    public Set getInvalidConnections(Set connectionSet)
            throws ResourceException;

    public boolean isConnectionValid(ResourceHandle resource);
    
    public boolean hasValidatingMCF();
}
