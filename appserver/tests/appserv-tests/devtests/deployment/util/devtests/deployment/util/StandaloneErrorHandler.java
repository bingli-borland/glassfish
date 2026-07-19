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


package devtests.deployment.util;

import com.astra.enterprise.apf.ErrorHandler;
import com.astra.enterprise.apf.AnnotationProcessorException;
import com.astra.enterprise.apf.impl.AnnotationUtils;
                                                                                
/**
 * Standalone Implementation of ErrorHandler.
 *
 * @author Shing Wai Chan
 */
public class StandaloneErrorHandler implements ErrorHandler {
    /** Creates a new instance of StandaloneErrorHandler */
    public StandaloneErrorHandler() {
    }

    /**
     * Receive notication of a fine error message
     * @param ape The warning information
     * @throws any exception to stop the annotation processing 
     */ 
    public void fine(AnnotationProcessorException ape) throws
            AnnotationProcessorException {
        AnnotationUtils.getLogger().fine("Fine : " + ape);
    }

    /**
     * Receive notification of a warning
     * @param ape The warning information
     * @throws any exception to stop the annotation processing
     */
    public void warning(AnnotationProcessorException ape) throws
            AnnotationProcessorException {
        AnnotationUtils.getLogger().warning("Warning : " + ape);
    }

    /**
     * Receive notification of an error
     * @param ape The error information
     * @throws any exception to stop the annotation processing
     */
    public void error(AnnotationProcessorException ape) throws
            AnnotationProcessorException {
        AnnotationUtils.getLogger().severe("Error : " + ape);
        throw ape;
    }
}
