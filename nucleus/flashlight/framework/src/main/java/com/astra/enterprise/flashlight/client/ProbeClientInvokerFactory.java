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


package com.astra.enterprise.flashlight.client;

import com.astra.enterprise.flashlight.FlashlightUtils;
import com.astra.enterprise.flashlight.impl.client.ReflectiveClientInvoker;
import com.astra.enterprise.flashlight.provider.FlashlightProbe;
import org.jvnet.hk2.annotations.Service;

import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import com.astra.enterprise.flashlight.impl.client.DTraceClientInvoker;

/**
 * @author Mahesh Kannan
 */
@Service
public class ProbeClientInvokerFactory {

    private static AtomicInteger clientMethodIdCounter =
            new AtomicInteger();

    protected static int getNextId() {
    	return clientMethodIdCounter.incrementAndGet();
    }
    
    public static ProbeClientInvoker createInvoker(Object target, Method method,
                                                   FlashlightProbe probe, String[] paramNames) {
        int invokerId = clientMethodIdCounter.incrementAndGet();

        return new ReflectiveClientInvoker(invokerId, target, method, paramNames, probe);
    }

    public static ProbeClientInvoker createInvoker(Object target, Method method,
                                                   FlashlightProbe probe) {
        return createInvoker(target, method, probe, FlashlightUtils.getParamNames(method));
    }


    public static ProbeClientInvoker createDTraceInvoker(FlashlightProbe probe)     {
        int invokerId = clientMethodIdCounter.incrementAndGet();
        return  new DTraceClientInvoker(invokerId, probe);
    }
}
