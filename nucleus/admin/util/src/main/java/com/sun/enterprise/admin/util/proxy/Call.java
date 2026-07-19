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


package com.sun.enterprise.admin.util.proxy;

import java.lang.reflect.Method;

/**
 * Represents a method call (or invocation)
 */
public class Call {

    private Method method;
    private Object[] arguments;
    private CallState callState = CallState.IN_PROCESS;
    private Throwable failureReason;
    private Object result;
    
    public Call(Method m, Object[] args) {
        method = m;
        arguments = args;
    }

    public Method getMethod() {
        return method;
    }

    public Object[] getArguments() {
        return arguments;
    }

    public CallState getState() {
        return callState;
    }

    public void setState(CallState state) {
        callState = state;
    }

    public Object getResult() {
        return result;
    }

    public void setResult(Object result) {
        this.result = result;
    }

    public Throwable getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(Throwable reason) {
        failureReason = reason;
    }
}
