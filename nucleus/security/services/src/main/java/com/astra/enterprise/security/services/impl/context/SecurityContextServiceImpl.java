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


package com.astra.enterprise.security.services.impl.context;


import com.astra.enterprise.security.services.api.common.Attributes;
import com.astra.enterprise.security.services.api.context.SecurityContextService;
import com.astra.enterprise.security.services.impl.common.AttributesImpl;

import javax.inject.Singleton;
import org.jvnet.hk2.annotations.Service;

@Service
@Singleton
public class SecurityContextServiceImpl implements SecurityContextService {

	private Attributes envAttributes = new AttributesImpl();
	
	public Attributes getEnvironmentAttributes() {
		return envAttributes;
	}

}
