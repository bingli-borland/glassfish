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
import com.sun.enterprise.deployment.EntityManagerReferenceDescriptor;
import com.sun.enterprise.deployment.EntityManagerFactoryReferenceDescriptor;
import com.sun.enterprise.tools.verifier.tests.AbstractPUMatchingEMandEMFRefTest;

import java.util.Collection;

/**
 * @author Sanjeeb.Sahoo@Sun.COM
 * @see AbstractPUMatchingEMRefTest
 */
public class PUMatchingEMandEMFRefTest extends AbstractPUMatchingEMandEMFRefTest {

    protected Collection<EntityManagerReferenceDescriptor>
            getEntityManagerReferenceDescriptors(Descriptor descriptor) {
        return EjbDescriptor.class.cast(descriptor)
                .getEntityManagerReferenceDescriptors();
    }

    protected Collection<EntityManagerFactoryReferenceDescriptor>
            getEntityManagerFactoryReferenceDescriptors(Descriptor descriptor) {
        return EjbDescriptor.class.cast(descriptor)
                .getEntityManagerFactoryReferenceDescriptors();
    }
    
    protected EjbBundleDescriptor getBundleDescriptor(Descriptor descriptor) {
        return EjbDescriptor.class.cast(descriptor).getEjbBundleDescriptor();
    }
}
