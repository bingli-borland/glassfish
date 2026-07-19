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


package com.sun.enterprise.deployment;

import java.util.Vector;

import com.astra.enterprise.deployment.common.Descriptor;

/**
 * Created by IntelliJ IDEA.
 * User: naman
 * Date: 24/5/12
 * Time: 11:23 AM
 * To change this template use File | Settings | File Templates.
 */
public class CommonResourceValidator {

    private Descriptor descriptor;

    private String jndiName;

    private Vector scope;


    public CommonResourceValidator(Descriptor descriptor,String jndiName, Vector scope) {
        this.setDescriptor(descriptor);
        this.setJndiName(jndiName);
        this.setScope(scope);
    }

    public Descriptor getDescriptor() {
        return descriptor;
    }

    public void setDescriptor(Descriptor descriptor) {
        this.descriptor = descriptor;
    }

    public String getJndiName() {
        return jndiName;
    }

    public void setJndiName(String jndiName) {
        this.jndiName = jndiName;
    }

    public Vector getScope() {
        return scope;
    }

    public void setScope(Vector scope) {
        this.scope = scope;
    }
}
