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


package com.sun.enterprise.deployment.types;

import com.sun.enterprise.deployment.ServiceReferenceDescriptor;

import java.util.Set;

/**
 * This interface defines the behaviour of a Java EE component containaing 
 * web service references
 * Note from the author, I hate being so verbose with method names but 
 * I follow the current design pattern. should be fixed one day
 *
 * @author Jerome Dochez
 */
public interface ServiceReferenceContainer {
    
    /** 
     * get a particular service reference by name
     */
    public ServiceReferenceDescriptor getServiceReferenceByName(String name);
    
    /** 
     * return the list of service references
     */
    public Set getServiceReferenceDescriptors();
    
    /**
     * Add a new service reference
     */
    public void addServiceReferenceDescriptor(ServiceReferenceDescriptor descriptor);
    
    /**
     * remove a service reference
     */
    public void removeServiceReferenceDescriptor(ServiceReferenceDescriptor descriptor);
}
