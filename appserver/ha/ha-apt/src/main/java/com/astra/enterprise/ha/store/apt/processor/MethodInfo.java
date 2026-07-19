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

import com.sun.mirror.declaration.MethodDeclaration;
import com.sun.mirror.declaration.ParameterDeclaration;
import com.sun.mirror.type.TypeMirror;
import org.glassfish.ha.store.annotations.Attribute;

/**
 * @author Mahesh Kannan
 */
public class MethodInfo {

    public enum MethodType {SETTER, VERSION};

    String attrName;

    MethodDeclaration getter;

    TypeMirror paramType;

    Attribute attrAnn;

    MethodType type;

}
