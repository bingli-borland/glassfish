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


package com.sun.enterprise.tools.verifier.tests.appclient;

import com.sun.enterprise.deployment.ApplicationClientDescriptor;
import com.sun.enterprise.deployment.BundleDescriptor;
import com.astra.enterprise.deployment.common.Descriptor;
import com.sun.enterprise.deployment.EntityManagerReferenceDescriptor;
import com.sun.enterprise.deployment.EntityManagerFactoryReferenceDescriptor;
import com.sun.enterprise.tools.verifier.tests.AbstractPUMatchingEMandEMFRefTest;

import java.util.Collection;

/**
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public class PUMatchingEMandEMFRefTest extends AbstractPUMatchingEMandEMFRefTest {
    protected ApplicationClientDescriptor getBundleDescriptor(Descriptor descriptor) {
        return ApplicationClientDescriptor.class.cast(descriptor);
    }

    protected Collection<EntityManagerReferenceDescriptor>
            getEntityManagerReferenceDescriptors(Descriptor descriptor) {
        return ApplicationClientDescriptor.class.cast(descriptor)
                .getEntityManagerReferenceDescriptors();
    }
    
    protected Collection<EntityManagerFactoryReferenceDescriptor>
            getEntityManagerFactoryReferenceDescriptors(Descriptor descriptor) {
        return ApplicationClientDescriptor.class.cast(descriptor)
                .getEntityManagerFactoryReferenceDescriptors();
    }
    
}
