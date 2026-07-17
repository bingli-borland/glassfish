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


package com.sun.enterprise.container.common.spi;


/**
 * Provides an abstraction for invoking javax.interceptor
 * callbacks and around invoke methods on a target instance.
 */

public interface JavaEEInterceptorBuilder {

    public InterceptorInvoker createInvoker(Object targetInstance) throws Exception;

    public void addRuntimeInterceptor(Object interceptor);


}
