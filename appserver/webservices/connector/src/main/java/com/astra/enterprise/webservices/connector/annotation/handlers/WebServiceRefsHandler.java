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


package com.astra.enterprise.webservices.connector.annotation.handlers;

import java.util.ArrayList;
import java.util.List;

import javax.xml.ws.WebServiceRefs;
import javax.xml.ws.WebServiceRef;

import com.astra.enterprise.apf.AnnotationHandlerFor;
import com.astra.enterprise.apf.AnnotationInfo;
import com.astra.enterprise.apf.AnnotationProcessorException;
import com.astra.enterprise.apf.HandlerProcessingResult;

import org.jvnet.hk2.annotations.Service;

/**
 * This handler is responsible for handling the WebServiceRefs annotation
 *
 */
@Service
@AnnotationHandlerFor(WebServiceRefs.class)
public class WebServiceRefsHandler extends WebServiceRefHandler {
    
    public WebServiceRefsHandler() {
    }
    
    public HandlerProcessingResult processAnnotation(AnnotationInfo ainfo)
            throws AnnotationProcessorException {

        WebServiceRefs wsRefsAnnotation = (WebServiceRefs) ainfo.getAnnotation();
        
        WebServiceRef[] wsRefAnnotations = wsRefsAnnotation.value();
        List<HandlerProcessingResult> results = new ArrayList<HandlerProcessingResult>();

        for(WebServiceRef wsRef : wsRefAnnotations) {
            results.add(processAWsRef(ainfo, wsRef));
        }
        HandlerProcessingResult finalResult = null;
        for (HandlerProcessingResult result : results) {
            if (finalResult == null ||
                    (result.getOverallResult().compareTo(
                    finalResult.getOverallResult()) > 0)) {
                finalResult = result;
            }
        }
        return finalResult;
    }
}
