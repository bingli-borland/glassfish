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


package com.sun.enterprise.tools.verifier.tests.ejb.ejb30;

import com.astra.enterprise.deployment.common.Descriptor;
import com.sun.enterprise.deployment.EjbBundleDescriptor;
import com.sun.enterprise.deployment.EjbDescriptor;
import com.sun.enterprise.tools.verifier.tests.AbstractPersistenceUnitCount;


/**
 * @author bshankar@sun.com
 * @see AbstractPersistenceUnitCount
 */
public class PersistenceUnitCount extends AbstractPersistenceUnitCount {
    
    protected EjbBundleDescriptor getRootDescriptor(Descriptor descriptor) {
        return EjbDescriptor.class.cast(descriptor).getEjbBundleDescriptor();
    }
    
}

