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


package test.ejb.stateless;

import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import javax.ejb.SessionContext;
import javax.interceptor.AroundInvoke;
import javax.interceptor.InvocationContext;

public class InterceptorB extends InterceptorA {
    @Resource SessionContext sessionCtx;

    @AroundInvoke
    Object aroundInvokeB(InvocationContext ctx) {
        return null;
    }  

    @PreDestroy
    void preDestroy() {
    }
}
