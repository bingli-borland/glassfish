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

import javax.enterprise.inject.spi.Interceptor;

/**
 * Contains information about 1 ejb interceptor.
 */ 

public class EjbInterceptor extends InterceptorDescriptor
{

    private EjbBundleDescriptor ejbBundleDescriptor;
    private boolean cdiInterceptor = false;
    private Interceptor interceptor;

    public EjbBundleDescriptor getEjbBundleDescriptor() {
	    return ejbBundleDescriptor;
    }

    public void setEjbBundleDescriptor(EjbBundleDescriptor bundleDescriptor) {
	    ejbBundleDescriptor = bundleDescriptor;
        super.setBundleDescriptor(bundleDescriptor);
    }

    public String toString() {
        return "EjbInterceptor class = " + getInterceptorClassName();
    }

    public void setCDIInterceptor(boolean flag) {
        cdiInterceptor = flag;
    }

    public boolean isCDIInterceptor() {
        return cdiInterceptor;
    }

    /**
     * @return The interceptor.  May be null when CDI is not enabled.
     */
    public Interceptor getInterceptor() {
        return interceptor;
    }

    public void setInterceptor( Interceptor interceptor ) {
        this.interceptor = interceptor;
    }
}
