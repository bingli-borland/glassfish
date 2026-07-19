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


package com.sun.enterprise.tools.verifier.tests.ejb.homeintf.remotehomeintf;

import com.sun.enterprise.tools.verifier.tests.ejb.homeintf.HomeMethodModifiers;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

/** 
 * Home methods must be public and not static
 *
 * @author Jerome Dochez
 * @version
 */
public class RemoteHomeMethodModifiers extends HomeMethodModifiers {  
    
    protected String getHomeInterfaceName(EjbDescriptor descriptor) {
	return descriptor.getHomeClassName();
    }
    protected String getSuperInterface() {
	return "javax.ejb.EJBHome";
    }
}
