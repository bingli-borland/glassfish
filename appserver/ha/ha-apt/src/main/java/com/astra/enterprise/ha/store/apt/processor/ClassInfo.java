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

import com.sun.mirror.declaration.ClassDeclaration;

import java.util.ArrayList;
import java.util.Collection;

/**
 * @author Mahesh Kannan
 */
public class ClassInfo {

    private ClassDeclaration classDecl;

    private String javaDoc;

    private Collection<MethodInfo> methodInfos
           = new ArrayList<MethodInfo>();

    public ClassInfo(ClassDeclaration classDecl) {
        this.classDecl = classDecl;
    }

    public void setJavaDoc(String javaDoc) {
        this.javaDoc = javaDoc;
    }

    public ClassDeclaration getClassDeclaration() {
        return classDecl;
    }

    public String getJavaDoc() {
        return javaDoc;
    }

    public Collection<MethodInfo> getMethodInfos() {
        return methodInfos;
    }

    void addMethodInfo(MethodInfo info) {
        methodInfos.add(info);
    }
}
