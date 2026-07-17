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


package endpoint;

public class SimpleInterceptor {

    @javax.interceptor.AroundInvoke
    public Object intercept(javax.interceptor.InvocationContext ic) {
        Object o = ic.getMethod().getName();
        System.out.println("Inside interceptor");
        return o;
    }
}
