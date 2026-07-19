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


package com.sun.s1asdev.ejb.ejb30.interceptors.mdb;

import javax.interceptor.InvocationContext;
import javax.interceptor.AroundInvoke;

public class BaseInterceptor {

    private static int interceptorCount = 0 ;

    static int getCount() {
	return interceptorCount;
    }

    @AroundInvoke
    public Object intercept(InvocationContext inv)
	throws Exception
    {
	System.out.println("[mdb] Interceptor invoked...");
	interceptorCount++;
	return inv.proceed();
    }
}

