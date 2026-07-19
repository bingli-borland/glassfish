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


package com.sun.enterprise.tools.verifier.tests.ejb.intf.localintf;

import com.sun.enterprise.tools.verifier.tests.ejb.intf.InterfacePublic;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

import java.util.Set;

/** 
 * Declare local interface as public interface test.  
 * All enterprise bean local interfaces must be declared as public.
 * @author Sheetal Vartak
 */
public class EjbLocalInterfacePublic extends InterfacePublic { 
    
    protected Set<String> getInterfaceNames(EjbDescriptor descriptor) {
        Set<String> intfs = descriptor.getLocalBusinessClassNames();
        if(descriptor.getLocalClassName() != null)
            intfs.add(descriptor.getLocalClassName());
        return intfs;
    }
}
