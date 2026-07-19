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


package com.astra.enterprise.ha.store.apt.processor;

import com.sun.mirror.declaration.ParameterDeclaration;

/**
 * @author Mahesh Kannan
 */
public interface MethodVisitor {

    public void visit(String methodName, String attrName, String javaDoc, ParameterDeclaration paramType);

}
