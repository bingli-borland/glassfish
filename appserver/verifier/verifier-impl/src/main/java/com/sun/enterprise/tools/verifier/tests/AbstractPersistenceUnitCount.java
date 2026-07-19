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


package com.sun.enterprise.tools.verifier.tests;

import com.sun.enterprise.deployment.*;
import com.sun.enterprise.tools.verifier.Result;
import com.astra.enterprise.deployment.common.Descriptor;
import com.astra.enterprise.deployment.common.RootDeploymentDescriptor;

/**
 * Assertion :
 *
 *  persistemce.xml should have atleast one persistence unit.
 *
 * @author bshankar@sun.com
 */
public abstract class AbstractPersistenceUnitCount extends VerifierTest
        implements VerifierCheck {
    final static String className = AbstractPersistenceUnitCount.class.getName();
    
    public Result check(Descriptor descriptor) {
        
        RootDeploymentDescriptor rootDescriptor = getRootDescriptor(descriptor);
        
        Result result = getInitializedResult();
        addErrorDetails(result,
                getVerifierContext().getComponentNameConstructor());
        result.setStatus(Result.PASSED); //default status is PASSED
        
        if(rootDescriptor.getExtensionsDescriptors(PersistenceUnitsDescriptor.class).size() == 0)
            result.setStatus(Result.NOT_APPLICABLE);
        
        for(PersistenceUnitsDescriptor pus : rootDescriptor.getExtensionsDescriptors(PersistenceUnitsDescriptor.class)) {
            if (pus.getPersistenceUnitDescriptors().size() == 0) {
                result.failed(
                        smh.getLocalString(
                        className + ".failed",
                        "persistence.xml in persistence unit root [ {0} ] has no persistence units.",
                        new Object[]{pus.getPuRoot()}));
            }
        }
        return result;
    }
    
    protected abstract RootDeploymentDescriptor getRootDescriptor(Descriptor descriptor);
    
}
