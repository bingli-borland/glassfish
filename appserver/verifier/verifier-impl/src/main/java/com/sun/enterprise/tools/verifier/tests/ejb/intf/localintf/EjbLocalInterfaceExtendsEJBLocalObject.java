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

import com.sun.enterprise.tools.verifier.tests.ejb.intf.ExtendsRightInterface;
import com.sun.enterprise.deployment.MethodDescriptor;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

/**
 * Local interfaces extend the EJBLocalObject interface test. 
 * All enterprise beans remote interfaces must extend the EJBObject interface and/or local interfaces must extend
 * the EJBLocalObject interface.
 * @author Sheetal Vartak
 */
public class EjbLocalInterfaceExtendsEJBLocalObject extends ExtendsRightInterface  { 

    protected String getInterfaceName(EjbDescriptor descriptor) {
        return descriptor.getLocalClassName();
    }
    
    protected String getSuperInterface() {
        return "javax.ejb.EJBLocalObject";
    }
    
    protected String getInterfaceType() {
        return MethodDescriptor.EJB_LOCAL;
    }
}
