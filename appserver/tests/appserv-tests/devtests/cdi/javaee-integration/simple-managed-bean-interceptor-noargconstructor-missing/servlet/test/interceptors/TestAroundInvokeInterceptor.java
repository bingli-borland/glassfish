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


package test.interceptors;

import javax.interceptor.*;

import test.beans.Tester;

@Tester @Interceptor
public class TestAroundInvokeInterceptor {
    public static int aroundInvokeCount = 0;

    public static void reset(){
        aroundInvokeCount = 0;
    }

   @AroundInvoke 
   public Object testMethod(InvocationContext ctx) throws Exception {
        System.out.println("TestAroundInvokeIntercetpr:: aroundInvoke called - target:" + ctx.getTarget() + " , params:"+ ctx.getParameters());
        aroundInvokeCount ++;
        ctx.proceed();
        return null;
   }

}
