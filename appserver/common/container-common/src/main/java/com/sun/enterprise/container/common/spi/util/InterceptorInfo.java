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


package com.sun.enterprise.container.common.spi.util;


import com.sun.enterprise.deployment.InterceptorDescriptor;

import java.util.*;

import java.lang.reflect.Method;

/**
 */

public class InterceptorInfo {

    private List aroundConstructInterceptors = new LinkedList();
    private List postConstructInterceptors = new LinkedList();
    private List preDestroyInterceptors = new LinkedList();

    private Map<Method, List> aroundInvokeChains = new HashMap<Method, List>();

    private Set<String> interceptorClassNames = new HashSet<String>();

    // True if a system interceptor needs to be added dynamically
    private boolean supportRuntimeDelegate;

    private Object targetObjectInstance;
    private Class targetClass;

    private boolean hasTargetClassAroundInvoke = false;

    public void setTargetObjectInstance(Object instance) {
        targetObjectInstance = instance;
    }

    public Object getTargetObjectInstance() {
        return targetObjectInstance;
    }

    public void setTargetClass(Class targetClass) {
        this.targetClass = targetClass;
    }

    public Class getTargetClass() {
        return this.targetClass;
    }

    public void setAroundConstructInterceptors(List interceptors) {
        aroundConstructInterceptors = interceptors;
    }

    public List getAroundConstructInterceptors() {
        return new LinkedList(aroundConstructInterceptors);
    }

    public void setPostConstructInterceptors(List interceptors) {
        postConstructInterceptors = interceptors;
    }

    public List getPostConstructInterceptors() {
        return new LinkedList(postConstructInterceptors);
    }

    public void setPreDestroyInterceptors(List interceptors) {
        preDestroyInterceptors = interceptors;
    }

    public List getPreDestroyInterceptors() {
        return new LinkedList(preDestroyInterceptors);
    }

    public void setInterceptorClassNames(Set<String> names) {
        interceptorClassNames = new HashSet<String>(names);
    }

    public Set<String> getInterceptorClassNames() {
        return interceptorClassNames;
    }

    public void setAroundInvokeInterceptorChains(Map<Method, List> chains) {
        aroundInvokeChains = new HashMap<Method, List>(chains);
    }


    public void setHasTargetClassAroundInvoke(boolean flag) {
        hasTargetClassAroundInvoke = flag;
    }

    public boolean getHasTargetClassAroundInvoke() {
        return hasTargetClassAroundInvoke;
    }
     

    public List getAroundInvokeInterceptors(Method m) {

        return aroundInvokeChains.get(m);
    }

    public boolean getSupportRuntimeDelegate() {
        return supportRuntimeDelegate;
    }

    public void setSupportRuntimeDelegate(boolean flag) {
        supportRuntimeDelegate = flag;
    }
}
