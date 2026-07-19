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

import com.sun.mirror.type.TypeMirror;

/**
 * @author Mahesh Kannan
 */
public interface ClassVisitor {

    public void visit(String packageName, String javaDoc, String className);

    public void visitSetter(String methodName, String attrName, String javaDoc, TypeMirror paramType);

    public void visitVersionMethod(String methodName, String attrName, String javaDoc, TypeMirror paramType);

    public void visitEnd();

}
