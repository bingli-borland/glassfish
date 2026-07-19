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


package com.sun.enterprise.tools.apt;

import javax.lang.model.element.ElementKind;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import java.util.HashSet;
import java.util.Set;

/**
 * Recursively decent all the super classes and super interfaces.
 *
 * @author Kohsuke Kawaguchi
 */
abstract class TypeHierarchyVisitor<P> {
    /**
     * {@link DeclaredType}s whose contracts are already checked.
     */
    protected final Set<TypeElement> visited = new HashSet<TypeElement>();

    protected void check(TypeElement d, P param) {
        if (ElementKind.CLASS.equals(d.getKind()))
            checkClass(d, param);
        else
            checkInterface(d, param);
    }

    protected void checkInterface(TypeElement id, P param) {
        checkSuperInterfaces(id,param);
    }

    protected void checkClass(TypeElement cd, P param) {
        TypeMirror sc = cd.getSuperclass();
        if (sc.getKind().equals(TypeKind.NONE))
            check((TypeElement) ((DeclaredType) sc).asElement(), param);

        checkSuperInterfaces(cd,param);
    }

    protected void checkSuperInterfaces(TypeElement d, P param) {
        for (TypeMirror intf : d.getInterfaces()) {
            TypeElement i = (TypeElement) ((DeclaredType) intf).asElement();
            if(visited.add(i)) {
                check(i,param);
            }
        }
    }
}
