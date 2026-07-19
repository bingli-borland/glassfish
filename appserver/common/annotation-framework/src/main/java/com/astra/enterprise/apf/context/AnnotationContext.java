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


package com.astra.enterprise.apf.context;

import java.util.Stack;
import java.lang.reflect.AnnotatedElement;
import java.lang.annotation.ElementType;

import com.astra.enterprise.apf.AnnotatedElementHandler;
import com.astra.enterprise.apf.AnnotationProcessorException;
import com.astra.enterprise.apf.ProcessingContext;

/**
 * Convenient superclass implementation of Context objects responsible
 * for holding references to the DOL objects
 *
 * @author Jerome Dochez
 */
public class AnnotationContext implements AnnotatedElementHandler {
   
    ProcessingContext processingContext;
    
    /** Creates a new instance of AnnotationContext */
    public AnnotationContext() {
    }
    
    public void setProcessingContext(ProcessingContext processingContext) {
        this.processingContext = processingContext;        
    }
    
    public ProcessingContext getProcessingContext() {
        return processingContext;
    }
    
    public void startElement(ElementType type, AnnotatedElement element) 
        throws AnnotationProcessorException {
    }
   
    public void endElement(ElementType type, AnnotatedElement element)
        throws AnnotationProcessorException {
    }     
    

}
