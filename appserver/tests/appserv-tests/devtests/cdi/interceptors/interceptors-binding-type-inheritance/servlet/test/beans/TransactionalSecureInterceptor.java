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

@Transactional @Secure @Interceptor
public class TransactionalSecureInterceptor {
    public static boolean aroundInvokeCalled = false;
    public static int aroundInvokeInvocationCount = 0;
    public static String errorMessage = "";
    
    @Inject
    TestRequestScopedBean tb;
    
    @AroundInvoke
    public Object manageTransaction(InvocationContext ctx) throws Exception {
        
        System.out.println("TransactionalSecureInterceptor::AroundInvoke");
        if (tb == null) errorMessage="Dependency Injection " +
                "into TransactionInterceptor failed";
        aroundInvokeCalled = true;
        aroundInvokeInvocationCount ++;
        tb.interceptorInvocationOrder.add(this.getClass().getCanonicalName());
        return ctx.proceed();
    }

    public static void clear() {
        aroundInvokeCalled = false;
        aroundInvokeInvocationCount = 0;
        errorMessage = "";
    }

}
