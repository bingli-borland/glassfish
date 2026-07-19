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


package com.sun.enterprise.container.common.spi;

import org.jvnet.hk2.annotations.Contract;

import com.sun.enterprise.container.common.spi.util.InterceptorInfo;


/**
 * A factory for creating an interceptor builder. An interceptor builder abstracts out
 * the resources needed to create a proxy for invoking a target object with interceptors.
 * There is typically one instance of an interceptor builder per target class ,and one
 * interceptor invoker per target class instance.  
 */

@Contract
public interface JavaEEInterceptorBuilderFactory {

    public JavaEEInterceptorBuilder createBuilder(InterceptorInfo info) throws Exception;

    /**
     * Tests if a given object is a client proxy associated with an interceptor invoker.
     */
    public boolean isClientProxy(Object obj);
    

}
