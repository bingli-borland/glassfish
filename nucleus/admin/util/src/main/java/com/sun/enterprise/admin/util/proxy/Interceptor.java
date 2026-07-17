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


package com.sun.enterprise.admin.util.proxy;

/**
 * A call interceptor
 */
public interface Interceptor {

    public void preInvoke(CallStack callStack);

    public void postInvoke(CallStack callStack);
}
