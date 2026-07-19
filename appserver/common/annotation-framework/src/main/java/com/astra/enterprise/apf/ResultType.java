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

/**
 * Defines the result from a single annotation processing, UNPROCESSED mean the 
 * annotation has not been processed by any handler yet, PROCESSED mean that all 
 * processing had been done and the annotation was fully processed, FAILED
 * indicate an error condition. 
 *
 * @author Jerome Dochez
 */
public enum ResultType {
    
    /**
     * Annotation has not been processed
     */
    UNPROCESSED,
    /**
     * Annotation has been processed successfully
     */
    PROCESSED, 
    /**
     * Annotation has been processed unsuccessfully
     */
    FAILED 
};
