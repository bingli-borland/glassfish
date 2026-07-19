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


package test.beans.artifacts;

import javax.inject.Inject;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

import test.beans.nonmock.TestDependentBean;

@Interceptor
@Transactional(requiresNew=true, rolesAllowed={"admin", "manager"})
//the rolesAllowed value must be ignored as it s a non-binding attribute
public class RequiresNewTransactionInterceptor  {
    public static boolean aroundInvokeCalled = false;
    public static int aroundInvokeInvocationCount = 0;
    public static String errorMessage = "";
    
    @Inject
    TestDependentBean tb;
    
    @AroundInvoke
    public Object manageTransaction(InvocationContext ctx) throws Exception {
        System.out.println("RequiresNewTransactionInterceptor::AroundInvoke");
        if (tb == null) errorMessage="Dependency Injection " +
                "into TransactionInterceptor failed";
        aroundInvokeCalled = true;
        aroundInvokeInvocationCount ++;
        return ctx.proceed();
    }

    public static void clear() {
        aroundInvokeCalled = false;
        aroundInvokeInvocationCount = 0;
        errorMessage = "";
    }
 }
