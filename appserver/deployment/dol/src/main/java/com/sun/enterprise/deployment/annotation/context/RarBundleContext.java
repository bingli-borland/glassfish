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


package com.sun.enterprise.deployment.annotation.context;

import com.sun.enterprise.deployment.ConnectorDescriptor;

import java.lang.annotation.ElementType;
import java.lang.reflect.AnnotatedElement;

import com.astra.enterprise.apf.context.AnnotationContext;
import com.astra.enterprise.apf.ProcessingContext;
import com.astra.enterprise.apf.AnnotationProcessorException;

public class RarBundleContext extends AnnotationContext {

    private ConnectorDescriptor desc = null;
    public RarBundleContext(ConnectorDescriptor desc) {
        this.desc = desc;
    }

    public ConnectorDescriptor getDescriptor(){
        return desc;
    }
    public void setProcessingContext(ProcessingContext processingContext) {
        super.setProcessingContext(processingContext);  
    }

    public ProcessingContext getProcessingContext() {
        return super.getProcessingContext();    
    }

    public void startElement(ElementType type, AnnotatedElement element) throws AnnotationProcessorException {
        getProcessingContext().pushHandler(this);
    }

    public void endElement(ElementType type, AnnotatedElement element) throws AnnotationProcessorException {
        getProcessingContext().popHandler();        
    }
}
