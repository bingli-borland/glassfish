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


package com.astra.enterprise.ejb.deployment.descriptor;

import java.io.Serializable;

import com.sun.enterprise.deployment.MethodDescriptor;

/**
 * Contains information about a stateful session bean init method.
 */ 

public class EjbInitInfo implements Serializable 
{
    private MethodDescriptor beanMethod;
    private MethodDescriptor createMethod;

    public MethodDescriptor getBeanMethod() {
        return beanMethod;
    }

    public void setBeanMethod(MethodDescriptor method) {
        beanMethod = method;
    }

    public MethodDescriptor getCreateMethod() {
        return createMethod;
    }

    public void setCreateMethod(MethodDescriptor method) {
        createMethod = method;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("bean method = " + beanMethod + "\t");
        sb.append("create method = " + createMethod + "\t");
        return sb.toString();
    }
}

