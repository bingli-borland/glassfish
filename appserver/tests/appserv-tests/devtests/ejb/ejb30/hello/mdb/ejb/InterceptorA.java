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


package com.sun.s1asdev.ejb.ejb30.hello.mdb;

import javax.interceptor.AroundInvoke;
import javax.interceptor.InvocationContext;

public class InterceptorA {

    @AroundInvoke
    Object aroundTimeout(InvocationContext ctx) throws Exception {
        MessageBean bean = (MessageBean)ctx.getTarget();
        java.lang.reflect.Method m = ctx.getMethod();
        System.out.println("GGGG intercepting : " + m);
        if (m != null)
            bean.mname = m.getName();
        return ctx.proceed();
    }
   
}
