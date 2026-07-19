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


package com.sun.enterprise.deployment.annotation.context;

import com.sun.enterprise.deployment.types.ServiceReferenceContainer;

/**
 * Interface defines a context capable of containing service references
 *
 * @author Jerome Dochez
 */
public interface ServiceReferenceContainerContext {
    
    public ServiceReferenceContainer[] getServiceRefContainers();
    
}
