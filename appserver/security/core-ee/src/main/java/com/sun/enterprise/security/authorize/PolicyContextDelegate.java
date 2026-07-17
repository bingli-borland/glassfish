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


package com.sun.enterprise.security.authorize;

import com.astra.enterprise.api.invocation.ComponentInvocation;
import org.jvnet.hk2.annotations.Contract;

import java.lang.reflect.Method;

@Contract
public interface PolicyContextDelegate {

    Object getEnterpriseBean(ComponentInvocation inv);

    public Object getEJbArguments(ComponentInvocation inv);

    public Object getSOAPMessage(ComponentInvocation inv);

    public void setSOAPMessage(Object message, ComponentInvocation inv);

    public boolean authorize(ComponentInvocation inv, Method m) throws Exception;
}
