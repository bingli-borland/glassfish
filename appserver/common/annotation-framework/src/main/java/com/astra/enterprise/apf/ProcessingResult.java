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

import java.util.Map;
import java.lang.reflect.AnnotatedElement;

/**
 * This interface encapsulates all AnnotatedElements processing result by 
 * the AnnotationProcessor tool. Each AnnotatedElement can have multiple 
 * annotations, therefore the AnnotationProcessor tool result is defined 
 * by the list of AnnotatedElements it processed and for each AnnotatedElement,
 * it defines each Annotation processed and its processing result.
 *
 * @author Jerome Dochez
 */
public interface ProcessingResult {
    
    /**
     * @return a Map indexed by all AnnotatedElements processed and each 
     * AnnotatedElement HandlerProcessingResult as values.
     */
    public Map<AnnotatedElement,HandlerProcessingResult> getResults();
    
    /**
     * @return the overall processing result, which is usually the most 
     * severe ResultType for all the annotated elements processing
     */
    public ResultType getOverallResult();
}
