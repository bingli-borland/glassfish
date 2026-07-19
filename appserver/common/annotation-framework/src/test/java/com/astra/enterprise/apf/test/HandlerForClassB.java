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


package com.astra.enterprise.apf.test;

import java.lang.annotation.Annotation;

import com.astra.enterprise.apf.AnnotationHandler;
import com.astra.enterprise.apf.AnnotationHandlerFor;
import com.astra.enterprise.apf.AnnotationInfo;
import com.astra.enterprise.apf.AnnotationProcessorException;
import com.astra.enterprise.apf.HandlerProcessingResult;
import org.jvnet.hk2.annotations.Service;

/**
 * @author jwells
 *
 */
@Service
@AnnotationHandlerFor(ClassB.class)
public class HandlerForClassB implements AnnotationHandler {

    @Override
    public Class<? extends Annotation> getAnnotationType() {
        throw new AssertionError("not called");
    }

    @Override
    public HandlerProcessingResult processAnnotation(AnnotationInfo element)
            throws AnnotationProcessorException {
        throw new AssertionError("not called");
    }

    @Override
    public Class<? extends Annotation>[] getTypeDependencies() {
        throw new AssertionError("not called");
    }

}
