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


package com.sun.enterprise.tools.verifier.tests.ejb.homeintf.localhomeintf;

import com.sun.enterprise.tools.verifier.tests.ejb.homeintf.HomeMethodModifiers;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

/** 
 * Home methods must be public and not static
 *
 * @author Sheetal Vartak
 * @version
 */
public class LocalHomeMethodModifiers extends HomeMethodModifiers {  
    
   protected String getHomeInterfaceName(EjbDescriptor descriptor) {
	return descriptor.getLocalHomeClassName();
    }
    protected String getSuperInterface() {
	return "javax.ejb.EJBLocalHome";
    }
}
