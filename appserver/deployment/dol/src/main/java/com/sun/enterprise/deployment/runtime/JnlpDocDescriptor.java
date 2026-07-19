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


package com.sun.enterprise.deployment.runtime;

import com.sun.enterprise.deployment.BundleDescriptor;

/**
 * Descriptor definition for
 * <sun-application-client>
 *   <java-web-start-support>
 *     <jnlp-ref>
 *
 * @author tjquinn
 */
public class JnlpDocDescriptor extends RuntimeDescriptor {

    public static final String HREF = "href";
    
    private BundleDescriptor bundleDescriptor;
    private String href;

    public void setBundleDescriptor(BundleDescriptor bundle) {
        bundleDescriptor = bundle;
    }

    public BundleDescriptor getBundleDescriptor() {
        return bundleDescriptor;
    }

    public String getHref() {
        return href;
    }

    public void setHref(String href) {
        this.href = href;
    }
}
