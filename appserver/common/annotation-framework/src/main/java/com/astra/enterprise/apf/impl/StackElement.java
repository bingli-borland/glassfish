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


package com.astra.enterprise.apf.impl;

import java.lang.annotation.ElementType;
import java.lang.reflect.AnnotatedElement;

/**
 * This class represent a stack element as the AnnotationContext
 * will use to store the visited AnnotatedElements.
 *
 * @author Jerome Dochez
 */
class StackElement {

    private final ElementType type;
    private final AnnotatedElement element;
    
    /** Creates a new instance of StackElement */
    public StackElement(ElementType type, AnnotatedElement element) {
        this.type = type;
        this.element = element;
    }
    
    ElementType getElementType() {
        return type;
    }
    
    AnnotatedElement getAnnotatedElement() {
        return element;
    }
    
}
