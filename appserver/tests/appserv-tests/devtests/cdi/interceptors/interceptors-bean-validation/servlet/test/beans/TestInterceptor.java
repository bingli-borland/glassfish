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
import javax.interceptor.AroundConstruct;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

@CDITest
@Interceptor
public class TestInterceptor {

    public static boolean aroundConstructCalled = false;
    public static int     aroundConstructInvocationCount = 0;

    public static boolean aroundInvokeCalled = false;
    public static int     aroundInvokeInvocationCount = 0;

    public static String  errorMessage = "";

    @AroundConstruct
    public void interceptConstruction(InvocationContext ctx) throws Exception {

        System.out.println(getClass().getName() + "::AroundConstruct");

        aroundConstructCalled = true;
        aroundConstructInvocationCount++;

        ctx.proceed();
    }

    @AroundInvoke
    public Object interceptInvocation(InvocationContext ctx) throws Exception {

        System.out.println(getClass().getName() + "::AroundInvoke");

        aroundInvokeCalled = true;
        aroundInvokeInvocationCount++;

        return ctx.proceed();
    }

    public static void clear() {
        aroundConstructCalled = false;
        aroundConstructInvocationCount = 0;
        errorMessage = "";
    }

 }
