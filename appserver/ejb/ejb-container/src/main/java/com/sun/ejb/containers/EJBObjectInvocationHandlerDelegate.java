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


package com.sun.ejb.containers;

import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/**
 * This class is used as a "proxy" or adapter between the remote business 
 * interface proxy and the EJBObjectInvocationHandler. An instance of this 
 * class is created for each remote business interface of a bean. All 
 * java.lang.Object methods are handled by this InvocationHandler itself 
 * while the business interface methods are delegated to the delegate 
 * (which is the EJBObjectInvocaionHandler). 
 *   
 * @author Kenneth Saks
 *
 */
public class EJBObjectInvocationHandlerDelegate
    implements InvocationHandler {

    private Class remoteBusinessIntfClass;
    private EJBObjectInvocationHandler delegate;
    
    EJBObjectInvocationHandlerDelegate(Class intfClass, 
                                       EJBObjectInvocationHandler delegate) {
        this.remoteBusinessIntfClass = intfClass;
        this.delegate = delegate;
    }
    
    public Object invoke(Object proxy, Method method, Object[] args) 
        throws Throwable {
        
        Class methodClass = method.getDeclaringClass();
        Object result = null;
        if( methodClass == java.lang.Object.class ) {
            result = InvocationHandlerUtil.invokeJavaObjectMethod
                (this, method, args);
        } else {
            result = delegate.invoke(remoteBusinessIntfClass, method, args);
        }
        
        return result;
    }
    
    

}
