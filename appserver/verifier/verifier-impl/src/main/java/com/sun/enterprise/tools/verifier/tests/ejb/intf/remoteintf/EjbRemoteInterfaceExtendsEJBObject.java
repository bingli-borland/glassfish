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


package com.sun.enterprise.tools.verifier.tests.ejb.intf.remoteintf;

import com.sun.enterprise.deployment.MethodDescriptor;
import com.sun.enterprise.tools.verifier.tests.ejb.intf.ExtendsRightInterface;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

/**
 * Remote interface extends the EJBObject interface test.  
 * All enterprise beans remote interfaces must extend the EJBObject interface.
 * @author Sheetal Vartak
 */
public class EjbRemoteInterfaceExtendsEJBObject extends ExtendsRightInterface { 

    protected String getInterfaceName(EjbDescriptor descriptor) {
        return descriptor.getRemoteClassName();
    }
    
    protected String getSuperInterface() {
        return "javax.ejb.EJBObject";
    }
    
    protected String getInterfaceType() {
        return MethodDescriptor.EJB_REMOTE;
    }
}
