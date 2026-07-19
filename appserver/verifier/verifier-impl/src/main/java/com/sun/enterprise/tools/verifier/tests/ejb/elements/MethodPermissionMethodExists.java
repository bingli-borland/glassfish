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


package com.sun.enterprise.tools.verifier.tests.ejb.elements;

import com.sun.enterprise.deployment.MethodDescriptor;
import com.sun.enterprise.deployment.MethodPermission;
import com.sun.enterprise.tools.verifier.Result;
import com.sun.enterprise.tools.verifier.tests.ejb.EjbCheck;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;
import com.astra.enterprise.ejb.deployment.descriptor.EjbEntityDescriptor;
import com.astra.enterprise.ejb.deployment.descriptor.EjbSessionDescriptor;

import java.util.Collection;
import java.util.Map;

/** 
 * Methods used in method permission element of the deployment descriptor
 * must be methods defined in the enterprise bean's component and/or home 
 * interface.
 */
public class MethodPermissionMethodExists extends MethodsExist implements EjbCheck { 

    /** 
     * Methods used in method permission element of the deployment descriptor
     * must be methods defined in the enterprise bean's remote and/or home 
     * interface.
     * 
     * @param descriptor the Enterprise Java Bean deployment descriptor
     * @return <code>Result</code> the results for this assertion
     */
    public Result check(EjbDescriptor descriptor) {

        result = getInitializedResult();
        compName = getVerifierContext().getComponentNameConstructor();

        if ((descriptor instanceof EjbSessionDescriptor)  ||
                (descriptor instanceof EjbEntityDescriptor)) {
            Map<MethodPermission,
                    Collection<MethodDescriptor>> permissionedMethods = descriptor.getMethodPermissionsFromDD();
        
            if (permissionedMethods!=null) {

                for (MethodPermission methodPermission : permissionedMethods.keySet()) 
                    for (MethodDescriptor methodDescriptor : permissionedMethods.get(methodPermission)) 
                        checkMethodStyles(methodDescriptor, descriptor);
            }
        }

        if(result.getStatus() != Result.FAILED) {
            addGoodDetails(result, compName);
            result.passed(smh.getLocalString
                    (getClass().getName() + ".passed",
                    "Valid method permission method(s) found."));
        }
        return result;
    }
}

