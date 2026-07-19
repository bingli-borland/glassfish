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

import com.sun.enterprise.deployment.EjbReferenceDescriptor;

import javax.naming.NamingException;
import javax.naming.Context;

import org.jvnet.hk2.annotations.Contract;

@Contract
public interface EjbNamingReferenceManager {

    public Object resolveEjbReference(EjbReferenceDescriptor ejbRefDesc, Context namingContext)
        throws NamingException;

    public boolean isEjbReferenceCacheable(EjbReferenceDescriptor ejbRefDesc);

    public Object getEJBContextObject(String contextType);
    
}
