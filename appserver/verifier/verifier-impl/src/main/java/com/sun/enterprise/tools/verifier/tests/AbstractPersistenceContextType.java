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

import java.util.Collection;
import javax.persistence.PersistenceContextType;

/**
 * Assertion :
 *
 *  Only Stateful Session Bean can use EXTENDED persistence context type.
 *
 * @author bshankar@sun.com
 */
public abstract class AbstractPersistenceContextType extends VerifierTest
        implements VerifierCheck {
    final static String className = AbstractPersistenceContextType.class.getName();
    
    public Result check(Descriptor descriptor) {
        
        // initialize the result object
        Result result = getInitializedResult();
        addErrorDetails(result,
                getVerifierContext().getComponentNameConstructor());
        result.setStatus(Result.PASSED); //default status is PASSED
        
        if(!isStatefulSessionBean(descriptor)) {
            for (EntityManagerReferenceDescriptor emRefDesc : getEntityManagerReferenceDescriptors(descriptor)) {
                if(emRefDesc.getPersistenceContextType().equals(PersistenceContextType.EXTENDED)) {
                    String unitName = emRefDesc.getUnitName() == null ? "" : emRefDesc.getUnitName();
                    result.failed(
                            smh.getLocalString(className + ".failed", 
                            "Found a persistence unit by name [ {0} ] of EXTENDED context type.", new Object[]{unitName}));
                }
            }
        }
        return result;
    }
    
    protected abstract Collection<EntityManagerReferenceDescriptor>
            getEntityManagerReferenceDescriptors(Descriptor descriptor);
    
    protected abstract boolean isStatefulSessionBean(Descriptor d);
    
}
