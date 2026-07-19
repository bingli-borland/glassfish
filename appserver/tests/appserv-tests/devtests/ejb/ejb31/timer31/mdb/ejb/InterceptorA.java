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


package com.acme;

import javax.interceptor.AroundInvoke;
import javax.interceptor.AroundTimeout;
import javax.interceptor.InvocationContext;

public class InterceptorA {

    @AroundInvoke
    @AroundTimeout
    Object aroundTimeout(InvocationContext ctx) throws Exception {
        MessageBean bean = (MessageBean)ctx.getTarget();
        java.lang.reflect.Method m = ctx.getMethod();
        if (m != null)
            bean.mname = m.getName();
        return ctx.proceed();
    }
   
}
