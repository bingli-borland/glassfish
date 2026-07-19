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


package com.astra.enterprise.flashlight.impl.core;

import com.astra.enterprise.flashlight.provider.FlashlightProbe;
import com.astra.enterprise.flashlight.provider.ProbeRegistry;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Singleton;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author Mahesh Kannan
 */
@Service
@Singleton
public class ProbeFactory {

	private static AtomicInteger counter = new AtomicInteger();

	static ProbeRegistry probeRegistry = ProbeRegistry.getInstance();

	public static FlashlightProbe createProbe(Class providerClazz,
			String moduleProviderName, String moduleName,
			String probeProviderName, String probeName, String[] paramNames,
			Class[] paramTypes, boolean self, boolean hidden) {
	    return createProbe(providerClazz, moduleProviderName, moduleName, probeProviderName,
	            probeName, paramNames, paramTypes, self, hidden,
	            false, false, false, null); // not stateful, no profile names
	}

	public static FlashlightProbe createProbe(Class providerClazz,
	        String moduleProviderName, String moduleName,
	        String probeProviderName, String probeName, String[] paramNames,
	        Class[] paramTypes, boolean self, boolean hidden,
	        boolean stateful, boolean statefulReturn, boolean statefulException,
	        String [] profileNames) {
	    int id = counter.incrementAndGet();
	    FlashlightProbe probe = new FlashlightProbe(id, providerClazz,
	            moduleProviderName, moduleName, probeProviderName, probeName,
	            paramNames, paramTypes, self, hidden, stateful, statefulReturn,
	            statefulException, profileNames);

	    probeRegistry.registerProbe(probe);
	    return probe;
	}

}
