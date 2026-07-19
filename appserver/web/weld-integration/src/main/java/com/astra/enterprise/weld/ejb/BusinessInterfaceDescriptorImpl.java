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


package com.astra.enterprise.weld.ejb;

import org.jboss.weld.ejb.spi.BusinessInterfaceDescriptor;

/**
 */
public class BusinessInterfaceDescriptorImpl<T> implements BusinessInterfaceDescriptor<T>
{
    
    private Class<T> clientViewType;


    public BusinessInterfaceDescriptorImpl(Class<T> clientViewType) {
	    this.clientViewType = clientViewType;
    }

    /**
    * Gets the business interface class
    */
    public Class<T> getInterface() {
	    return clientViewType;
    }

}
