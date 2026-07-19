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

import com.sun.enterprise.tools.verifier.tests.ejb.homeintf.HomeInterfaceExtendsRightInterface;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

/** 
 * Extends the EJBHome Interface test.  
 * All enterprise beans home interface's must extend the EJBHome interface.
 * @author Sheetal Vartak
 */
public class RemoteHomeInterfaceExtendsEJBHome extends HomeInterfaceExtendsRightInterface { 

    protected String getHomeInterfaceName(EjbDescriptor descriptor) {
	return descriptor.getHomeClassName();
    }
     protected String getSuperInterface() {
	 return "javax.ejb.EJBHome";
    }

}
