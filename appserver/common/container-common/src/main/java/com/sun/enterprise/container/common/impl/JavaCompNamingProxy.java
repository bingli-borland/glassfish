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


package com.sun.enterprise.container.common.impl;

import javax.inject.Inject;
import javax.naming.NamingException;

import com.astra.enterprise.api.admin.ProcessEnvironment;
import com.astra.enterprise.api.naming.NamedNamingObjectProxy;
import com.astra.enterprise.api.naming.NamespacePrefixes;
import org.jvnet.hk2.annotations.Service;

@Service
@NamespacePrefixes({ JavaCompNamingProxy.IN_APPCLIENT_CONTAINER })
public final class JavaCompNamingProxy implements NamedNamingObjectProxy {
	static final String IN_APPCLIENT_CONTAINER = "java:comp/InAppClientContainer";
	@Inject
	private ProcessEnvironment processEnv;

	@Override
	public Object handle(String name) throws NamingException {
		if (IN_APPCLIENT_CONTAINER.equals(name)) {
			Boolean isInAppClientContainer = Boolean.FALSE;
			if (processEnv.getProcessType() == ProcessEnvironment.ProcessType.ACC) {
				isInAppClientContainer = Boolean.TRUE;
			} else if (processEnv.getProcessType() == ProcessEnvironment.ProcessType.Other) {
				throw new NamingException("Lookup failed for '" + name + "'");
			}
			return isInAppClientContainer;
		}
		return null;
	}
}
