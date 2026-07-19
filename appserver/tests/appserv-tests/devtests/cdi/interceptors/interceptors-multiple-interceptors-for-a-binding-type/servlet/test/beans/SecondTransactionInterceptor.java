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


package test.beans;

import javax.inject.Inject;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

@Transactional
@Interceptor
public class SecondTransactionInterceptor {
    public static boolean aroundInvokeCalled = false;
    public static int aroundInvokeInvocationCount = 0;
    @Inject
    TestRequestScopedBean tb;

    @AroundInvoke
    public Object manageTransaction(InvocationContext ctx) throws Exception {
        System.out.println("SecondTransactionInterceptor::AroundInvoke");
        aroundInvokeCalled = true;
        aroundInvokeInvocationCount ++;
        tb.interceptorInvocationOrder.add(this.getClass().getCanonicalName());
        return ctx.proceed();
    }

}
