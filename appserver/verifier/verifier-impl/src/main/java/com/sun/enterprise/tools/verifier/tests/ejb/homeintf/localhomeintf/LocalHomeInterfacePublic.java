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

import com.sun.enterprise.tools.verifier.tests.ejb.homeintf.HomeInterfacePublic;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

/**
 * All enterprise beans home interface's must be declared as public.
 * @author Sheetal Vartak
 */
public class LocalHomeInterfacePublic extends HomeInterfacePublic { 


   protected String getHomeInterfaceName(EjbDescriptor descriptor) {
	return descriptor.getLocalHomeClassName();
    }
}
