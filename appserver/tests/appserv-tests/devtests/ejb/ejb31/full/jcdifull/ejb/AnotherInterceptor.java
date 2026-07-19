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


package test.beans.interceptors;

import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

import com.acme.StatelessBean;

@Interceptor
@Another
public class AnotherInterceptor {

    @AroundInvoke
    public Object process(InvocationContext ctx) throws Exception {
        System.err.println("====> AnotherInterceptor::AroundInvoke");
        if ((ctx.getTarget() instanceof StatelessBean) && ctx.getMethod().getName().equals("hello")) {
            StatelessBean sb = (StatelessBean)ctx.getTarget();
            sb.interceptorCalled(1);
        }
        return ctx.proceed();
    }

 }
