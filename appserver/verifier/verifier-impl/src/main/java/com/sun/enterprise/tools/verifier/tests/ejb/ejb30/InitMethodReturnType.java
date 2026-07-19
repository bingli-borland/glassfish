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

import java.lang.reflect.Method;
import java.util.Set;

import com.astra.enterprise.ejb.deployment.descriptor.EjbInitInfo;
import com.astra.enterprise.ejb.deployment.descriptor.EjbSessionDescriptor;

import com.sun.enterprise.tools.verifier.Result;

/**
 * The Init annotation is used to specify the correspondence of a method on the 
 * bean class with a createMETHOD method for an adapted EJB 2.1 EJBHome and/or 
 * EJBLocalHome client view. 
 * The result type of such an Init method is required to be void.
 * 
 * @author Vikas Awasthi
 */
public class InitMethodReturnType extends SessionBeanTest {

    public Result check(EjbSessionDescriptor descriptor) {
        Set<EjbInitInfo> initMethods = descriptor.getInitMethods();
        for (EjbInitInfo initInfo : initMethods) {
            Method method = initInfo.getBeanMethod().getMethod(descriptor);
            if(!method.getReturnType().getName().equals("void")) {
                addErrorDetails(result, compName);
                result.failed(smh.getLocalString
                        (getClass().getName()+".failed",
                        "Wrong init method [ {0} ].",
                        new Object[] {method}));
            }
        }
        
        if(result.getStatus() != Result.FAILED) {
            addGoodDetails(result, compName);
            result.passed(smh.getLocalString
                    (getClass().getName()+".passed",
                    "Valid init method(s)."));
        }
        return result;
    }
}
