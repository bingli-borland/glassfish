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


package com.sun.enterprise.deployment.annotation.handlers;

import com.astra.enterprise.apf.AnnotatedElementHandler;
import com.astra.enterprise.apf.AnnotationInfo;
import com.astra.enterprise.apf.AnnotationProcessorException;

/**
 * This interface enscapulates behaviour of post annotation processing during
 * invokation of endElement in AnnotatedElementHandler.
 *
 * @author Shing Wai Chan
 */
public interface PostProcessor<T extends AnnotatedElementHandler> {
    public void postProcessAnnotation(AnnotationInfo ainfo, T aeHandler)
            throws AnnotationProcessorException;
}
