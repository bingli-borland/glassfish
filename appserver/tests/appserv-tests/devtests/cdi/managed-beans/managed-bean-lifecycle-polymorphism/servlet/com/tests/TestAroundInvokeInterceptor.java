/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.tests;

import javax.interceptor.*;

@Tester @Interceptor
public class TestAroundInvokeInterceptor {
    public static int aroundInvokeCount = 0;

    public static void reset(){
        aroundInvokeCount = 0;
    }

   @AroundInvoke 
   public Object testMethod(InvocationContext ctx) throws Exception {
        System.out.println("TestAroundInvokeInterceptor:: aroundInvoke called - target:" + ctx.getTarget() + " , params:"+ ctx.getParameters());
        aroundInvokeCount ++;
        ctx.proceed();
        return null;
   }

}
