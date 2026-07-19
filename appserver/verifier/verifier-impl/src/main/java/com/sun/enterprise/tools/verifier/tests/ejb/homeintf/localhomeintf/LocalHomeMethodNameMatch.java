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

import com.sun.enterprise.tools.verifier.tests.ejb.homeintf.HomeMethodNameMatch;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

/** 
 * For each method defined in the home interface, there must be a matching
 * method in the enterprise Bean's class prefixed with ejbHome. 
 *
 * @author Sheetal Vartak
 * @version
 */
public class LocalHomeMethodNameMatch extends HomeMethodNameMatch {  
    
    protected String getHomeInterfaceName(EjbDescriptor descriptor) {
	return descriptor.getLocalHomeClassName();
    }
    protected String getSuperInterface() {
	return "javax.ejb.EJBLocalHome";
    }
}
