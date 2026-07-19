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

import com.sun.enterprise.tools.verifier.tests.ejb.homeintf.HomeInterfaceClassExist;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;


/** 
 * Home Interface test.  
 * Verify that the bean home interface class exist and is loadable.
 * @author Sheetal Vartak
 */
public class RemoteHomeInterfaceClassExist extends HomeInterfaceClassExist { 

    protected String getHomeInterfaceName(EjbDescriptor descriptor) {
	return descriptor.getHomeClassName();
    }
    
 }
