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


package com.oracle.cdi.cases.devtests.multiejb1;

import java.util.List;

import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

/**
 * @author jwells
 *
 */
@Interceptor
@RecordingInterceptor
public class Interceptor1 {
    
    @SuppressWarnings("unchecked")
    @AroundInvoke
    public Object intercept(InvocationContext context) throws Exception {
        Object params[] = context.getParameters();
        if (params.length != 1 || !(params[0] instanceof List)) {
            return context.proceed();
        }
        
        List<String> param = (List<String>) params[0];
        param.add(MultiBeansXmlEjb1.INTERCEPTOR1);
        
        return context.proceed();
    }

}
