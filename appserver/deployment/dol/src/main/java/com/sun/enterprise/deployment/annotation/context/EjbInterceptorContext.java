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

import com.sun.enterprise.deployment.EjbInterceptor;

import java.lang.annotation.ElementType;
import java.lang.reflect.AnnotatedElement;

/**
 * This provides a context for a of interceptor.
 *
 * @author Shing Wai Chan
 */
public class EjbInterceptorContext extends ResourceContainerContextImpl {
    public EjbInterceptorContext(EjbInterceptor ejbInterceptor) {
        super(ejbInterceptor);
    }

    public EjbInterceptor getDescriptor() {
        return (EjbInterceptor)descriptor;
    }

    public void setDescriptor(EjbInterceptor ejbInterceptor) {
        descriptor = ejbInterceptor;
    }

    public void endElement(ElementType type, AnnotatedElement element) {
        
        if (ElementType.TYPE.equals(type)) {
            // done with processing this class, let's pop this context
            getProcessingContext().popHandler();
        }
    }
}
