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
import com.sun.enterprise.deployment.EjbSessionDescriptor;
import com.sun.enterprise.deployment.EntityManagerReferenceDescriptor;
import com.sun.enterprise.tools.verifier.tests.AbstractPersistenceContextType;

import java.util.Collection;

/**
 * @author bshankar@sun.com
 * @see AbstractPersistenceContextType
 */
public class PersistenceContextType extends AbstractPersistenceContextType {
    
    protected Collection<EntityManagerReferenceDescriptor>
            getEntityManagerReferenceDescriptors(Descriptor descriptor) {
        return EjbDescriptor.class.cast(descriptor)
        .getEntityManagerReferenceDescriptors();
    }
    
    protected boolean isStatefulSessionBean(Descriptor d) {
        if (d instanceof EjbSessionDescriptor) {
            String stateType = ((EjbSessionDescriptor)d).getSessionType();
            if (EjbSessionDescriptor.STATEFUL.equals(stateType)) {
                return true;
            }
        }
        return false;
    }
}

