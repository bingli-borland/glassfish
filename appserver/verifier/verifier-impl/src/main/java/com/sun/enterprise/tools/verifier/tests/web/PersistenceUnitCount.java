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


package com.sun.enterprise.tools.verifier.tests.web;

import com.astra.enterprise.deployment.common.Descriptor;
import com.sun.enterprise.deployment.WebBundleDescriptor;
import com.sun.enterprise.tools.verifier.tests.AbstractPersistenceUnitCount;


/**
 * @author bshankar@sun.com
 * @see AbstractPersistenceUnitCount
 */
public class PersistenceUnitCount extends AbstractPersistenceUnitCount {
    
    protected WebBundleDescriptor getRootDescriptor(Descriptor descriptor) {
        return WebBundleDescriptor.class.cast(descriptor);
    }
    
}

