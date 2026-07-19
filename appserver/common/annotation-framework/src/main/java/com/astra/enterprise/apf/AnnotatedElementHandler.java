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


package com.astra.enterprise.apf;

import java.lang.annotation.ElementType;
import java.lang.reflect.AnnotatedElement;


/**
 * Provides notification when the annotation processor is visiting a 
 * new AnnotatedElement.
 *
 * @author Jerome Dochez
 */
public interface AnnotatedElementHandler {
  
    /**
     * Before annotations for an annotated element are processed, the 
     * startElement is called with the annotated element value and its type
     * 
     * @param type the annotated element type (class, field, method...)
     * @param element the annotated element we are starting to visit.
     *
     * @exception AnnotationProcessorException;
     */
    public void startElement(ElementType type, AnnotatedElement element)
        throws AnnotationProcessorException;
    
    /**
     * After annotations for an annotated element are processed, the
     * endElement is called with the annotated element value and its type
     *
     * @param type the annotated element type (class, field, method...)
     * @param element the annotated element we are done visiting.
     *
     * @exception AnnotationProcessorException;
     */
    public void endElement(ElementType type, AnnotatedElement element)
        throws AnnotationProcessorException;
    
}
