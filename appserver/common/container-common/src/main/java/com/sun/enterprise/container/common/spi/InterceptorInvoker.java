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


import java.lang.reflect.Method;

/**
 */

public interface InterceptorInvoker {

    public Object getProxy();

    public Object getTargetInstance();

    public Object[] getInterceptorInstances();

    public void invokeAroundConstruct() throws Exception;

    public void invokePostConstruct() throws Exception;

    public void invokePreDestroy() throws Exception;

}
