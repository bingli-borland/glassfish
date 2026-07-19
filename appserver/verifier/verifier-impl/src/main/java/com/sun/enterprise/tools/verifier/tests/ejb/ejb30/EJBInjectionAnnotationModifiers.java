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

import com.sun.enterprise.tools.verifier.tests.InjectionTargetTest;
import com.sun.enterprise.deployment.EjbDescriptor;
import com.sun.enterprise.deployment.InjectionCapable;

import java.util.List;

/**
 * The field or method where injection annotation is used may have any access 
 * qualifier (public , private , etc.) but must not be static or final.
 * 
 * @author Vikas Awasthi
 */
public class EJBInjectionAnnotationModifiers extends InjectionTargetTest {
    
    protected List<InjectionCapable> getInjectables(String className) {
        EjbDescriptor descriptor = (EjbDescriptor) getDescriptor();
        return descriptor.getInjectableResourcesByClass(getClassName());
    }

    protected String getClassName() {
        EjbDescriptor descriptor = (EjbDescriptor) getDescriptor();
        return descriptor.getEjbClassName();
    }
}
